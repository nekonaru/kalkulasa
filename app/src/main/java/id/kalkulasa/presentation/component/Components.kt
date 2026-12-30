package id.kalkulasa.presentation.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Inbox
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.kalkulasa.R
import id.kalkulasa.core.util.RupiahFormatter
import androidx.compose.foundation.shape.RoundedCornerShape
import id.kalkulasa.presentation.theme.AmberCuan
import id.kalkulasa.presentation.theme.HeroInk
import id.kalkulasa.presentation.theme.KalkulasaCardShape
import id.kalkulasa.presentation.theme.KalkulasaMotion
import id.kalkulasa.presentation.theme.OnHero
import id.kalkulasa.presentation.theme.KalkulasaSpacing
import id.kalkulasa.presentation.theme.LocalDarkTheme
import id.kalkulasa.presentation.theme.pressScale
import id.kalkulasa.presentation.theme.rememberReducedMotion
import kotlin.math.min

/**
 * The Kalkulasa mark: a rounded teal tile with the cream cash register and one
 * amber key. Drawn in code so it stays crisp at every size and follows the
 * theme instead of shipping another bitmap.
 */
@Composable
fun KalkulasaMark(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    containerColor: Color = HeroInk,
    contentColor: Color = OnHero,
    accentColor: Color = AmberCuan,
) {
    Canvas(modifier = modifier.size(size)) {
        val s = this.size.minDimension
        drawRoundRect(color = containerColor, cornerRadius = CornerRadius(s * 0.30f))

        val archWidth = s * 0.56f
        val archHeight = s * 0.19f
        val archTop = s * 0.27f
        drawArc(
            color = contentColor,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset((s - archWidth) / 2f, archTop),
            size = Size(archWidth, archHeight * 2f),
        )

        val padWidth = s * 0.50f
        val padHeight = s * 0.25f
        val padLeft = (s - padWidth) / 2f
        val padTop = s * 0.46f
        drawRoundRect(
            color = contentColor,
            topLeft = Offset(padLeft, padTop),
            size = Size(padWidth, padHeight),
            cornerRadius = CornerRadius(s * 0.06f),
        )

        val keyRadius = s * 0.032f
        val keyGap = padWidth * 0.145f
        val keyStartX = padLeft + padWidth * 0.28f
        val keyRows = listOf(padTop + padHeight * 0.32f, padTop + padHeight * 0.68f)
        keyRows.forEachIndexed { row, y ->
            repeat(3) { column ->
                drawCircle(
                    color = if (row == 1 && column == 2) accentColor else containerColor,
                    radius = keyRadius,
                    center = Offset(keyStartX + column * keyGap * 2f, y),
                )
            }
        }
    }
}

/** Standard back affordance for secondary screens: arrow icon, always aligned. */
@Composable
fun KalkulasaBackButton(onBack: () -> Unit) {
    FilledTonalIconButton(
        onClick = onBack,
        modifier = Modifier.size(40.dp),
        colors = IconButtonDefaults.filledTonalIconButtonColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.button_back),
            modifier = Modifier.size(20.dp),
        )
    }
}

/** Tonal icon medallion used by rows, stats and empty states. */
@Composable
fun KalkulasaIconMedallion(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 22.dp,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.primary,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(percent = 35))
            .background(containerColor),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(iconSize), tint = contentColor)
    }
}

/** Friendly empty state with a call to action, per the product principle. */
@Composable
fun KalkulasaEmptyState(
    title: String,
    body: String,
    icon: ImageVector = Icons.Rounded.Inbox,
    action: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val reduced = rememberReducedMotion()
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(if (reduced) 0 else KalkulasaMotion.medium),
        label = "emptyAlpha",
    )
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.92f,
        animationSpec = KalkulasaMotion.softSpring,
        label = "emptyScale",
    )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(KalkulasaSpacing.xxl)
            .graphicsLayer {
                this.alpha = alpha
                scaleX = scale
                scaleY = scale
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
    ) {
        Box(modifier = Modifier.size(104.dp), contentAlignment = Alignment.Center) {
            val halo = MaterialTheme.colorScheme.primary.copy(alpha = 0.07f)
            val ring = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
            val accent = MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)
            Canvas(modifier = Modifier.size(104.dp)) {
                drawCircle(color = halo, radius = size.minDimension / 2)
                drawCircle(color = ring, radius = size.minDimension * 0.40f, style = Stroke(width = 1.5f))
                drawCircle(color = ring, radius = size.minDimension * 0.30f, style = Stroke(width = 1.5f))
                drawArc(
                    color = accent,
                    startAngle = -55f,
                    sweepAngle = 74f,
                    useCenter = false,
                    style = Stroke(width = 3f, cap = StrokeCap.Round),
                    topLeft = Offset(size.width * 0.14f, size.height * 0.14f),
                    size = Size(size.width * 0.72f, size.height * 0.72f),
                )
            }
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(28.dp), tint = MaterialTheme.colorScheme.primary)
            }
        }
        Text(title, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
        if (body.isNotBlank()) {
            Text(
                body,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        action?.invoke()
    }
}

/** Small status pill: icon plus short label in a tonal capsule. */
@Composable
fun KalkulasaPill(
    text: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    containerColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSecondaryContainer,
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(containerColor)
            .padding(horizontal = KalkulasaSpacing.sm, vertical = KalkulasaSpacing.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.xs),
    ) {
        icon?.let { Icon(it, contentDescription = null, modifier = Modifier.size(14.dp), tint = contentColor) }
        Text(text, style = MaterialTheme.typography.labelSmall, color = contentColor)
    }
}

