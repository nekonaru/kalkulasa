package id.kalkulasa.domain.usecase

/** Yearly budget aggregation. Pure Kotlin, unit-tested. */
object BudgetTahunanUseCase {

    fun ringkasan(entries: List<Pair<String, Long>>): Map<String, Long> =
        entries.groupBy { it.first.take(4) }
            .mapValues { (_, values) -> values.sumOf { it.second } }

    fun sisa(anggaran: Long, terpakai: Long): Long = (anggaran - terpakai).coerceAtLeast(0L)
}
