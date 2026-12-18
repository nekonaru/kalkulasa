package id.kalkulasa.component

import android.app.Application
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import com.github.takahirom.roborazzi.captureRoboImage
import id.kalkulasa.presentation.component.AmountField
import id.kalkulasa.presentation.component.KalkulasaBarsChart
import id.kalkulasa.presentation.component.KalkulasaDonutChart
import id.kalkulasa.presentation.component.KalkulasaEmptyState
import id.kalkulasa.presentation.component.KalkulasaErrorState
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

    @Test
    fun barsChart_light() {
        composeRule.setContent {
            KalkulasaTheme(darkTheme = false) {
                Surface {
                    KalkulasaBarsChart(
                        points = listOf(
                            "Sen" to 120_000L,
                            "Sel" to 80_000L,
                            "Rab" to 200_000L,
                            "Kam" to 150_000L,
                            "Jum" to 260_000L,
                        ),
                        contentDescription = "Tren uji",
                        modifier = Modifier.width(320.dp).height(150.dp).padding(16.dp),
                    )
                }
            }
        }
        composeRule.onRoot().captureRoboImage()
    }

    @Test
    fun donutChart_dark() {
        composeRule.setContent {
            KalkulasaTheme(darkTheme = true) {
                Surface {
                    KalkulasaDonutChart(
                        items = listOf(
                            "Listrik" to 300_000L,
                            "Sewa" to 500_000L,
                            "Transportasi" to 200_000L,
                        ),
                        contentDescription = "Komposisi uji",
                        modifier = Modifier.width(320.dp).padding(16.dp),
                    )
                }
            }
        }
        composeRule.onRoot().captureRoboImage()
    }

    @Test
    fun statCard_largeFont() {
        composeRule.setContent {
            val base = androidx.compose.ui.platform.LocalDensity.current
            androidx.compose.runtime.CompositionLocalProvider(
                androidx.compose.ui.platform.LocalDensity provides
                    androidx.compose.ui.unit.Density(base.density, fontScale = 1.3f),
            ) {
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
        }
        composeRule.onRoot().captureRoboImage()
    }

    @Test
    fun errorAndEmpty_light() {
        composeRule.setContent {
            KalkulasaTheme(darkTheme = false) {
                Surface {
                    Column(
                        modifier = Modifier.width(320.dp).padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        KalkulasaErrorState(
                            title = "Tidak dapat memuat data",
                            onRetry = {},
                            modifier = Modifier.fillMaxWidth(),
                        )
                        KalkulasaEmptyState(
                            title = "Belum ada data",
                            body = "Data akan muncul di sini",
                        )
                    }
                }
            }
        }
        composeRule.onRoot().captureRoboImage()
    }
}