/** Big number stat card used on Beranda and Laporan. Icon sits in a tonal chip. */
@Composable
fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueColor: Color = MaterialTheme.colorScheme.onSurface,
    icon: ImageVector? = null,
) {
    val border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    Card(
        // One TalkBack stop per card: label and value are read together.
        modifier = modifier.semantics(mergeDescendants = true) {},
        shape = KalkulasaCardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        elevation = CardDefaults.cardElevation(defaultElevation = if (LocalDarkTheme.current) 0.dp else 1.dp),
        border = border,
    ) {
        Column(
            modifier = Modifier.padding(KalkulasaSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                AmberCuan,
                                MaterialTheme.colorScheme.secondary,
                            ),
                        ),
                    ),
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
            ) {
                if (icon != null) {
                    KalkulasaIconMedallion(icon = icon, size = 34.dp, iconSize = 19.dp)
                } else {
                    Box(
                        modifier = Modifier
                            .size(width = 16.dp, height = 3.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.secondary),
                    )
                }
                Text(
                    label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                )
            }
            val animate = !rememberReducedMotion()
            if (animate) {
                AnimatedContent(
                    targetState = value,
                    transitionSpec = {
                        (fadeIn(tween(KalkulasaMotion.medium)) +
                            slideInVertically(tween(KalkulasaMotion.medium)) { it / 3 }) togetherWith
                            fadeOut(tween(KalkulasaMotion.short))
                    },
                    label = "statValue",
                ) { current ->
                    Text(
                        current,
                        style = MaterialTheme.typography.headlineMedium,
                        color = valueColor,
                        maxLines = 1,
                    )
                }
            } else {
                Text(
                    value,
                    style = MaterialTheme.typography.headlineMedium,
                    color = valueColor,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, modifier: Modifier = Modifier, trailing: (@Composable () -> Unit)? = null) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
        ) {
            Box(
                modifier = Modifier
                    .size(width = 10.dp, height = 22.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary,
                            ),
                        ),
                    ),
            )
            Text(
                title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                // Mark section titles as headings so TalkBack can jump between them.
                modifier = Modifier.semantics { heading() },
            )
        }
        trailing?.invoke()
    }
}

@Composable
fun LabeledValueRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    emphasize: Boolean = false,
    valueColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            label,
            style = if (emphasize) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            value,
            style = if (emphasize) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyLarge,
            color = if (emphasize) valueColor else MaterialTheme.colorScheme.onSurface,
        )
    }
}

/** Standard tonal card. Elevation stays flat; separation comes from tone and a hairline border. */
@Composable
fun KalkulasaCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLowest,
    content: @Composable ColumnScope.() -> Unit,
) {
    val border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
    val elevation = CardDefaults.cardElevation(defaultElevation = if (LocalDarkTheme.current) 0.dp else 1.dp)
    if (onClick != null) {
        val interaction = remember { MutableInteractionSource() }
        Card(
            onClick = onClick,
            modifier = modifier.pressScale(interaction),
            shape = KalkulasaCardShape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = elevation,
            border = border,
            interactionSource = interaction,
            content = content,
        )
    } else {
        Card(
            modifier = modifier,
            shape = KalkulasaCardShape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = elevation,
            border = border,
            content = content,
        )
    }
}

/** Standard list row with optional icon, subtitle, and trailing value. */
@Composable
fun KalkulasaListRow(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    value: String? = null,
    valueColor: Color = MaterialTheme.colorScheme.primary,
    icon: ImageVector? = null,
    onClick: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    KalkulasaCard(modifier = modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = KalkulasaSpacing.lg, vertical = KalkulasaSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
        ) {
            icon?.let {
                KalkulasaIconMedallion(icon = it, size = 40.dp, iconSize = 21.dp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium, maxLines = 2)
                subtitle?.let {
                    Text(
                        it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                    )
                }
            }
            if (trailing != null) {
                trailing()
            } else if (value != null) {
                Text(value, style = MaterialTheme.typography.titleSmall, color = valueColor)
            }
        }
    }
}

