package id.kalkulasa.presentation.payrollbatch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.domain.model.Employee
import id.kalkulasa.domain.repository.AttendanceRepository
import id.kalkulasa.domain.repository.EmployeeRepository
import id.kalkulasa.domain.repository.KasbonRepository
import id.kalkulasa.domain.repository.PayrollRepository
import id.kalkulasa.domain.usecase.HitungGajiUseCase
import id.kalkulasa.domain.usecase.KasbonPayrollUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PayrollRow(val employee: Employee, val upah: Long, val kasbon: Long, val dibayar: Long)

@HiltViewModel
class PayrollBatchViewModel @Inject constructor(
    private val employeeRepository: EmployeeRepository,
    private val attendanceRepository: AttendanceRepository,
    private val payrollRepository: PayrollRepository,
    private val kasbonRepository: KasbonRepository,
) : ViewModel() {

    val employees: StateFlow<List<Employee>> = employeeRepository.observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _rows = MutableStateFlow<List<PayrollRow>>(emptyList())
    val rows: StateFlow<List<PayrollRow>> = _rows.asStateFlow()

    fun load() {
        viewModelScope.launch {
            val from = DateFormatter.startOfMonth()
            val to = DateFormatter.endOfDay()
            val attendance = attendanceRepository.getBetween(from, to)
            _rows.value = employees.value.filter { it.aktif }.map { e ->
                val own = attendance.filter { it.karyawanId == e.id }
                val upah = own.sumOf { it.upahDibayar.coerceAtLeast(0L) }
                val kasbonTotal = kasbonRepository.getForEmployee(e.id, from, to)
                    .sumOf { it.nominal.coerceAtLeast(0L) }
                val kasbon = KasbonPayrollUseCase.potonganKasbon(upah, kasbonTotal, 0L)
                PayrollRow(e, upah, kasbon, (upah - kasbon).coerceAtLeast(0L))
            }
        }
    }

    fun bayarSemua() {
        viewModelScope.launch {
            _rows.value.filter { it.dibayar > 0 }.forEach { row ->
                val calendar = java.util.Calendar.getInstance()
                calendar.set(java.util.Calendar.DAY_OF_MONTH, 1)
                val from = DateFormatter.startOfDay(calendar.timeInMillis)
                calendar.add(java.util.Calendar.MONTH, 1)
                calendar.add(java.util.Calendar.DAY_OF_MONTH, -1)
                val to = DateFormatter.endOfDay(calendar.timeInMillis)
                payrollRepository.pay(
                    row.employee, from, to, row.upah, row.kasbon, row.dibayar,
                    "Gaji", "Gaji ${row.employee.nama}",
                )
            }
        }
    }
}
