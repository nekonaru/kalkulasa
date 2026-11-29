package id.kalkulasa.data.repository

import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.domain.repository.SearchResult
import id.kalkulasa.domain.repository.SearchRepository
import javax.inject.Inject

class SearchRepositoryImpl @Inject constructor(
    private val db: KalkulasaDatabase,
) : SearchRepository {

    override suspend fun search(query: String, limit: Int): SearchResult {
        val q = query.trim()
        if (q.isBlank()) return SearchResult(emptyList(), emptyList())
        val ftsQuery = q.split(Regex("\\s+")).joinToString(" AND ") { "$it*" }
        val products = runCatching {
            db.productDao().searchProducts(ftsQuery, limit).map { it.nama }
        }.getOrElse {
            db.productDao().searchByLike(q, limit).map { it.nama }
        }
        val customers = runCatching {
            db.customerDao().searchCustomers(ftsQuery, limit).map { it.nama }
        }.getOrElse {
            db.customerDao().searchByLike(q, limit).map { it.nama }
        }
        return SearchResult(products, customers)
    }
}
