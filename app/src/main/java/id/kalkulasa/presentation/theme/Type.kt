package id.kalkulasa.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Tabular figures keep money and counts from jittering as values change.
private fun tabular(style: TextStyle) = style.copy(fontFeatureSettings = "tnum")

val KalkulasaTypography = Typography(
    displaySmall = tabular(TextStyle(fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 44.sp)),
    headlineLarge = tabular(TextStyle(fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 40.sp)),
    headlineMedium = tabular(TextStyle(fontSize = 26.sp, fontWeight = FontWeight.Bold, lineHeight = 34.sp)),
    headlineSmall = tabular(TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold, lineHeight = 30.sp)),
    titleLarge = tabular(TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp)),
    titleMedium = tabular(TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp)),
    titleSmall = tabular(TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, lineHeight = 20.sp)),
    bodyLarge = tabular(TextStyle(fontSize = 16.sp, lineHeight = 24.sp)),
    bodyMedium = tabular(TextStyle(fontSize = 14.sp, lineHeight = 20.sp)),
    bodySmall = tabular(TextStyle(fontSize = 12.sp, lineHeight = 16.sp)),
    labelLarge = tabular(TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, lineHeight = 20.sp)),
    labelMedium = tabular(TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium, lineHeight = 16.sp)),
    labelSmall = tabular(TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Medium, lineHeight = 14.sp)),
)
