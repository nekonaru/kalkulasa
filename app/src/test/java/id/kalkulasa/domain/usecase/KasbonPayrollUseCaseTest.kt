package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class KasbonPayrollUseCaseTest {
    @Test
    fun advance_deduction_capped_by_wage() {
        assertThat(KasbonPayrollUseCase.potonganKasbon(1_000_000L, 200_000L, 0L)).isEqualTo(200_000L)
        assertThat(KasbonPayrollUseCase.potonganKasbon(100_000L, 250_000L, 0L)).isEqualTo(100_000L)
        assertThat(KasbonPayrollUseCase.potonganKasbon(100_000L, 50_000L, 60_000L)).isEqualTo(40_000L)
    }

    @Test
    fun batch_payroll_total() {
        val total = KasbonPayrollUseCase.totalDibayar(
            listOf(
                Triple(1_000_000L, 200_000L, 0L),
                Triple(500_000L, 100_000L, 0L),
            ),
        )
        assertThat(total).isEqualTo(1_200_000L)
    }
}
