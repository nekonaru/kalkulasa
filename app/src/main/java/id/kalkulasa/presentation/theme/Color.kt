package id.kalkulasa.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Brand palette "Senja Lumbung": burnt coral carries actions and the cashier,
// deep teal ink carries heroes and the mark, warm paper stays the canvas.
// Raw values only build the color schemes; screens read Material roles or the
// semantic getters at the bottom of this file.
val TealLumbung = Color(0xFF0B4F4A)
val TealLumbungDark = Color(0xFF083B3E)
val TealLumbungLight = Color(0xFF0F766E)
val TealMist = Color(0xFFCCE7DF)
val TintaMalam = Color(0xFF2B1A12)
val KremKasa = Color(0xFFFAF1E2)
val KremKasaDark = Color(0xFF17100C)
val KremSurface = Color(0xFFFFFBF4)
val KoralSenja = Color(0xFFB93A0E)
val KoralSenjaLight = Color(0xFFFFB59A)

internal val AmberCuanRaw = Color(0xFFE8A317)
internal val AmberCuanDarkRaw = Color(0xFF8F5200)
internal val SuksesRaw = Color(0xFF1E7A4C)
internal val RugiRaw = Color(0xFFB3261E)
internal val InfoRaw = Color(0xFF2F6F8F)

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
    val info: Color,
    val heroStart: Color,
    val heroMid: Color,
    val heroEnd: Color,
    val heroGlow: Color,
    val onHero: Color,
    val chart: List<Color>,
)

internal val LightExtendedColors = ExtendedColors(
    success = SuksesRaw,
    danger = RugiRaw,
    warning = AmberCuanRaw,
    warningStrong = AmberCuanDarkRaw,
    info = InfoRaw,
    heroStart = TealLumbungDark,
    heroMid = Color(0xFF0B5C56),
    heroEnd = Color(0xFF123B4F),
    heroGlow = Color(0xFFFF8A5C),
    onHero = Color(0xFFFFF7E8),
    chart = listOf(
        Color(0xFFB93A0E),
        Color(0xFF0F766E),
        Color(0xFFE8A317),
        Color(0xFF6B3A5B),
        Color(0xFF1E7A4C),
        Color(0xFF2F6F8F),
        Color(0xFFC2543A),
        Color(0xFF5C6B70),
    ),
)

internal val DarkExtendedColors = ExtendedColors(
    success = Color(0xFF7FD6A2),
    danger = Color(0xFFFFB4AB),
    warning = Color(0xFFF7C65D),
    warningStrong = Color(0xFFFFD98A),
    info = Color(0xFF8FC7E8),
    heroStart = Color(0xFF0A3D42),
    heroMid = Color(0xFF0E5A52),
    heroEnd = Color(0xFF0D2E44),
    heroGlow = Color(0xFFFFB59A),
    onHero = Color(0xFFFFF7E8),
    chart = listOf(
        Color(0xFFFFB59A),
        Color(0xFF7AD1C3),
        Color(0xFFF5C563),
        Color(0xFFE3B7D4),
        Color(0xFF7FD6A2),
        Color(0xFF8FC7E8),
        Color(0xFFF2A18A),
        Color(0xFF9FB0B6),
    ),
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

/** Informational accent for neutral highlights. Adapts to dark theme. */
val Info: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.info

/** Colors for the branded hero surface. Text on it must use [OnHero]. */
val HeroBrush: Brush
    @Composable @ReadOnlyComposable
    get() = Brush.linearGradient(
        colors = listOf(
            LocalExtendedColors.current.heroStart,
            LocalExtendedColors.current.heroMid,
            LocalExtendedColors.current.heroEnd,
        ),
    )

/** Solid deep teal ink of the hero, used for the brand mark tile. */
val HeroInk: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.heroStart

/** Warm glow drawn over the hero gradient, behind the content. */
val HeroGlow: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.heroGlow

/** Text and icon color that stays readable on the hero surface. */
val OnHero: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.onHero

/** Categorical chart palette, ordered for maximum separation. */
val ChartPalette: List<Color>
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.chart
