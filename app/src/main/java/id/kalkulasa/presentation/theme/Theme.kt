package id.kalkulasa.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** Lets components pick shadows, borders and overlays for the active theme. */
val LocalDarkTheme = staticCompositionLocalOf { false }

private val LightColors = lightColorScheme(
    primary = KoralSenja,
    onPrimary = Color(0xFFFFF9EC),
    primaryContainer = Color(0xFFFFDFCE),
    onPrimaryContainer = Color(0xFF4A1400),
    inversePrimary = Color(0xFFFFB59A),
    secondary = TealLumbungLight,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = TealMist,
    onSecondaryContainer = Color(0xFF06332E),
    tertiary = Color(0xFF6B3A5B),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF3D9E8),
    onTertiaryContainer = Color(0xFF33102A),
    background = KremKasa,
    onBackground = TintaMalam,
    surface = KremSurface,
    onSurface = TintaMalam,
    surfaceVariant = Color(0xFFF1E6D2),
    onSurfaceVariant = Color(0xFF4C4540),
    surfaceTint = KoralSenja,
    inverseSurface = Color(0xFF241612),
    inverseOnSurface = Color(0xFFFFF1DE),
    error = RugiRaw,
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    outline = Color(0xFF85776A),
    outlineVariant = Color(0xFFDED2BF),
    scrim = Color(0xFF000000),
    surfaceBright = KremSurface,
    surfaceDim = Color(0xFFE9DEC9),
    surfaceContainer = Color(0xFFF6EDDB),
    surfaceContainerHigh = Color(0xFFF0E4CD),
    surfaceContainerHighest = Color(0xFFEAE0C8),
    surfaceContainerLow = Color(0xFFFCF6E9),
    surfaceContainerLowest = Color(0xFFFFFFFF),
)

private val DarkColors = darkColorScheme(
    primary = KoralSenjaLight,
    onPrimary = Color(0xFF571F00),
    primaryContainer = Color(0xFF7A2E10),
    onPrimaryContainer = Color(0xFFFFD9C7),
    inversePrimary = KoralSenja,
    secondary = Color(0xFF7AD1C3),
    onSecondary = Color(0xFF003C35),
    secondaryContainer = Color(0xFF144B44),
    onSecondaryContainer = Color(0xFFBFEFE6),
    tertiary = Color(0xFFE3B7D4),
    onTertiary = Color(0xFF4A1E3E),
    tertiaryContainer = Color(0xFF5C2D4E),
    onTertiaryContainer = Color(0xFFFFD9F0),
    background = KremKasaDark,
    onBackground = Color(0xFFFFF1DE),
    surface = Color(0xFF211713),
    onSurface = Color(0xFFFFF1DE),
    surfaceVariant = Color(0xFF3A2A20),
    onSurfaceVariant = Color(0xFFD8C9BA),
    surfaceTint = KoralSenjaLight,
    inverseSurface = Color(0xFFFFF1DE),
    inverseOnSurface = Color(0xFF2B1A12),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF97857A),
    outlineVariant = Color(0xFF4A3A30),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF33231B),
    surfaceDim = KremKasaDark,
    surfaceContainer = Color(0xFF2A1D16),
    surfaceContainerHigh = Color(0xFF35251C),
    surfaceContainerHighest = Color(0xFF423026),
    surfaceContainerLow = Color(0xFF1D130E),
    surfaceContainerLowest = Color(0xFF140C08),
)

@Composable
fun KalkulasaTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val extended = if (darkTheme) DarkExtendedColors else LightExtendedColors
    CompositionLocalProvider(
        LocalExtendedColors provides extended,
        LocalDarkTheme provides darkTheme,
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = KalkulasaTypography,
            shapes = KalkulasaShapes,
            content = content,
        )
    }
}
