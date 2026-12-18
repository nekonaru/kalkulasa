package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class PoinLoyalitasUseCaseTest {

    @Test
    fun one_point_per_thousand_rounded_down() {
        assertThat(PoinLoyalitasUseCase.pointsFor(0L)).isEqualTo(0L)
        assertThat(PoinLoyalitasUseCase.pointsFor(999L)).isEqualTo(0L)
        assertThat(PoinLoyalitasUseCase.pointsFor(1_000L)).isEqualTo(1L)
        assertThat(PoinLoyalitasUseCase.pointsFor(1_999L)).isEqualTo(1L)
        assertThat(PoinLoyalitasUseCase.pointsFor(25_500L)).isEqualTo(25L)
    }

    @Test
    fun negative_total_earns_nothing() {
        assertThat(PoinLoyalitasUseCase.pointsFor(-5_000L)).isEqualTo(0L)
    }
}
