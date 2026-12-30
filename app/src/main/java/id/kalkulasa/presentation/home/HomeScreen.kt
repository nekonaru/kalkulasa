package id.kalkulasa.presentation.home

import androidx.activity.compose.ReportDrawnWhen
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.TrendingDown
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.material.icons.rounded.Receipt
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.kalkulasa.R
import id.kalkulasa.core.util.RupiahFormatter
import id.kalkulasa.domain.model.DailyPoint
import id.kalkulasa.domain.model.ProductSales
import id.kalkulasa.domain.usecase.BackupReminderUseCase
import id.kalkulasa.domain.usecase.KesehatanUsahaUseCase
import id.kalkulasa.presentation.component.KalkulasaCard
import id.kalkulasa.presentation.component.KalkulasaChipRow
import id.kalkulasa.presentation.component.KalkulasaEmptyState
import id.kalkulasa.presentation.component.KalkulasaErrorState
import id.kalkulasa.presentation.component.KalkulasaFilterChip
import id.kalkulasa.presentation.component.KalkulasaIconMedallion
import id.kalkulasa.presentation.component.KalkulasaPill
import id.kalkulasa.presentation.component.OnLifecycleResume
import id.kalkulasa.presentation.component.SectionHeader
import id.kalkulasa.presentation.component.StatCard
import id.kalkulasa.presentation.theme.AmberCuan
import id.kalkulasa.presentation.theme.AmberCuanDark
import id.kalkulasa.presentation.theme.HeroBrush
import id.kalkulasa.presentation.theme.HeroGlow
import id.kalkulasa.presentation.theme.KalkulasaMotion
import id.kalkulasa.presentation.theme.OnHero
import id.kalkulasa.presentation.theme.Rugi
import id.kalkulasa.presentation.theme.Sukses
import id.kalkulasa.presentation.theme.kalkulasaEnter
import id.kalkulasa.presentation.theme.pressScale
import id.kalkulasa.presentation.theme.rememberReducedMotion
import kotlin.math.max
import kotlin.math.roundToInt

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenCashier: () -> Unit,
    onOpenPiutang: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenStock: () -> Unit = {},
    onOpenFinance: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val warungMode by viewModel.warungMode.collectAsStateWithLifecycle()
    val widgets by viewModel.homeWidgets.collectAsStateWithLifecycle()
    val lastBackup by viewModel.lastBackupDay.collectAsStateWithLifecycle()
    val backupDays = remember(lastBackup) {
        BackupReminderUseCase.daysSince(lastBackup, System.currentTimeMillis())
    }
    val needsBackup = BackupReminderUseCase.needsReminder(lastBackup, System.currentTimeMillis())
    val context = LocalContext.current
    val activeWidgets = widgets.ifEmpty { setOf("stats", "health", "trend", "best", "target") }
    OnLifecycleResume { viewModel.refresh() }

    // Report fully drawn only after the first home load finishes, so startup
    // profiles include the asynchronous home queries instead of stopping at
    // the first frame.
    ReportDrawnWhen { !state.loading }

    // Pull to refresh: the indicator hides as soon as a new state arrives.
    var pullRefreshing by remember { mutableStateOf(false) }
    LaunchedEffect(state) { pullRefreshing = false }

    Box(modifier = Modifier.fillMaxSize()) {
        // Soft ambient color fields behind the content, cheap to draw and
        // subtle enough to never compete with the cards.
        val primary = MaterialTheme.colorScheme.primary
        val secondary = MaterialTheme.colorScheme.secondary
        Canvas(modifier = Modifier.matchParentSize()) {
            val topRadius = size.width * 0.85f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(primary.copy(alpha = 0.06f), Color.Transparent),
                    center = Offset(size.width * 1.02f, size.height * 0.04f),
                    radius = topRadius,
                ),
                radius = topRadius,
                center = Offset(size.width * 1.02f, size.height * 0.04f),
            )
            val midRadius = size.width * 0.7f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(secondary.copy(alpha = 0.05f), Color.Transparent),
                    center = Offset(-size.width * 0.15f, size.height * 0.5f),
                    radius = midRadius,
                ),
                radius = midRadius,
                center = Offset(-size.width * 0.15f, size.height * 0.5f),
            )
        }
        PullToRefreshBox(
            isRefreshing = pullRefreshing,
            onRefresh = {
                pullRefreshing = true
                viewModel.refresh()
            },
            modifier = Modifier.fillMaxSize(),
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                if (state.error) {
                    item {
                        KalkulasaErrorState(
                            title = context.getString(R.string.error_generic),
                            onRetry = viewModel::refresh,
                        )
                    }
                }
                item {
                    Box(modifier = Modifier.kalkulasaEnter(0)) {
                        HomeGreeting(
                            name = state.namaUsaha,
                            fallback = context.getString(R.string.home_greeting_line),
                        )
                    }
                }
                if (state.namaUsaha.isNotBlank() && needsBackup) {
                    item {
                        Box(modifier = Modifier.kalkulasaEnter(55)) {
                            BackupBanner(days = backupDays, onOpenSettings = onOpenSettings)
                        }
                    }
                }
                item {
                    KalkulasaChipRow {
                        listOf(
                            "stats" to R.string.home_widget_stats,
                            "health" to R.string.home_widget_health,
                            "trend" to R.string.home_widget_trend,
                            "best" to R.string.home_widget_best,
                            "target" to R.string.home_widget_target,
                        ).forEach { (key, labelRes) ->
                            KalkulasaFilterChip(
                                label = context.getString(labelRes),
                                selected = key in activeWidgets,
                                onClick = { viewModel.toggleWidget(key, key !in activeWidgets) },
                            )
                        }
                    }
                }
                if ("stats" in activeWidgets) {
                    item {
                        Box(modifier = Modifier.kalkulasaEnter(90)) {
                            HeroSummary(
                                omzet = state.omzetToday,
                                profit = state.netProfitToday,
                                trend = state.trend,
                            )
                        }
                    }
                    item {
                        Row(
                            modifier = Modifier.height(IntrinsicSize.Min).kalkulasaEnter(150),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            StatCard(
                                label = context.getString(R.string.transactions_today),
                                value = state.transactionCount.toString(),
                                modifier = Modifier.weight(1f).fillMaxHeight(),
                                icon = Icons.Rounded.Receipt,
                            )
                            StatCard(
                                label = context.getString(R.string.low_stock_count),
                                value = state.lowStockCount.toString(),
                                modifier = Modifier.weight(1f).fillMaxHeight(),
                                valueColor = if (state.lowStockCount > 0) Rugi else Sukses,
                                icon = Icons.Rounded.Warning,
                            )
                        }
                    }
                }
                if (!warungMode) {
                    item {
                        Box(modifier = Modifier.kalkulasaEnter(210)) {
                            QuickActions(
                                onOpenCashier = onOpenCashier,
                                onOpenStock = onOpenStock,
                                onOpenFinance = onOpenFinance,
                            )
                        }
                    }
                }
                if ("target" in activeWidgets && (state.targetHarian > 0 || state.targetBulanan > 0)) {
                    item {
                        Box(modifier = Modifier.kalkulasaEnter(240)) {
                            TargetCard(state)
                        }
                    }
                }
                if (warungMode) {
                    item {
                        Button(
                            onClick = onOpenCashier,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp),
                            shape = MaterialTheme.shapes.large,
                            contentPadding = PaddingValues(horizontal = 22.dp),
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(22.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(context.getString(R.string.home_cta_sell), style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
                if (!warungMode) {
                    if ("health" in activeWidgets) {
                        item {
                            Box(modifier = Modifier.kalkulasaEnter(270)) {
                                HealthScoreCard(health = state.health)
                            }
                        }
                    }
                    if (state.piutangOutstanding > 0) {
                        item {
                            Box(modifier = Modifier.kalkulasaEnter(300)) {
                                PiutangCard(outstanding = state.piutangOutstanding, onOpenPiutang = onOpenPiutang)
                            }
                        }
                    }
                    if ("trend" in activeWidgets) {
                        item {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.kalkulasaEnter(330),
                            ) {
                                SectionHeader(context.getString(R.string.trend_7_days))
                                KalkulasaCard {
                                    TrendChart(
                                        points = state.trend,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(190.dp)
                                            .padding(16.dp),
                                    )
                                }
                            }
                        }
                    }
                }
                if (!warungMode && "best" in activeWidgets) {
                    item { SectionHeader(context.getString(R.string.best_sellers)) }
                    if (state.bestSellers.isEmpty()) {
                        item {
                            KalkulasaEmptyState(
                                title = context.getString(R.string.home_empty),
                                body = "",
                                action = {
                                    Button(onClick = onOpenCashier) {
                                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(context.getString(R.string.home_cta_sell))
                                    }
                                },
                            )
                        }
                    } else {
                        item {
                            BestSellers(products = state.bestSellers)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeGreeting(name: String, fallback: String) {
    val context = LocalContext.current
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = greetingForTimeOfDay(context),
            style = MaterialTheme.typography.labelLarge,
            color = AmberCuanDark,
        )
        if (name.isNotBlank()) {
            Text(
                text = name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        } else {
            Text(
                text = fallback,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun BackupBanner(days: Int?, onOpenSettings: () -> Unit) {
    val context = LocalContext.current
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 8.dp, end = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(Icons.Rounded.Warning, contentDescription = null, modifier = Modifier.size(18.dp))
            Text(
                text = if (days == null) {
                    context.getString(R.string.backup_reminder_never)
                } else {
                    context.resources.getQuantityString(R.plurals.backup_reminder_days, days, days)
                },
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = onOpenSettings) {
                Text(context.getString(R.string.backup_reminder_action), style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

/**
 * Branded hero: today's revenue on the gradient surface, profit as a pill and
 * a quiet sparkline for context. Decorative layers never carry information
 * that is not also written as text.
 */
@Composable
private fun HeroSummary(omzet: Long, profit: Long, trend: List<DailyPoint>) {
    val brush = HeroBrush
    val onHero = OnHero
    val glow = HeroGlow
    val reduced = rememberReducedMotion()
    val animatedOmzet by animateFloatAsState(
        targetValue = omzet.toFloat(),
        animationSpec = if (reduced) {
            androidx.compose.animation.core.snap()
        } else {
            tween(900, easing = KalkulasaMotion.enter)
        },
        label = "heroOmzet",
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = 32.dp,
                    topEnd = 32.dp,
                    bottomEnd = 32.dp,
                    bottomStart = 20.dp,
                ),
            )
            .background(brush),
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val glowRadius = size.width * 0.75f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(glow.copy(alpha = 0.34f), Color.Transparent),
                    center = Offset(size.width * 0.92f, size.height * 0.02f),
                    radius = glowRadius,
                ),
                radius = glowRadius,
                center = Offset(size.width * 0.92f, size.height * 0.02f),
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.05f),
                radius = size.width * 0.5f,
                center = Offset(size.width * 0.02f, size.height * 1.04f),
            )
            // Concentric lumbung rings spilling from the top right corner.
            val ringCenter = Offset(size.width * 1.04f, size.height * -0.18f)
            listOf(0.52f, 0.40f, 0.28f).forEachIndexed { index, fraction ->
                drawCircle(
                    color = glow.copy(alpha = 0.38f - index * 0.09f),
                    radius = size.width * fraction,
                    center = ringCenter,
                    style = Stroke(width = 5f),
                )
            }
            drawCircle(
                color = glow.copy(alpha = 0.85f),
                radius = 6f,
                center = Offset(size.width * 0.82f, size.height * 0.30f),
            )
        }
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(glow),
                )
                Text(
                    text = stringResource(R.string.omzet_today),
                    style = MaterialTheme.typography.labelMedium,
                    color = onHero.copy(alpha = 0.85f),
                )
            }
            Text(
                text = RupiahFormatter.format(animatedOmzet.toLong()),
                style = MaterialTheme.typography.displaySmall,
                color = onHero,
                maxLines = 1,
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                KalkulasaPill(
                    text = RupiahFormatter.format(profit),
                    icon = if (profit >= 0) Icons.AutoMirrored.Rounded.TrendingUp else Icons.AutoMirrored.Rounded.TrendingDown,
                    containerColor = onHero,
                    contentColor = if (profit >= 0) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.error
                    },
                )
                Text(
                    text = stringResource(R.string.net_profit),
                    style = MaterialTheme.typography.labelSmall,
                    color = onHero.copy(alpha = 0.8f),
                    maxLines = 1,
                )
            }
            if (trend.size >= 2) {
                TrendSparkline(
                    points = trend,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .padding(top = 4.dp),
                )
            }
        }
    }
}

@Composable
private fun TrendSparkline(points: List<DailyPoint>, modifier: Modifier = Modifier) {
    if (points.size < 2) return
    val line = OnHero
    val glow = HeroGlow
    val maxValue = remember(points) { points.maxOf { maxOf(it.omzet, 1L) }.toFloat() }
    val progress = remember(points) { Animatable(0f) }
    val reduced = rememberReducedMotion()
    LaunchedEffect(points) {
        if (reduced) progress.snapTo(1f) else progress.animateTo(1f, tween(900, easing = KalkulasaMotion.enter))
    }
    Canvas(modifier = modifier) {
        val stepX = size.width / (points.size - 1)
        val linePath = Path()
        val fillPath = Path()
        var lastY = 0f
        points.forEachIndexed { index, point ->
            val x = index * stepX
            val y = size.height - (point.omzet / maxValue) * size.height * 0.88f - 2f
            if (index == 0) {
                linePath.moveTo(x, y)
                fillPath.moveTo(x, size.height)
                fillPath.lineTo(x, y)
            } else {
                val prevX = (index - 1) * stepX
                val prevY = size.height - (points[index - 1].omzet / maxValue) * size.height * 0.88f - 2f
                val midX = (prevX + x) / 2f
                linePath.cubicTo(midX, prevY, midX, y, x, y)
                fillPath.cubicTo(midX, prevY, midX, y, x, y)
            }
            lastY = y
        }
        fillPath.lineTo(size.width, size.height)
        fillPath.close()
        clipRect(right = size.width * progress.value) {
            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(glow.copy(alpha = 0.32f), Color.Transparent),
                    startY = 0f,
                    endY = size.height,
                ),
            )
            drawPath(
                path = linePath,
                color = line.copy(alpha = 0.9f),
                style = Stroke(width = 2.5f, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )
        }
        drawCircle(
            color = glow.copy(alpha = progress.value),
            radius = 4f,
            center = Offset(size.width, lastY),
        )
    }
}

@Composable
private fun QuickActions(
    onOpenCashier: () -> Unit,
    onOpenStock: () -> Unit,
    onOpenFinance: () -> Unit,
) {
    val context = LocalContext.current
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
        ),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            QuickAction(
                icon = Icons.Rounded.PointOfSale,
                label = context.getString(R.string.nav_cashier),
                onClick = onOpenCashier,
                modifier = Modifier.weight(1f),
            )
            QuickActionDivider()
            QuickAction(
                icon = Icons.Rounded.Inventory2,
                label = context.getString(R.string.nav_stock),
                onClick = onOpenStock,
                modifier = Modifier.weight(1f),
            )
            QuickActionDivider()
            QuickAction(
                icon = Icons.Rounded.AccountBalanceWallet,
                label = context.getString(R.string.nav_finance),
                onClick = onOpenFinance,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun QuickActionDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(38.dp)
            .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
    )
}

@Composable
private fun QuickAction(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(
                interactionSource = interaction,
                indication = LocalIndication.current,
                onClick = onClick,
            )
            .pressScale(interaction)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        KalkulasaIconMedallion(icon = icon, size = 44.dp, iconSize = 22.dp)
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun BestSellers(products: List<ProductSales>) {
    KalkulasaCard {
        Column(modifier = Modifier.padding(vertical = 6.dp)) {
            products.forEachIndexed { index, product ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    RankBadge(rank = index + 1)
                    Text(
                        text = product.namaProduk,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    KalkulasaPill(
                        text = "${product.qty}x",
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
                if (index != products.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(start = 58.dp, end = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )
                }
            }
        }
    }
}

@Composable
private fun RankBadge(rank: Int) {
    val first = rank == 1
    Box(
        modifier = Modifier
            .size(30.dp)
            .clip(CircleShape)
            .background(
                if (first) {
                    MaterialTheme.colorScheme.secondaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceContainerHigh
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = rank.toString(),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = if (first) {
                MaterialTheme.colorScheme.onSecondaryContainer
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
        )
    }
}

@Composable
private fun TargetProgress(progress: Float, modifier: Modifier = Modifier) {
    val animated by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(700, easing = KalkulasaMotion.standard),
        label = "targetProgress",
    )
    val brush = Brush.horizontalGradient(
        colors = listOf(MaterialTheme.colorScheme.primary, AmberCuan),
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerHighest),
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(animated)
                .clip(CircleShape)
                .background(brush),
        )
    }
}

@Composable
private fun TargetCard(state: HomeUiState) {
    val context = LocalContext.current
    val daily = if (state.targetHarian > 0) {
        (state.omzetToday.toFloat() / state.targetHarian.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    val monthly = if (state.targetBulanan > 0) {
        (state.omzetMonth.toFloat() / state.targetBulanan.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    KalkulasaCard {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                KalkulasaIconMedallion(icon = Icons.Rounded.Flag, size = 34.dp, iconSize = 18.dp)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = context.getString(R.string.target_title),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f),
                )
                KalkulasaPill(text = "${(max(daily, monthly) * 100).roundToInt()}%")
            }
            if (state.targetHarian > 0) {
                Text(
                    text = context.getString(
                        R.string.target_daily_progress,
                        RupiahFormatter.format(state.omzetToday),
                        RupiahFormatter.format(state.targetHarian),
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                TargetProgress(progress = daily)
            }
            if (state.targetBulanan > 0) {
                Text(
                    text = context.getString(
                        R.string.target_monthly_progress,
                        RupiahFormatter.format(state.omzetMonth),
                        RupiahFormatter.format(state.targetBulanan),
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                TargetProgress(progress = monthly)
            }
        }
    }
}

@Composable
private fun HealthScoreCard(health: KesehatanUsahaUseCase.Result?) {
    if (health == null) return
    val context = LocalContext.current
    var showDetails by remember { mutableStateOf(false) }
    val verdictText = when (health.verdict) {
        KesehatanUsahaUseCase.Verdict.PRIMA -> context.getString(R.string.health_verdict_prima)
        KesehatanUsahaUseCase.Verdict.SEHAT -> context.getString(R.string.health_verdict_sehat)
        KesehatanUsahaUseCase.Verdict.CUKUP -> context.getString(R.string.health_verdict_cukup)
        KesehatanUsahaUseCase.Verdict.PERLU_PERHATIAN -> context.getString(R.string.health_verdict_attention)
    }
    val scoreColor = when {
        health.score >= 70 -> Sukses
        health.score >= 40 -> AmberCuanDark
        else -> Rugi
    }
    val progress by animateFloatAsState(
        targetValue = (health.score / 100f).coerceIn(0f, 1f),
        animationSpec = tween(900, easing = KalkulasaMotion.standard),
        label = "healthScore",
    )
    KalkulasaCard(onClick = { showDetails = true }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(modifier = Modifier.size(62.dp), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size(62.dp)) {
                    val stroke = 6.dp.toPx()
                    drawCircle(
                        color = scoreColor.copy(alpha = 0.15f),
                        radius = (size.minDimension - stroke) / 2f,
                        style = Stroke(stroke),
                    )
                    drawArc(
                        color = scoreColor,
                        startAngle = -90f,
                        sweepAngle = 360f * progress,
                        useCenter = false,
                        style = Stroke(stroke, cap = StrokeCap.Round),
                        topLeft = Offset(stroke / 2f, stroke / 2f),
                        size = Size(size.width - stroke, size.height - stroke),
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        health.score.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = scoreColor,
                    )
                    Text(
                        "/100",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    context.getString(R.string.health_title),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(verdictText, style = MaterialTheme.typography.titleMedium, color = scoreColor)
                Text(
                    suggestionText(context, health.suggestions.firstOrNull()),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Icon(
                Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
    if (showDetails) {
        AlertDialog(
            onDismissRequest = { showDetails = false },
            title = { Text(context.getString(R.string.health_details)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "${context.getString(R.string.health_title)}: ${health.score}/100 ($verdictText)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    health.suggestions.forEachIndexed { index, suggestion ->
                        Text("${index + 1}. ${suggestionText(context, suggestion)}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showDetails = false }) { Text(context.getString(R.string.button_close)) }
            },
        )
    }
}

@Composable
private fun PiutangCard(outstanding: Long, onOpenPiutang: () -> Unit) {
    val context = LocalContext.current
    KalkulasaCard(onClick = onOpenPiutang) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            KalkulasaIconMedallion(
                icon = Icons.Rounded.Payments,
                size = 42.dp,
                iconSize = 21.dp,
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    context.getString(R.string.piutang_outstanding),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    RupiahFormatter.format(outstanding),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Icon(
                Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private fun greetingForTimeOfDay(context: android.content.Context): String {
    val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 4..10 -> context.getString(R.string.home_greeting_morning)
        in 11..14 -> context.getString(R.string.home_greeting_afternoon)
        in 15..18 -> context.getString(R.string.home_greeting_evening)
        else -> context.getString(R.string.home_greeting_night)
    }
}

private fun suggestionText(context: android.content.Context, suggestion: KesehatanUsahaUseCase.Suggestion?): String {
    if (suggestion == null) return context.getString(R.string.suggestion_keep)
    return context.getString(
        when (suggestion) {
            KesehatanUsahaUseCase.Suggestion.PERBAIKI_MARGIN -> R.string.suggestion_margin
            KesehatanUsahaUseCase.Suggestion.KURANGI_PENGELUARAN -> R.string.suggestion_expenses
            KesehatanUsahaUseCase.Suggestion.PUTAR_STOK -> R.string.suggestion_stock
            KesehatanUsahaUseCase.Suggestion.TAGIH_PIUTANG -> R.string.suggestion_piutang
            KesehatanUsahaUseCase.Suggestion.ISI_KAS -> R.string.suggestion_cash
            KesehatanUsahaUseCase.Suggestion.BAGUS -> R.string.suggestion_keep
        },
    )
}

@Composable
private fun TrendChart(points: List<DailyPoint>, modifier: Modifier = Modifier) {
    if (points.isEmpty()) return
    val maxValue = remember(points) { points.maxOf { maxOf(it.omzet, 1L) }.toFloat() }
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val amber = AmberCuan
    val grid = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
    val muted = MaterialTheme.colorScheme.onSurfaceVariant
    val textMeasurer = rememberTextMeasurer()
    val labelStyle = MaterialTheme.typography.labelSmall.copy(color = muted)
    // Text measurement is the expensive part of this chart; cache it per data set.
    val measuredLabels = remember(points, labelStyle, textMeasurer) {
        points.map { textMeasurer.measure(it.label, labelStyle) }
    }
    val context = LocalContext.current
    val totalOmzet = remember(points) { points.sumOf { it.omzet } }
    var selectedIndex by remember(points) { mutableStateOf<Int?>(null) }
    val effectiveIndex = selectedIndex ?: points.lastIndex
    val selected = points[effectiveIndex]
    val selectedSummary = context.getString(
        R.string.trend_selected_day,
        selected.label,
        RupiahFormatter.format(selected.omzet),
        RupiahFormatter.format(selected.laba),
    )
    val progress = remember(points) { Animatable(0f) }
    val reducedMotion = rememberReducedMotion()
    LaunchedEffect(points) {
        if (reducedMotion) {
            progress.snapTo(1f)
        } else {
            progress.animateTo(1f, tween(KalkulasaMotion.long, easing = KalkulasaMotion.enter))
        }
    }
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.padding(bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            LegendDot(color = primary, label = context.getString(R.string.revenue))
            LegendDot(color = amber, label = context.getString(R.string.net_profit))
            Spacer(modifier = Modifier.weight(1f))
            Text(
                RupiahFormatter.format(totalOmzet),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .semantics { contentDescription = selectedSummary }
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
            val plotHeight = baseline * 0.84f
            listOf(0.25f, 0.5f, 0.75f, 1f).forEach { fraction ->
                val y = baseline - plotHeight * fraction
                drawLine(color = grid, start = Offset(0f, y), end = Offset(size.width, y), strokeWidth = 1f)
            }
            val labaPath = Path()
            var lastLaba = Offset.Zero
            points.forEachIndexed { index, point ->
                val barWidth = slot * 0.56f
                val left = index * slot + (slot - barWidth) / 2
                val stagger = index * 0.06f
                val local = ((progress.value * (1f + points.size * 0.06f)) - stagger).coerceIn(0f, 1f)
                val barHeight = (point.omzet / maxValue) * plotHeight * local
                val selectedBar = index == effectiveIndex
                val topColor = if (selectedBar) secondary else primary
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(topColor, topColor.copy(alpha = 0.45f)),
                        startY = baseline - barHeight,
                        endY = baseline,
                    ),
                    topLeft = Offset(left, baseline - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(minOf(barWidth / 2f, 10f)),
                )
                val labaY = baseline - (point.laba.toFloat().coerceAtLeast(0f) / maxValue) * plotHeight * local
                val labaX = left + barWidth / 2f
                if (index == 0) {
                    labaPath.moveTo(labaX, labaY)
                } else {
                    labaPath.lineTo(labaX, labaY)
                }
                lastLaba = Offset(labaX, labaY)
                val measured = measuredLabels[index]
                drawText(
                    textMeasurer = textMeasurer,
                    text = point.label,
                    topLeft = Offset(left + (barWidth - measured.size.width) / 2, size.height - 16f),
                    style = labelStyle,
                )
            }
            clipRect(right = size.width * progress.value) {
                drawPath(
                    path = labaPath,
                    color = amber.copy(alpha = 0.9f),
                    style = Stroke(width = 2.5f, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )
            }
            drawCircle(color = amber, radius = 5f, center = lastLaba)
        }
        Text(
            selectedSummary,
            style = MaterialTheme.typography.bodySmall,
            color = muted,
            modifier = Modifier.padding(top = 6.dp),
        )
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(color))
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
