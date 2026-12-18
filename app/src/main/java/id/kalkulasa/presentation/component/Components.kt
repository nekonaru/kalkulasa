package id.kalkulasa.presentation.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Inbox
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.drawText
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import id.kalkulasa.R
import id.kalkulasa.presentation.theme.KalkulasaMotion
import id.kalkulasa.presentation.theme.KalkulasaSpacing
import id.kalkulasa.presentation.theme.rememberReducedMotion

/** Standard back affordance for secondary screens: arrow icon, always aligned. */
@Composable
fun KalkulasaBackButton(onBack: () -> Unit) {
    IconButton(onClick = onBack) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.button_back),
        )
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
    Column(
        modifier = modifier.fillMaxWidth().padding(KalkulasaSpacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
    ) {
        Box(
            modifier = Modifier.size(88.dp),
            contentAlignment = Alignment.Center,
        ) {
            val halo = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
            val ring = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
            Canvas(modifier = Modifier.size(88.dp)) {
                drawCircle(
                    color = halo,
                    radius = size.minDimension / 2,
                )
                drawCircle(
                    color = ring,
                    radius = size.minDimension * 0.32f,
                    style = Stroke(width = 2f),
                )
                drawCircle(
                    color = ring,
                    radius = size.minDimension * 0.42f,
                    style = Stroke(width = 1.5f),
                )
            }
            Icon(icon, contentDescription = null, modifier = Modifier.size(44.dp), tint = MaterialTheme.colorScheme.primary)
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

/** Big number stat card used on Beranda and Laporan. Icon sits in a tonal chip. */
@Composable
fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface,
    icon: ImageVector? = null,
) {
    Card(
        // One TalkBack stop per card: label and value are read together.
        modifier = modifier.semantics(mergeDescendants = true) {},
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Column(modifier = Modifier.padding(KalkulasaSpacing.lg), verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm)) {
                icon?.let {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(MaterialTheme.shapes.small),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            it,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp),
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
                Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            val animate = !rememberReducedMotion()
            if (animate) {
                AnimatedContent(
                    targetState = value,
                    transitionSpec = {
                        fadeIn(tween(KalkulasaMotion.medium)) togetherWith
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
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            // Mark section titles as headings so TalkBack can jump between them.
            modifier = Modifier.semantics { heading() },
        )
        trailing?.invoke()
    }
}

@Composable
fun LabeledValueRow(label: String, value: String, modifier: Modifier = Modifier, emphasize: Boolean = false) {
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 6.dp),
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
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

/** Standard tonal card. Elevation stays flat; separation comes from tone. */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun KalkulasaCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier,
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            content = content,
        )
    } else {
        Card(
            modifier = modifier,
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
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
            modifier = Modifier.fillMaxWidth().padding(KalkulasaSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
        ) {
            icon?.let {
                Icon(it, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge, maxLines = 2)
                subtitle?.let {
                    Text(
                        it,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                    )
                }
            }
            if (trailing != null) {
                trailing()
            } else if (value != null) {
                Text(value, style = MaterialTheme.typography.titleMedium, color = valueColor)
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
        prefix = { Text("Rp ") },
        singleLine = true,
        isError = isError,
        supportingText = supportingText,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
        singleLine = true,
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
    FilterChip(selected = selected, onClick = onClick, label = { Text(label) }, modifier = modifier)
}

/** Horizontally scrollable row of filter chips. */
@Composable
fun KalkulasaChipRow(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Row(
        modifier = modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.xs + 2.dp),
        content = { content() },
    )
}

/** Pulsing placeholder rows while a list loads. Static under reduced motion. */
@Composable
fun KalkulasaSkeletonList(rows: Int = 3, modifier: Modifier = Modifier) {
    val reduced = rememberReducedMotion()
    val alpha = if (reduced) {
        0.5f
    } else {
        val transition = androidx.compose.animation.core.rememberInfiniteTransition(label = "skeleton")
        val animated by transition.animateFloat(
            initialValue = 0.45f,
            targetValue = 1f,
            animationSpec = androidx.compose.animation.core.infiniteRepeatable(
                animation = tween(KalkulasaMotion.long),
                repeatMode = androidx.compose.animation.core.RepeatMode.Reverse,
            ),
            label = "skeletonAlpha",
        )
        animated
    }
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.md),
    ) {
        repeat(rows) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .clip(MaterialTheme.shapes.large)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = alpha)),
            )
        }
    }
}

