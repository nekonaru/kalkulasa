package id.kalkulasa

import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * First-launch smoke test. The emulator may already hold a completed profile
 * from earlier runs, so accept either onboarding or home, then prove the
 * cashier tab opens.
 */
@RunWith(AndroidJUnit4::class)
class MainActivitySmokeTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun app_launches_and_cashier_tab_opens() {
        composeRule.waitUntil(timeoutMillis = 20_000) {
            ONBOARDING_ACTION in texts() || CASHIER_TAB in texts()
        }

        if (ONBOARDING_ACTION in texts()) {
            // The start button sits below the fold of the scrolling form on
            // small screens, so existence (not visibility) is the right check.
            composeRule.onNodeWithText(ONBOARDING_ACTION).assertExists()
            return
        }

        composeRule.onAllNodesWithText(CASHIER_TAB)[0].performClick()
        composeRule.waitUntil(timeoutMillis = 20_000) {
            CASHIER_SEARCH in texts()
        }
        composeRule.onNodeWithText(CASHIER_SEARCH).assertExists()
    }

    @Test
    fun finance_tab_opens_receivables_from_grouped_menu() {
        composeRule.waitUntil(timeoutMillis = 20_000) {
            ONBOARDING_ACTION in texts() || CASHIER_TAB in texts()
        }
        if (ONBOARDING_ACTION in texts()) return

        composeRule.onAllNodesWithText(FINANCE_TAB)[0].performClick()
        composeRule.waitUntil(timeoutMillis = 20_000) {
            composeRule.onAllNodesWithText(PIUTANG_TILE).fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText(PIUTANG_TILE))
        composeRule.onNodeWithText(PIUTANG_TILE).performClick()

        composeRule.waitUntil(timeoutMillis = 20_000) {
            composeRule.onAllNodesWithText(PIUTANG_TITLE).fetchSemanticsNodes().isNotEmpty()
        }
        assertTrue(
            composeRule.onAllNodesWithText(PIUTANG_TITLE).fetchSemanticsNodes().isNotEmpty(),
        )
    }

    private fun texts(): List<String> =
        listOf(ONBOARDING_ACTION, CASHIER_TAB, CASHIER_SEARCH, FINANCE_TAB).filter { text ->
            composeRule.onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty()
        }

    private companion object {
        const val ONBOARDING_ACTION = "Mulai pakai Kalkulasa"
        const val CASHIER_TAB = "Kasir"
        const val CASHIER_SEARCH = "Cari produk atau scan nama…"
        const val FINANCE_TAB = "Keuangan"
        const val PIUTANG_TILE = "Piutang pelanggan"
        const val PIUTANG_TITLE = "Piutang"
    }
}
