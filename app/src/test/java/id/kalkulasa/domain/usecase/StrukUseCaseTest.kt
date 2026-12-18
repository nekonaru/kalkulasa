package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import id.kalkulasa.domain.model.SaleLine
import org.junit.Test
import java.util.Locale

class StrukUseCaseTest {

    private val labels = ReceiptLabels(
        diskon = "Diskon",
        total = "Total",
        bayar = "Bayar",
        thanks = "Terima kasih",
        cash = "Tunai",
        transfer = "Transfer",
        qris = "QRIS",
        hutang = "Hutang",
    )

    private fun line(name: String, qty: Double, price: Long) = SaleLine(
        produkId = name,
        namaProduk = name,
        jumlah = qty,
        hargaJual = price,
        hppSaatJual = 0L,
    )

    private fun build(
        items: List<SaleLine> = listOf(line("Kopi", 2.0, 5_000L)),
        diskon: Long = 0L,
        total: Long = 10_000L,
        metodeBayar: String = "TUNAI",
    ) = StrukUseCase.build(
        businessName = "Warung Uji",
        tanggal = "1 Jan 2026 10:00",
        items = items,
        diskon = diskon,
        total = total,
        metodeBayar = metodeBayar,
        labels = labels,
        locale = Locale.forLanguageTag("id-ID"),
    )

    @Test
    fun receipt_contains_header_items_and_total() {
        val receipt = build()
        assertThat(receipt).contains("*Warung Uji*")
        assertThat(receipt).contains("1 Jan 2026 10:00")
        assertThat(receipt).contains("Kopi  2 x")
        assertThat(receipt).contains("*Total:")
        assertThat(receipt).contains("Terima kasih")
    }

    @Test
    fun decimal_quantity_keeps_two_decimals() {
        val receipt = build(items = listOf(line("Gula", 1.5, 4_000L)), total = 6_000L)
        assertThat(receipt).contains("Gula  1,50 x")
    }

    @Test
    fun discount_line_only_when_positive() {
        assertThat(build(diskon = 0L)).doesNotContain("Diskon")
        assertThat(build(diskon = 2_000L, total = 8_000L)).contains("Diskon -")
    }

    @Test
    fun payment_method_is_translated_and_unknown_is_kept() {
        assertThat(build(metodeBayar = "TUNAI")).contains("Bayar Tunai")
        assertThat(build(metodeBayar = "QRIS")).contains("Bayar QRIS")
        assertThat(build(metodeBayar = "HUTANG")).contains("Bayar Hutang")
        assertThat(build(metodeBayar = "LAINNYA")).contains("Bayar LAINNYA")
    }
}
