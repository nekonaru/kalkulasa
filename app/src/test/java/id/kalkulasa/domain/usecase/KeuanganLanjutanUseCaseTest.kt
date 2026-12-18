package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class KeuanganLanjutanUseCaseTest {

    @Test
    fun budget_percentage_is_capped_at_100() {
        assertThat(KeuanganLanjutanUseCase.persentaseBudget(50L, 100L)).isEqualTo(50.0)
        assertThat(KeuanganLanjutanUseCase.persentaseBudget(150L, 100L)).isEqualTo(100.0)
        assertThat(KeuanganLanjutanUseCase.persentaseBudget(0L, 100L)).isEqualTo(0.0)
    }

    @Test
    fun budget_percentage_is_zero_without_budget() {
        assertThat(KeuanganLanjutanUseCase.persentaseBudget(50L, 0L)).isEqualTo(0.0)
        assertThat(KeuanganLanjutanUseCase.persentaseBudget(50L, -10L)).isEqualTo(0.0)
    }

    @Test
    fun cash_difference_and_status() {
        assertThat(KeuanganLanjutanUseCase.selisihKas(100_000L, 90_000L)).isEqualTo(-10_000L)
        assertThat(KeuanganLanjutanUseCase.statusSelisih(0L)).isEqualTo("SESUAI")
        assertThat(KeuanganLanjutanUseCase.statusSelisih(500L)).isEqualTo("LEBIH")
        assertThat(KeuanganLanjutanUseCase.statusSelisih(-500L)).isEqualTo("KURANG")
    }
}
