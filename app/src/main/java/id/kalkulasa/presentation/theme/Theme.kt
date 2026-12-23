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
    primary = TealLumbung,
    onPrimary = Color(0xFFFFF9EC),
    primaryContainer = TealMist,
    onPrimaryContainer = Color(0xFF06323C),
    inversePrimary = Color(0xFF9FD2DC),
    secondary = Color(0xFFA85F00),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFBE7BE),
    onSecondaryContainer = Color(0xFF4A3100),
    tertiary = Color(0xFF9C4A2F),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDACC),
    onTertiaryContainer = Color(0xFF3B0900),
    background = KremKasa,
    onBackground = TintaMalam,
    surface = KremSurface,
    onSurface = TintaMalam,
    surfaceVariant = Color(0xFFEFE8D9),
    onSurfaceVariant = Color(0xFF414C50),
    surfaceTint = TealLumbung,
    inverseSurface = Color(0xFF26343A),
    inverseOnSurface = Color(0xFFF3ECDF),
    error = RugiRaw,
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    outline = Color(0xFF7A8A8E),
    outlineVariant = Color(0xFFD8D1C2),
    scrim = Color(0xFF000000),
    surfaceBright = KremSurface,
    surfaceDim = Color(0xFFE8E1D3),
    surfaceContainer = Color(0xFFF6F0E3),
    surfaceContainerHigh = Color(0xFFF0E9DA),
    surfaceContainerHighest = Color(0xFFEAE3D3),
    surfaceContainerLow = Color(0xFFFCF7EC),
    surfaceContainerLowest = Color(0xFFFFFFFF),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8FD3DC),
    onPrimary = Color(0xFF00363F),
    primaryContainer = Color(0xFF14454F),
    onPrimaryContainer = Color(0xFFC7EDF2),
    inversePrimary = TealLumbung,
    secondary = Color(0xFFF5C563),
    onSecondary = Color(0xFF3A2A00),
    secondaryContainer = Color(0xFF54400E),
    onSecondaryContainer = Color(0xFFFFE3A8),
    tertiary = Color(0xFFFFB59C),
    onTertiary = Color(0xFF5A1A00),
    tertiaryContainer = Color(0xFF7A2E12),
    onTertiaryContainer = Color(0xFFFFDACC),
    background = Color(0xFF0A171C),
    onBackground = Color(0xFFEFE7D8),
    surface = Color(0xFF101F24),
    onSurface = Color(0xFFEFE7D8),
    surfaceVariant = Color(0xFF1E333A),
    onSurfaceVariant = Color(0xFFC4D0D3),
    surfaceTint = Color(0xFF8FD3DC),
    inverseSurface = Color(0xFFE4DFD4),
    inverseOnSurface = Color(0xFF2A363B),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF879599),
    outlineVariant = Color(0xFF354147),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF26363C),
    surfaceDim = Color(0xFF0A171C),
    surfaceContainer = Color(0xFF16272D),
    surfaceContainerHigh = Color(0xFF1B2E34),
    surfaceContainerHighest = Color(0xFF20363C),
    surfaceContainerLow = Color(0xFF122227),
    surfaceContainerLowest = Color(0xFF081419),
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
