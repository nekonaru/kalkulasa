package id.kalkulasa.presentation.theme

import android.provider.Settings
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/**
 * Motion tokens shared by every screen. Durations stay short and purposeful:
 * feedback is instant, content settles quickly, nothing blocks the user.
 */
object KalkulasaMotion {
    const val short = 110
    const val medium = 240
    const val long = 380
    const val stagger = 55

    // Material 3 standard, emphasized decelerate and accelerate curves.
    val standard: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    val enter: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
    val exit: Easing = CubicBezierEasing(0.3f, 0f, 1f, 1f)

    // Springs carry selection and press feedback. Expressive settles with a
    // hint of overshoot for the dock and hero numbers, soft stays calm.
    val softSpring: SpringSpec<Float> = spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow)
    val snappySpring: SpringSpec<Float> = spring(dampingRatio = 0.9f, stiffness = 650f)
    val expressiveSpring: SpringSpec<Float> = spring(dampingRatio = 0.74f, stiffness = 380f)
    val gentleSpring: SpringSpec<Float> = spring(dampingRatio = 0.86f, stiffness = Spring.StiffnessLow)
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

/**
 * Staggered entrance: fades in and rises a short distance on first
 * composition. Runs once per composition slot, skips the rise completely
 * under reduced motion.
 */
@Composable
fun Modifier.kalkulasaEnter(delayMillis: Int = 0): Modifier {
    val reduced = rememberReducedMotion()
    val progress = androidx.compose.runtime.remember { androidx.compose.animation.core.Animatable(0f) }
    androidx.compose.runtime.LaunchedEffect(Unit) {
        if (reduced || delayMillis < 0) {
            progress.snapTo(1f)
        } else {
            progress.animateTo(
                targetValue = 1f,
                animationSpec = androidx.compose.animation.core.tween(
                    durationMillis = KalkulasaMotion.long,
                    delayMillis = delayMillis,
                    easing = KalkulasaMotion.enter,
                ),
            )
        }
    }
    val risePx = with(androidx.compose.ui.platform.LocalDensity.current) { 18.dp.toPx() }
    val value = progress.value
    return this.graphicsLayer {
        alpha = value
        translationY = (1f - value) * risePx
        val s = 0.97f + 0.03f * value
        scaleX = s
        scaleY = s
    }
}

/**
 * Tactile press feedback: the surface dips slightly while held and springs
 * back on release. Skipped under reduced motion, and it never changes layout
 * bounds, only the drawn scale.
 */
@Composable
fun Modifier.pressScale(
    interactionSource: InteractionSource,
    pressedScale: Float = 0.94f,
): Modifier {
    val pressed by interactionSource.collectIsPressedAsState()
    val reduced = rememberReducedMotion()
    val scale by animateFloatAsState(
        targetValue = if (pressed && !reduced) pressedScale else 1f,
        animationSpec = KalkulasaMotion.snappySpring,
        label = "pressScale",
    )
    return this.graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}
