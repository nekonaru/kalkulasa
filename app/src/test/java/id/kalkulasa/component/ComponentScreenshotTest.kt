package id.kalkulasa.component

import android.app.Application
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import com.github.takahirom.roborazzi.captureRoboImage
import id.kalkulasa.presentation.component.AmountField
import id.kalkulasa.presentation.component.KalkulasaListRow
import id.kalkulasa.presentation.component.StatCard
import id.kalkulasa.presentation.theme.KalkulasaTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** Plain stub so Robolectric never loads the production app (SQLCipher/Hilt). */
class ScreenshotTestApp : Application()

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(
    sdk = [35],
    qualifiers = "w411dp-h891dp-xhdpi",
    application = ScreenshotTestApp::class,
)
class ComponentScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun statCard_light() {
        composeRule.setContent {
            KalkulasaTheme(darkTheme = false) {
                Surface {
                    StatCard(
                        label = "Omzet hari ini",
                        value = "Rp1.250.000",
                        modifier = Modifier.width(320.dp).padding(16.dp),
                    )
                }
            }
        }
        composeRule.onRoot().captureRoboImage()
    }

    @Test
    fun statCard_dark() {
        composeRule.setContent {
            KalkulasaTheme(darkTheme = true) {
                Surface {
                    StatCard(
                        label = "Omzet hari ini",
                        value = "Rp1.250.000",
                        modifier = Modifier.width(320.dp).padding(16.dp),
                    )
                }
            }
        }
        composeRule.onRoot().captureRoboImage()
    }

    @Test
    fun sharedFields_light() {
        composeRule.setContent {
            KalkulasaTheme(darkTheme = false) {
                Surface {
                    Column(
                        modifier = Modifier.width(320.dp).padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        KalkulasaListRow(
                            title = "Kopi Susu",
                            subtitle = "12 pcs",
                            value = "Rp5.000",
                        )
                        AmountField(
                            value = "50000",
                            onValueChange = {},
                            label = "Jumlah",
                        )
                    }
                }
            }
        }
        composeRule.onRoot().captureRoboImage()
    }
}
