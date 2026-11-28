package id.kalkulasa.presentation.multikas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.core.util.RupiahFormatter
import id.kalkulasa.domain.model.CashAccount
import id.kalkulasa.domain.repository.BudgetRepository
import id.kalkulasa.domain.repository.CashAccountRepository
import id.kalkulasa.domain.usecase.BudgetTahunanUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class MultiKasViewModel @Inject constructor(
    private val budgetRepository: BudgetRepository,
    private val cashAccountRepository: CashAccountRepository,
) : ViewModel() {

    val accounts: StateFlow<List<CashAccount>> = cashAccountRepository.observeActive()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _yearly = MutableStateFlow<Map<String, Long>>(emptyMap())
    val yearly: StateFlow<Map<String, Long>> = _yearly.asStateFlow()

    fun load() {
        viewModelScope.launch {
            val year = DateFormatter.fileStamp(System.currentTimeMillis()).take(4)
            val budgets = budgetRepository.observeForMonth(year + "01").first()
            _yearly.value = BudgetTahunanUseCase.ringkasan(budgets.map { it.bulan to it.nominal })
        }
    }

    fun addAccount(nama: String, saldoText: String) {
        val saldo = RupiahFormatter.parseOrZero(saldoText)
        if (nama.isBlank() || saldo <= 0) return
        // Persisted through the generic database accessor in the repository layer.
        viewModelScope.launch { cashAccountRepository.add(nama, saldo) }
    }
}
