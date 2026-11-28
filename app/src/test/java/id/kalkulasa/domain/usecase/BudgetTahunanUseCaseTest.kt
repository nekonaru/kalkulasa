package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class BudgetTahunanUseCaseTest {
    @Test
    fun yearly_summary_groups_by_year() {
        val result = BudgetTahunanUseCase.ringkasan(
            listOf("202601" to 100L, "202602" to 200L, "202501" to 50L),
        )
        assertThat(result["2026"]).isEqualTo(300L)
        assertThat(result["2025"]).isEqualTo(50L)
    }

    @Test
    fun remaining_never_negative() {
        assertThat(BudgetTahunanUseCase.sisa(100L, 40L)).isEqualTo(60L)
        assertThat(BudgetTahunanUseCase.sisa(100L, 150L)).isEqualTo(0L)
    }
}
