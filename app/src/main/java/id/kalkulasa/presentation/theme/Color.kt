package id.kalkulasa.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Brand palette "Lumbung": deep teal ink, warm paper and an amber highlight.
// Raw values only build the color schemes; screens read Material roles or the
// semantic getters at the bottom of this file.
val TealLumbung = Color(0xFF0C4553)
val TealLumbungDark = Color(0xFF062E39)
val TealLumbungLight = Color(0xFF1E6F80)
val TealMist = Color(0xFFD6EAE7)
val TintaMalam = Color(0xFF082A32)
val KremKasa = Color(0xFFFAF4E7)
val KremKasaDark = Color(0xFF0A171C)
val KremSurface = Color(0xFFFFFCF4)

internal val AmberCuanRaw = Color(0xFFE8A317)
internal val AmberCuanDarkRaw = Color(0xFF8F5200)
internal val SuksesRaw = Color(0xFF2E7D4F)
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
    heroStart = TealLumbung,
    heroEnd = TealLumbungDark,
    heroGlow = AmberCuanRaw,
    onHero = KremKasa,
    chart = listOf(
        Color(0xFF0F5A6B),
        Color(0xFFE8A317),
        Color(0xFFB4552D),
        Color(0xFF2E7D4F),
        Color(0xFF3B6FA0),
        Color(0xFF8A4E7D),
        Color(0xFFB24C63),
        Color(0xFF5C6B70),
    ),
)

internal val DarkExtendedColors = ExtendedColors(
    success = Color(0xFF7FD6A2),
    danger = Color(0xFFFFB4AB),
    warning = Color(0xFFF7C65D),
    warningStrong = Color(0xFFFFD98A),
    info = Color(0xFF8FC7E8),
    heroStart = Color(0xFF15505C),
    heroEnd = Color(0xFF0A2A32),
    heroGlow = Color(0xFFF7C65D),
    onHero = Color(0xFFFFF7E8),
    chart = listOf(
        Color(0xFF6FB3C4),
        Color(0xFFF5C563),
        Color(0xFFE8946F),
        Color(0xFF7FD6A2),
        Color(0xFF8FB8E0),
        Color(0xFFC99ABE),
        Color(0xFFE79AAE),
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
        colors = listOf(LocalExtendedColors.current.heroStart, LocalExtendedColors.current.heroEnd),
    )

/** Warm glow drawn over the hero gradient, behind the content. */
val HeroGlow: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.heroGlow

/** Text and icon color that stays readable on the hero surface. */
val OnHero: Color
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.onHero

/** Categorical chart palette, ordered for maximum separation. */
val ChartPalette: List<Color>
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current.chart
