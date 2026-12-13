package id.kalkulasa.presentation.home

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.core.datastore.SettingsDataStore
import id.kalkulasa.domain.model.DailyPoint
import id.kalkulasa.domain.model.ProductSales
import id.kalkulasa.domain.repository.FinanceRepository
import id.kalkulasa.domain.repository.ProductRepository
import id.kalkulasa.domain.repository.ProfileRepository
import id.kalkulasa.domain.repository.ReceivableRepository
import id.kalkulasa.domain.repository.ReportRepository
import id.kalkulasa.domain.repository.SaleRepository
import id.kalkulasa.domain.repository.SalesTargetRepository
import id.kalkulasa.domain.usecase.KesehatanUsahaUseCase
import id.kalkulasa.presentation.widget.KalkulasaWidget
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val namaUsaha: String = "",
    val omzetToday: Long = 0,
    val netProfitToday: Long = 0,
    val transactionCount: Int = 0,
    val lowStockCount: Int = 0,
    val trend: List<DailyPoint> = emptyList(),
    val bestSellers: List<ProductSales> = emptyList(),
    val piutangOutstanding: Long = 0L,
    val targetHarian: Long = 0L,
    val targetBulanan: Long = 0L,
    val omzetMonth: Long = 0L,
    val health: KesehatanUsahaUseCase.Result? = null,
    val loading: Boolean = true,
    val error: Boolean = false,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val profileRepository: ProfileRepository,
    private val saleRepository: SaleRepository,
    private val financeRepository: FinanceRepository,
    private val productRepository: ProductRepository,
    private val receivableRepository: ReceivableRepository,
    private val reportRepository: ReportRepository,
    private val salesTargetRepository: SalesTargetRepository,
    private val settings: SettingsDataStore,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    /** One refresh at a time. ON_RESUME must never stack overlapping query bursts. */
    private var refreshJob: Job? = null

    val warungMode: StateFlow<Boolean> = settings.warungMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val homeWidgets: StateFlow<Set<String>> = settings.homeWidgets
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    /** yyyyMMdd of the last backup, or null when the user never backed up. */
    val lastBackupDay: StateFlow<String?> = settings.lastBackupDay
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun toggleWidget(key: String, enabled: Boolean) {
        viewModelScope.launch {
            val current = settings.homeWidgets.first()
                .ifEmpty { setOf("stats", "health", "trend", "best", "target") }
            settings.setHomeWidgets(if (enabled) current + key else current - key)
        }
    }

    fun refresh() {
        if (refreshJob?.isActive == true) return
        refreshJob = viewModelScope.launch {
            try {
            val from = DateFormatter.startOfDay()
            val to = DateFormatter.endOfDay()
            val monthStart = DateFormatter.startOfMonth(System.currentTimeMillis())
            val weekAgo = DateFormatter.startOfDayDaysAgo(6)
            // Read settings directly so the first refresh on a cold start does
            // not race the slower StateFlow collectors with stale defaults.
            val compact = settings.warungMode.first()
            val widgets = settings.homeWidgets.first()
                .ifEmpty { setOf("stats", "health", "trend", "best", "target") }
            val showStats = "stats" in widgets
            val showHealth = !compact && "health" in widgets
            val showTrend = !compact && "trend" in widgets
            val showBest = !compact && "best" in widgets
            val showTarget = "target" in widgets

            // Run independent reads concurrently, and only for sections that are
            // actually visible, to keep the home screen snappy.
            val profile = async { profileRepository.getProfile() }
            val omzet = if (showStats) async { saleRepository.revenueBetween(from, to) } else null
            val cogs = if (showStats) async { saleRepository.cogsBetween(from, to) } else null
            val expenses = if (showStats) async { financeRepository.expensesBetween(from, to) } else null
            val count = if (showStats) async { saleRepository.countBetween(from, to) } else null
            val lowStock = if (showStats) async { productRepository.observeLowStockCount().first() } else null
            val trend = if (showTrend) async { saleRepository.dailyTrend(7) } else null
            val best = if (showBest) async { saleRepository.topProductsBetween(weekAgo, to, 3) } else null
            // Piutang card shows in pro mode, health needs it too.
            val piutang = if (!compact) async { receivableRepository.observeOutstanding().first() } else null
            val monthReport = if (showHealth) async { reportRepository.reportBetween(monthStart, to) } else null
            val saldoKas = if (showHealth) async { financeRepository.cashBalance() } else null
            val targets = if (showTarget) async { salesTargetRepository.observeAll().first() } else null

            val profileValue = profile.await()
            val omzetValue = omzet?.await() ?: 0L
            val cogsValue = cogs?.await() ?: 0L
            val expensesValue = expenses?.await() ?: 0L
            val lowStockValue = lowStock?.await() ?: 0
            val piutangValue = piutang?.await() ?: 0L
            val reportValue = monthReport?.await()
            val health = if (reportValue != null && saldoKas != null) {
                KesehatanUsahaUseCase.evaluate(
                    KesehatanUsahaUseCase.Input(
                        marginPersen = reportValue.marginPersen,
                        labaBersih = reportValue.labaBersih,
                        omzet = reportValue.omzet,
                        nilaiPersediaan = reportValue.nilaiPersediaan,
                        piutangOutstanding = piutangValue,
                        saldoKas = saldoKas.await(),
                    ),
                )
            } else {
                _state.value.health
            }
            val targetList = targets?.await().orEmpty()
            _state.value = HomeUiState(
                namaUsaha = profileValue?.namaUsaha ?: "",
                omzetToday = omzetValue,
                netProfitToday = omzetValue - cogsValue - expensesValue,
                transactionCount = count?.await() ?: 0,
                lowStockCount = lowStockValue,
                trend = trend?.await().orEmpty(),
                bestSellers = best?.await().orEmpty(),
                piutangOutstanding = piutangValue,
                targetHarian = targetList.find { it.jenis == "HARIAN" }?.nominal ?: 0L,
                targetBulanan = targetList.find { it.jenis == "BULANAN" }?.nominal ?: 0L,
                omzetMonth = reportValue?.omzet ?: 0L,
                health = health,
                loading = false,
            )
            updateWidgetCache(omzetValue, lowStockValue)
            } catch (e: Exception) {
                _state.value = _state.value.copy(loading = false, error = true)
            }
        }
    }

    /** Cache the two numbers the widget shows and ask placed widgets to redraw. */
    private fun updateWidgetCache(revenueToday: Long, lowStockCount: Int) {
        runCatching {
            context.getSharedPreferences(KalkulasaWidget.WIDGET_PREFS, Context.MODE_PRIVATE)
                .edit()
                .putLong(KalkulasaWidget.KEY_REVENUE, revenueToday)
                .putInt(KalkulasaWidget.KEY_LOW_STOCK, lowStockCount)
                .apply()
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(
                ComponentName(context, KalkulasaWidget::class.java),
            )
            if (ids.isNotEmpty()) {
                context.sendBroadcast(
                    Intent(context, KalkulasaWidget::class.java)
                        .setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE)
                        .putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids),
                )
            }
        }
    }
}
