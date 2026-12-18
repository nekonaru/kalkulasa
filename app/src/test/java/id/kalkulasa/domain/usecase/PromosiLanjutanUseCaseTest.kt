package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class PromosiLanjutanUseCaseTest {

    @Test
    fun nominal_voucher_is_capped_at_subtotal() {
        assertThat(PromosiLanjutanUseCase.diskonVoucher("NOMINAL", 5_000L, 20_000L)).isEqualTo(5_000L)
        assertThat(PromosiLanjutanUseCase.diskonVoucher("NOMINAL", 30_000L, 20_000L)).isEqualTo(20_000L)
        assertThat(PromosiLanjutanUseCase.diskonVoucher("NOMINAL", -1L, 20_000L)).isEqualTo(0L)
    }

    @Test
    fun percent_voucher_is_capped_at_100_percent() {
        assertThat(PromosiLanjutanUseCase.diskonVoucher("PERSEN", 10L, 50_000L)).isEqualTo(5_000L)
        assertThat(PromosiLanjutanUseCase.diskonVoucher("PERSEN", 250L, 50_000L)).isEqualTo(50_000L)
        assertThat(PromosiLanjutanUseCase.diskonVoucher("LAIN", 10L, 50_000L)).isEqualTo(0L)
        assertThat(PromosiLanjutanUseCase.diskonVoucher("NOMINAL", 5_000L, 0L)).isEqualTo(0L)
    }

    @Test
    fun wholesale_price_applies_from_threshold() {
        assertThat(PromosiLanjutanUseCase.hargaEfektif(10_000L, 8_000L, qty = 2.0, qtyGrosir = 5.0)).isEqualTo(10_000L)
        assertThat(PromosiLanjutanUseCase.hargaEfektif(10_000L, 8_000L, qty = 5.0, qtyGrosir = 5.0)).isEqualTo(8_000L)
        assertThat(PromosiLanjutanUseCase.hargaEfektif(10_000L, 8_000L, qty = 9.0, qtyGrosir = 5.0)).isEqualTo(8_000L)
    }

    @Test
    fun wholesale_price_needs_a_real_threshold_and_price() {
        assertThat(PromosiLanjutanUseCase.hargaEfektif(10_000L, 0L, 99.0, 5.0)).isEqualTo(10_000L)
        assertThat(PromosiLanjutanUseCase.hargaEfektif(10_000L, 8_000L, 99.0, 0.0)).isEqualTo(10_000L)
    }

    @Test
    fun ppn_is_eleven_percent_when_enabled() {
        assertThat(PromosiLanjutanUseCase.ppn(100_000L, aktif = true)).isEqualTo(11_000L)
        assertThat(PromosiLanjutanUseCase.ppn(100_000L, aktif = false)).isEqualTo(0L)
        assertThat(PromosiLanjutanUseCase.ppn(0L, aktif = true)).isEqualTo(0L)
    }

    @Test
    fun voucher_validation_rules() {
        val now = 1_000L
        val valid = PromosiLanjutanUseCase.validasiVoucher(
            kuota = 5, terpakai = 1, minimalBelanja = 10_000L, subtotal = 20_000L,
            berlakuMulai = 0L, berlakuSampai = 2_000L, now = now,
        )
        assertThat(valid.isSuccess).isTrue()
        assertThat(
            PromosiLanjutanUseCase.validasiVoucher(1, 1, 0L, 20_000L, 0L, 2_000L, now).isFailure,
        ).isTrue()
        assertThat(
            PromosiLanjutanUseCase.validasiVoucher(5, 1, 0L, 20_000L, 2_000L, 5_000L, now).isFailure,
        ).isTrue()
        assertThat(
            PromosiLanjutanUseCase.validasiVoucher(5, 1, 50_000L, 20_000L, 0L, 2_000L, now).isFailure,
        ).isTrue()
    }
}
