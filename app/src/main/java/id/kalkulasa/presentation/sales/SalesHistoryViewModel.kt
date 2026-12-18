package id.kalkulasa.presentation.sales

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.domain.model.Sale
import id.kalkulasa.domain.repository.ProfileRepository
import id.kalkulasa.domain.repository.SaleRepository
import id.kalkulasa.domain.usecase.StrukUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class SalesPeriod { DAYS_7, DAYS_30, DAYS_90 }

sealed interface SalesHistoryEvent {
    data class Message(val text: String) : SalesHistoryEvent
}

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class SalesHistoryViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val saleRepository: SaleRepository,
    private val profileRepository: ProfileRepository,
) : ViewModel() {

    private val _period = MutableStateFlow(SalesPeriod.DAYS_30)
    val period: StateFlow<SalesPeriod> = _period.asStateFlow()

    private val _refreshTick = MutableStateFlow(0)

    private val _search = MutableStateFlow("")
    val search: StateFlow<String> = _search.asStateFlow()

    fun onSearchChange(value: String) { _search.value = value }

    private val _totalRevenue = MutableStateFlow(0L)
    val totalRevenue: StateFlow<Long> = _totalRevenue.asStateFlow()

    private val _events = Channel<SalesHistoryEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    /**
     * Paged sales for the selected period. Changing the period or bumping the
     * refresh tick recreates the pager, so only one page is in memory at once
     * even for a 90-day history with thousands of rows.
     */
    val sales: StateFlow<PagingData<Sale>> = combine(
        _period,
        _search.debounce(150).distinctUntilChanged(),
        _refreshTick,
    ) { period, query, _ -> period to query }
        .flatMapLatest { (period, query) ->
            if (query.isBlank()) {
                val from = DateFormatter.startOfDayDaysAgo(daysAgo(period))
                saleRepository.salesPaging(from, System.currentTimeMillis())
            } else {
                saleRepository.salesSearchPaging(query)
            }
        }.cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PagingData.empty())

    init {
        loadTotal()
    }

    fun selectPeriod(period: SalesPeriod) {
        _period.value = period
        loadTotal()
    }

    fun load() {
        _refreshTick.value++
        loadTotal()
    }

    private fun loadTotal() {
        val from = DateFormatter.startOfDayDaysAgo(daysAgo(_period.value))
        viewModelScope.launch {
            _totalRevenue.value = runCatching {
                saleRepository.revenueBetween(from, System.currentTimeMillis())
            }.getOrDefault(0L)
        }
    }

    private fun daysAgo(period: SalesPeriod): Int = when (period) {
        SalesPeriod.DAYS_7 -> 6
        SalesPeriod.DAYS_30 -> 29
        SalesPeriod.DAYS_90 -> 89
    }

    fun cancelSale(saleId: String) {
        viewModelScope.launch {
            saleRepository.cancelSale(saleId)
                .onSuccess {
                    load()
                    _events.send(SalesHistoryEvent.Message("SALE_CANCELLED"))
                }
                .onFailure { _events.send(SalesHistoryEvent.Message("ERROR")) }
        }
    }

    fun shareReceipt(sale: Sale) {
        viewModelScope.launch {
            val profile = profileRepository.getProfile()
            val items = saleRepository.saleItems(sale.id)
            val text = StrukUseCase.build(
                businessName = profile?.namaUsaha ?: context.getString(id.kalkulasa.R.string.app_name),
                tanggal = DateFormatter.formatDateTime(sale.waktu),
                items = items,
                diskon = sale.diskon,
                total = sale.total,
                metodeBayar = sale.metodeBayar,
                labels = id.kalkulasa.domain.usecase.ReceiptLabels(
                    diskon = context.getString(id.kalkulasa.R.string.discount),
                    total = context.getString(id.kalkulasa.R.string.total),
                    bayar = context.getString(id.kalkulasa.R.string.receipt_payment_label),
                    thanks = context.getString(id.kalkulasa.R.string.receipt_thanks),
                    cash = context.getString(id.kalkulasa.R.string.payment_cash),
                    transfer = context.getString(id.kalkulasa.R.string.payment_transfer),
                    qris = context.getString(id.kalkulasa.R.string.payment_qris),
                    hutang = context.getString(id.kalkulasa.R.string.receipt_credit_note),
                ),
                locale = java.util.Locale.getDefault(),
            )
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/?text=" + Uri.encode(text)))
            try {
                context.startActivity(intent.apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) })
            } catch (_: Exception) {
                val fallback = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, text)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(Intent.createChooser(fallback, null))
            }
        }
    }
}
