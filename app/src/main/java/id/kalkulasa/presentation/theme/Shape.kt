package id.kalkulasa.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Expressive Senja scale. Cards use [KalkulasaCardShape] with one softer
 * bottom corner, chips and fields use small or medium, sheets extraLarge.
 */
val KalkulasaShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp),
)

/** Asymmetric card corner: generous on three sides, calmer at bottom start. */
val KalkulasaCardShape = RoundedCornerShape(
    topStart = 28.dp,
    topEnd = 28.dp,
    bottomEnd = 28.dp,
    bottomStart = 18.dp,
)