/** Centered loading placeholder with the theme progress indicator. */
@Composable
fun KalkulasaLoadingState(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth().padding(KalkulasaSpacing.xxl), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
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
    val muted = MaterialTheme.colorScheme.onSurfaceVariant
    val maxValue = remember(points) { points.maxOf { maxOf(it.second, 1L) }.toFloat() }
    val labelStyle = MaterialTheme.typography.labelSmall.copy(color = muted)
    val textMeasurer = androidx.compose.ui.text.rememberTextMeasurer()
    val labelStep = remember(points.size) { maxOf(1, (points.size + 6) / 7) }
    val progress = remember(points) { androidx.compose.animation.core.Animatable(0f) }
    val reducedMotion = rememberReducedMotion()
    androidx.compose.runtime.LaunchedEffect(points) {
        if (reducedMotion) {
            progress.snapTo(1f)
        } else {
            progress.animateTo(1f, tween(KalkulasaMotion.long))
        }
    }
    var selectedIndex by remember(points) {
        androidx.compose.runtime.mutableStateOf<Int?>(null)
    }
    val effectiveIndex = selectedIndex ?: points.lastIndex
    val secondary = MaterialTheme.colorScheme.secondary
    Column(modifier = modifier) {
    Canvas(
        modifier = Modifier.fillMaxWidth().height(150.dp).semantics {
            this.contentDescription = contentDescription
        }.pointerInput(points) {
            detectTapGestures { offset ->
                val slot = size.width / points.size
                if (slot > 0f) {
                    selectedIndex = (offset.x / slot).toInt().coerceIn(points.indices)
                }
            }
        },
    ) {
        val slot = size.width / points.size
        points.forEachIndexed { index, (label, value) ->
            val barWidth = slot * 0.6f
            val left = index * slot + (slot - barWidth) / 2
            val barHeight = (value.toFloat() / maxValue) * (size.height * 0.78f) * progress.value
            drawRoundRect(
                color = if (index == effectiveIndex) secondary else primary,
                topLeft = androidx.compose.ui.geometry.Offset(left, size.height - barHeight - 24f),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(5f, 5f),
            )
            if (index % labelStep == 0 || index == points.lastIndex) {
                val measured = textMeasurer.measure(label, labelStyle)
                drawText(
                    textMeasurer = textMeasurer,
                    text = label,
                    topLeft = androidx.compose.ui.geometry.Offset(
                        left + (barWidth - measured.size.width) / 2,
                        size.height - 14f,
                    ),
                    style = labelStyle,
                )
            }
        }
    }
    val selected = points[effectiveIndex]
    Text(
        "${selected.first} · ${id.kalkulasa.core.util.RupiahFormatter.format(selected.second)}",
        style = MaterialTheme.typography.bodySmall,
        color = muted,
        modifier = Modifier.padding(top = KalkulasaSpacing.xs),
    )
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
    val palette = listOf(
        Color(0xFF0F4C5C), Color(0xFFF5A623), Color(0xFF2E7D32), Color(0xFFC05621),
        Color(0xFF1565C0), Color(0xFF6A1B9A), Color(0xFFAD1457), Color(0xFF607D8B),
    )
    val progress = remember(items) { androidx.compose.animation.core.Animatable(0f) }
    val reducedMotion = rememberReducedMotion()
    androidx.compose.runtime.LaunchedEffect(items) {
        if (reducedMotion) {
            progress.snapTo(1f)
        } else {
            progress.animateTo(1f, tween(KalkulasaMotion.long))
        }
    }
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.lg),
    ) {
        Canvas(
            modifier = Modifier.size(120.dp).semantics {
                this.contentDescription = contentDescription
            },
        ) {
            var startAngle = -90f
            items.forEachIndexed { index, (_, value) ->
                val sweep = value.toFloat() / total.toFloat() * 360f * progress.value
                drawArc(
                    color = palette[index % palette.size],
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    style = Stroke(width = 28f, cap = androidx.compose.ui.graphics.StrokeCap.Butt),
                )
                startAngle += sweep
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.xs),
        ) {
            items.forEachIndexed { index, (label, value) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
                ) {
                    Box(
                        modifier = Modifier.size(10.dp).clip(MaterialTheme.shapes.extraSmall),
                    ) {
                        Canvas(modifier = Modifier.size(10.dp)) {
                            drawCircle(color = palette[index % palette.size])
                        }
                    }
                    Text(
                        label,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                    )
                    Text(
                        String.format(java.util.Locale.getDefault(), "%.1f%%", value.toFloat() / total.toFloat() * 100f),
                        style = MaterialTheme.typography.bodyMedium,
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
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
    ) {
        Column(
            modifier = Modifier.padding(KalkulasaSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(KalkulasaSpacing.sm),
        ) {
            Text(title, color = MaterialTheme.colorScheme.onErrorContainer)
            TextButton(onClick = onRetry) {
                Text(stringResource(R.string.button_retry))
            }
        }
    }
}
