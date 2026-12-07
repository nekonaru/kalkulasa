package id.kalkulasa.presentation.theme

import android.provider.Settings
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

/** Motion tokens shared by every screen. Keep durations short and purpose-driven. */
object KalkulasaMotion {
    const val short = 150
    const val medium = 300
    const val long = 500

    val standard: Easing = FastOutSlowInEasing
    val enter: Easing = LinearOutSlowInEasing
    val exit: Easing = FastOutLinearInEasing
}

/**
 * True when the user turned system animations off. Screens should then skip
 * decorative motion and only change state instantly.
 */
@Composable
fun rememberReducedMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        Settings.Global.getFloat(
            context.contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1f,
        ) == 0f
    }
}
