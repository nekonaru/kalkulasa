package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DepositUseCaseTest {

    @Test
    fun remaining_is_clamped_at_zero() {
        assertThat(DepositUseCase.sisa(10_000L, 4_000L)).isEqualTo(6_000L)
        assertThat(DepositUseCase.sisa(10_000L, 10_000L)).isEqualTo(0L)
        assertThat(DepositUseCase.sisa(10_000L, 12_000L)).isEqualTo(0L)
    }

    @Test
    fun total_sums_every_deposit() {
        assertThat(
            DepositUseCase.totalSisa(listOf(10_000L to 2_000L, 5_000L to 5_000L, 1_000L to 0L)),
        ).isEqualTo(9_000L)
        assertThat(DepositUseCase.totalSisa(emptyList())).isEqualTo(0L)
    }

    @Test
    fun withdrawal_validation() {
        assertThat(DepositUseCase.validasiPenarikan(10_000L, 5_000L).isSuccess).isTrue()
        assertThat(DepositUseCase.validasiPenarikan(10_000L, 10_000L).isSuccess).isTrue()
        assertThat(DepositUseCase.validasiPenarikan(10_000L, 0L).isFailure).isTrue()
        assertThat(DepositUseCase.validasiPenarikan(10_000L, -1L).isFailure).isTrue()
        assertThat(DepositUseCase.validasiPenarikan(10_000L, 10_001L).isFailure).isTrue()
        assertThat(DepositUseCase.validasiPenarikan(0L, 1L).isFailure).isTrue()
    }
}
