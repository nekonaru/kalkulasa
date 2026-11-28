package id.kalkulasa.domain.usecase

/** Kasbon installment and batch payroll rules. Pure Kotlin, unit-tested. */
object KasbonPayrollUseCase {

    /** Amount applied from available advances to a wage, never above the wage. */
    fun potonganKasbon(totalUpah: Long, totalKasbon: Long, sudahDibayar: Long): Long {
        val sisaUpah = (totalUpah - sudahDibayar.coerceAtLeast(0L)).coerceAtLeast(0L)
        return totalKasbon.coerceAtLeast(0L).coerceAtMost(sisaUpah)
    }

    /** Total net pay across employees, capped at zero per employee. */
    fun totalDibayar(entries: List<Triple<Long, Long, Long>>): Long =
        entries.sumOf { (upah, kasbon, dibayar) ->
            (upah - potonganKasbon(upah, kasbon, dibayar)).coerceAtLeast(0L)
        }
}
