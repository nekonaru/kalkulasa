package id.kalkulasa.domain.usecase

import id.kalkulasa.domain.model.Product

/** Merging rules for cashier product search. Pure Kotlin, unit-tested. */
object CashierSearchUseCase {

    /** Builds an FTS4 MATCH expression: every token as a prefix, AND-combined. */
    fun ftsQuery(query: String): String =
        query.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
            .joinToString(" AND ") { token -> token.replace("\"", "") + "*" }

    /**
     * FTS only matches token prefixes, so hits are unioned with the SQL
     * substring query. The in-memory filter runs only when both are empty;
     * it also covers partial barcodes, which neither index matches.
     */
    fun merge(
        ftsHits: List<Product>,
        substringHits: List<Product>,
        allActive: List<Product>,
        query: String,
        limit: Int = 200,
    ): List<Product> {
        val merged = (ftsHits + substringHits)
            .distinctBy { it.id }
            .sortedWith(
                compareByDescending<Product> { it.isPinned }.thenBy { it.nama.lowercase() },
            )
            .take(limit)
        if (merged.isNotEmpty()) return merged
        val q = query.trim()
        if (q.isBlank()) return allActive
        return allActive.filter {
            it.nama.contains(q, ignoreCase = true) ||
                (it.barcode?.contains(q, ignoreCase = true) == true)
        }
    }
}