/** Rupiah amount field: digit-only input with the currency prefix built in. */
@Composable
fun AmountField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    supportingText: (@Composable () -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = { onValueChange(it.filter(Char::isDigit).take(15)) },
        label = { Text(label) },
        prefix = {
            Text(
                "Rp",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )
        },
        singleLine = true,
        isError = isError,
        supportingText = supportingText,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = MaterialTheme.shapes.medium,
        textStyle = MaterialTheme.typography.bodyLarge.copy(fontFeatureSettings = "tnum"),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ),
        modifier = modifier.fillMaxWidth(),
    )
}

/** Standard search field with a leading search icon. */
@Composable
fun SearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    onClear: (() -> Unit)? = null,
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, style = MaterialTheme.typography.bodyMedium) },
        leadingIcon = {
            Icon(
                Icons.Rounded.Search,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        },
        trailingIcon = if (value.isNotEmpty() && onClear != null) {
            {
                IconButton(onClick = onClear) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.button_clear),
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        } else {
            null
        },
        singleLine = true,
        shape = RoundedCornerShape(20.dp),
        textStyle = MaterialTheme.typography.bodyLarge,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
        ),
        modifier = modifier.fillMaxWidth(),
    )
}

/** One selectable chip in the shared style. */
@Composable
fun KalkulasaFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        modifier = modifier,
        shape = CircleShape,
        leadingIcon = {
            // Fixed slot keeps the chip width stable when selection toggles.
            Box(
                modifier = Modifier.size(FilterChipDefaults.IconSize),
                contentAlignment = Alignment.Center,
            ) {
                if (selected) {
                    Icon(
                        Icons.Rounded.Check,
                        contentDescription = null,
                        modifier = Modifier.size(FilterChipDefaults.IconSize),
                    )
                }
            }
        },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = MaterialTheme.colorScheme.surface,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            selectedContainerColor = MaterialTheme.colorScheme.primary,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        ),
    )
}

/** Horizontally scrollable row of filter chips. */
@Composable
fun KalkulasaChipRow(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
        content = { content() },
    )
}

/** Shimmering placeholder rows while a list loads. Static under reduced motion. */
@Composable
fun KalkulasaSkeletonList(rows: Int = 3, modifier: Modifier = Modifier) {
    val reduced = rememberReducedMotion()
    val base = MaterialTheme.colorScheme.surfaceContainerHigh
    val highlight = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.65f)
    val sweep = if (reduced) {
        0f
    } else {
        val transition = rememberInfiniteTransition(label = "skeleton")
        val x by transition.animateFloat(
            initialValue = -400f,
            targetValue = 1200f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
            label = "skeletonSweep",
        )
        x
    }
    val brush = Brush.linearGradient(
        colors = listOf(base, highlight, base),
        start = Offset(sweep, 0f),
        end = Offset(sweep + 500f, 300f),
    )
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
    ) {
        repeat(rows) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(76.dp)
                    .clip(MaterialTheme.shapes.large)
                    .background(brush)
                    .padding(KalkulasaSpacing.lg),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(base),
                )
                Column(verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm)) {
                    Box(
                        modifier = Modifier
                            .width(150.dp)
                            .height(12.dp)
                            .clip(CircleShape)
                            .background(base),
                    )
                    Box(
                        modifier = Modifier
                            .width(90.dp)
                            .height(9.dp)
                            .clip(CircleShape)
                            .background(base),
                    )
                }
            }
        }
    }
}

/** Centered loading placeholder with the theme progress indicator. */
@Composable
fun KalkulasaLoadingState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(KalkulasaSpacing.xxl),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
            strokeWidth = 3.dp,
        )
    }
}

