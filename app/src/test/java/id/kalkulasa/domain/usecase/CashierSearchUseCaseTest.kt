package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import id.kalkulasa.domain.model.Product
import org.junit.Test

class CashierSearchUseCaseTest {

    private fun product(id: String, nama: String, pinned: Boolean = false, barcode: String? = null) =
        Product(
            id = id,
            nama = nama,
            kategoriId = null,
            satuan = "pcs",
            barcode = barcode,
            hargaBeliRata2 = 1_000L,
            hargaJual = 2_000L,
            stok = 10.0,
            stokMinimum = 1.0,
            fotoUri = null,
            diarsipkan = false,
            isPinned = pinned,
        )

    @Test
    fun fts_query_prefixes_every_token() {
        assertThat(CashierSearchUseCase.ftsQuery("mie instan")).isEqualTo("mie* AND instan*")
        assertThat(CashierSearchUseCase.ftsQuery("  kopi ")).isEqualTo("kopi*")
        assertThat(CashierSearchUseCase.ftsQuery("say \"hi\"")).isEqualTo("say* AND hi*")
    }

    @Test
    fun merge_dedupes_and_puts_pinned_first() {
        val mie = product("1", "Indomie", pinned = true)
        val susu = product("2", "Susu")
        val result = CashierSearchUseCase.merge(
            ftsHits = listOf(susu, mie),
            substringHits = listOf(mie),
            allActive = listOf(mie, susu),
            query = "mie",
        )
        assertThat(result.map { it.id }).containsExactly("1", "2").inOrder()
    }

    @Test
    fun merge_keeps_substring_only_hits() {
        val indomie = product("1", "Indomie Goreng")
        val result = CashierSearchUseCase.merge(
            ftsHits = emptyList(),
            substringHits = listOf(indomie),
            allActive = listOf(indomie),
            query = "domie",
        )
        assertThat(result.map { it.id }).containsExactly("1")
    }

    @Test
    fun merge_falls_back_to_memory_filter_when_both_empty() {
        val kopi = product("1", "Kopi", barcode = "899123")
        val result = CashierSearchUseCase.merge(
            ftsHits = emptyList(),
            substringHits = emptyList(),
            allActive = listOf(kopi),
            query = "9123",
        )
        assertThat(result.map { it.id }).containsExactly("1")
    }

    @Test
    fun merge_respects_limit() {
        val many = (1..5).map { product("$it", "Produk $it") }
        val result = CashierSearchUseCase.merge(many, emptyList(), many, "produk", limit = 2)
        assertThat(result).hasSize(2)
    }
}
