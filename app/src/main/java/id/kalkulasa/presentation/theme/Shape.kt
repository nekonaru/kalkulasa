package id.kalkulasa.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Shape scale with generous radii. Cards use large, chips use small and
 * bottom sheets use extraLarge. Every shape stays a rounded rectangle so the
 * app reads as soft but still structured.
 */
val KalkulasaShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)
