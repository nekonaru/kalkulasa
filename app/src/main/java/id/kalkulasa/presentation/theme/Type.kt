package id.kalkulasa.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Tabular figures keep money and counts from jittering as values change.
private fun tabular(style: TextStyle) = style.copy(fontFeatureSettings = "tnum")

/**
 * Expressive scale: heavy, tightly tracked display styles for money and page
 * titles, calm body styles for reading, and spaced labels for metadata.
 */
val KalkulasaTypography = Typography(
    displayLarge = tabular(TextStyle(fontSize = 48.sp, fontWeight = FontWeight.Black, lineHeight = 54.sp, letterSpacing = (-1.5).sp)),
    displayMedium = tabular(TextStyle(fontSize = 40.sp, fontWeight = FontWeight.Black, lineHeight = 46.sp, letterSpacing = (-1.2).sp)),
    displaySmall = tabular(TextStyle(fontSize = 34.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 40.sp, letterSpacing = (-0.8).sp)),
    headlineLarge = tabular(TextStyle(fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 36.sp, letterSpacing = (-0.6).sp)),
    headlineMedium = tabular(TextStyle(fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 32.sp, letterSpacing = (-0.4).sp)),
    headlineSmall = tabular(TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp, letterSpacing = (-0.2).sp)),
    titleLarge = tabular(TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold, lineHeight = 26.sp, letterSpacing = (-0.1).sp)),
    titleMedium = tabular(TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp)),
    titleSmall = tabular(TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, lineHeight = 20.sp)),
    bodyLarge = tabular(TextStyle(fontSize = 16.sp, lineHeight = 24.sp)),
    bodyMedium = tabular(TextStyle(fontSize = 14.sp, lineHeight = 21.sp)),
    bodySmall = tabular(TextStyle(fontSize = 12.sp, lineHeight = 17.sp)),
    labelLarge = tabular(TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, lineHeight = 20.sp, letterSpacing = 0.1.sp)),
    labelMedium = tabular(TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium, lineHeight = 16.sp, letterSpacing = 0.3.sp)),
    labelSmall = tabular(TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Medium, lineHeight = 14.sp, letterSpacing = 0.5.sp)),
)
