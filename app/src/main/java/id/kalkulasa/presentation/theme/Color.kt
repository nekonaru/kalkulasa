package id.kalkulasa.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Brand palette. Raw values are only used to build the color schemes.
val TealLumbung = Color(0xFF0F4C5C)
val TealLumbungDark = Color(0xFF0A2A33)
val TealLumbungLight = Color(0xFF1E6A80)
val TintaMalam = Color(0xFF0A2A33)
val KremKasa = Color(0xFFFFF7E8)
val KremKasaDark = Color(0xFF1A2A30)

internal val AmberCuanRaw = Color(0xFFF5A623)
internal val AmberCuanDarkRaw = Color(0xFFB97A12)
internal val SuksesRaw = Color(0xFF2E7D32)
internal val RugiRaw = Color(0xFFC62828)

/**
 * Semantic colors that Material 3 does not model, resolved per light or dark
 * theme. Screens read them through the composable getters below.
 */
@Immutable
data class ExtendedColors(
    val success: Color,
    val danger: Color,
    val warning: Color,
    val warningStrong: Color,
)

internal val LightExtendedColors = ExtendedColors(
    success = SuksesRaw,
    danger = RugiRaw,
    warning = AmberCuanRaw,
    warningStrong = AmberCuanDarkRaw,
)

internal val DarkExtendedColors = ExtendedColors(
    success = Color(0xFF81C784),
    danger = Color(0xFFEF9A9A),
    warning = Color(0xFFFFD54F),
    warningStrong = Color(0xFFFFB74D),
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

/** Positive amount, active state, healthy stock. Adapts to dark theme. */
val Sukses: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.success

/** Negative amount, inactive state, low stock, overdue. Adapts to dark theme. */
val Rugi: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.danger

/** Highlight accent. Adapts to dark theme. */
val AmberCuan: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.warning

/** Stronger amber for text on light surfaces. Adapts to dark theme. */
val AmberCuanDark: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.warningStrong
