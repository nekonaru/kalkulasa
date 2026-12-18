package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import id.kalkulasa.domain.usecase.MemberUseCase.Tier
import org.junit.Test

class MemberUseCaseTest {

    @Test
    fun tier_follows_lifetime_spend() {
        assertThat(MemberUseCase.tier(0L)).isEqualTo(Tier.REGULER)
        assertThat(MemberUseCase.tier(999_999L)).isEqualTo(Tier.REGULER)
        assertThat(MemberUseCase.tier(1_000_000L)).isEqualTo(Tier.SILVER)
        assertThat(MemberUseCase.tier(4_999_999L)).isEqualTo(Tier.SILVER)
        assertThat(MemberUseCase.tier(5_000_000L)).isEqualTo(Tier.GOLD)
        assertThat(MemberUseCase.tier(15_000_000L)).isEqualTo(Tier.PLATINUM)
        assertThat(MemberUseCase.tier(99_000_000L)).isEqualTo(Tier.PLATINUM)
    }

    @Test
    fun discount_applies_tier_percentage() {
        assertThat(MemberUseCase.diskon(0L, 100_000L)).isEqualTo(0L)
        assertThat(MemberUseCase.diskon(1_000_000L, 100_000L)).isEqualTo(5_000L)
        assertThat(MemberUseCase.diskon(5_000_000L, 100_000L)).isEqualTo(10_000L)
        assertThat(MemberUseCase.diskon(15_000_000L, 100_000L)).isEqualTo(15_000L)
    }

    @Test
    fun discount_is_zero_for_non_positive_subtotal() {
        assertThat(MemberUseCase.diskon(15_000_000L, 0L)).isEqualTo(0L)
        assertThat(MemberUseCase.diskon(15_000_000L, -500L)).isEqualTo(0L)
    }
}