/** Animated bar chart for daily values. Labels thin out on long ranges. */
@Composable
fun KalkulasaBarsChart(
    points: List<Pair<String, Long>>,
    contentDescription: String,
    modifier: Modifier = Modifier,
) {
    if (points.isEmpty()) return
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val grid = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
    val muted = MaterialTheme.colorScheme.onSurfaceVariant
    val maxValue = remember(points) { points.maxOf { maxOf(it.second, 1L) }.toFloat() }
    val labelStyle = MaterialTheme.typography.labelSmall.copy(color = muted)
    val textMeasurer = rememberTextMeasurer()
    val labelStep = remember(points.size) { maxOf(1, (points.size + 6) / 7) }
    val progress = remember(points) { androidx.compose.animation.core.Animatable(0f) }
    val reducedMotion = rememberReducedMotion()
    LaunchedEffect(points) {
        if (reducedMotion) {
            progress.snapTo(1f)
        } else {
            progress.animateTo(1f, tween(KalkulasaMotion.long, easing = KalkulasaMotion.enter))
        }
    }
    var selectedIndex by remember(points) { mutableStateOf<Int?>(null) }
    val effectiveIndex = selectedIndex ?: points.lastIndex
    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .semantics { this.contentDescription = contentDescription }
                .pointerInput(points) {
                    detectTapGestures { offset ->
                        val slot = size.width / points.size
                        if (slot > 0f) {
                            selectedIndex = (offset.x / slot).toInt().coerceIn(points.indices)
                        }
                    }
                },
        ) {
            val slot = size.width / points.size
            val baseline = size.height - 24f
            val plotHeight = baseline * 0.86f
            // Quiet horizontal grid, drawn first so bars sit on top.
            listOf(0.25f, 0.5f, 0.75f, 1f).forEach { fraction ->
                val y = baseline - plotHeight * fraction
                drawLine(
                    color = grid,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1f,
                )
            }
            points.forEachIndexed { index, (label, value) ->
                val barWidth = slot * 0.56f
                val left = index * slot + (slot - barWidth) / 2
                val stagger = index * 0.06f
                val local = ((progress.value * (1f + points.size * 0.06f)) - stagger).coerceIn(0f, 1f)
                val barHeight = (value.toFloat() / maxValue) * plotHeight * local
                val selected = index == effectiveIndex
                val topColor = if (selected) secondary else primary
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(topColor, topColor.copy(alpha = 0.45f)),
                        startY = baseline - barHeight,
                        endY = baseline,
                    ),
                    topLeft = Offset(left, baseline - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(min(barWidth / 2f, 14f)),
                )
                if (index % labelStep == 0 || index == points.lastIndex) {
                    val measured = textMeasurer.measure(label, labelStyle)
                    drawText(
                        textMeasurer = textMeasurer,
                        text = label,
                        topLeft = Offset(
                            left + (barWidth - measured.size.width) / 2,
                            size.height - measured.size.height,
                        ),
                        style = labelStyle,
                    )
                }
            }
        }
        val selected = points[effectiveIndex]
        Row(
            modifier = Modifier.padding(top = KalkulasaSpacing.xs),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.xs),
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(secondary),
            )
            Text(
                "${selected.first} · ${RupiahFormatter.format(selected.second)}",
                style = MaterialTheme.typography.bodySmall,
                color = muted,
            )
        }
    }
}

/** Donut composition chart with a legend. Zero or empty input draws nothing. */
@Composable
fun KalkulasaDonutChart(
    items: List<Pair<String, Long>>,
    contentDescription: String,
    modifier: Modifier = Modifier,
) {
    val total = items.sumOf { it.second }
    if (items.isEmpty() || total <= 0L) return
    val palette = id.kalkulasa.presentation.theme.ChartPalette
    val track = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
    val progress = remember(items) { androidx.compose.animation.core.Animatable(0f) }
    val reducedMotion = rememberReducedMotion()
    LaunchedEffect(items) {
        if (reducedMotion) {
            progress.snapTo(1f)
        } else {
            progress.animateTo(1f, tween(KalkulasaMotion.long, easing = KalkulasaMotion.enter))
        }
    }
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.lg),
    ) {
        Canvas(
            modifier = Modifier
                .size(124.dp)
                .semantics { this.contentDescription = contentDescription },
        ) {
            val stroke = 30f
            val inset = stroke / 2f
            drawArc(
                color = track,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = stroke),
                topLeft = Offset(inset, inset),
                size = Size(size.width - stroke, size.height - stroke),
            )
            var startAngle = -90f
            items.forEachIndexed { index, (_, value) ->
                val fullSweep = value.toFloat() / total.toFloat() * 360f
                val sweep = ((fullSweep - 3f) * progress.value).coerceAtLeast(0f)
                drawArc(
                    color = palette[index % palette.size],
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    style = Stroke(width = stroke, cap = StrokeCap.Round),
                    topLeft = Offset(inset, inset),
                    size = Size(size.width - stroke, size.height - stroke),
                )
                startAngle += fullSweep * progress.value
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
        ) {
            items.forEachIndexed { index, (label, value) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(palette[index % palette.size]),
                    )
                    Text(
                        label,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                    )
                    Text(
                        String.format(java.util.Locale.getDefault(), "%.1f%%", value.toFloat() / total.toFloat() * 100f),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

/** Error card with a retry action, used wherever a load can fail. */
@Composable
fun KalkulasaErrorState(
    title: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = KalkulasaCardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.3f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(KalkulasaSpacing.lg),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                )
            }
            TextButton(onClick = onRetry) {
                Icon(
                    Icons.Rounded.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Text(stringResource(R.string.button_retry), modifier = Modifier.padding(start = 4.dp))
            }
        }
    }
}

/** Shared text style for amounts inside charts and dense rows. */
@Composable
fun amountTextStyle(): TextStyle =
    MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.2).sp)
