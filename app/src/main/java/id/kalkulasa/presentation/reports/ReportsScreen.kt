package id.kalkulasa.presentation.reports

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.kalkulasa.R
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.core.util.RupiahFormatter
import id.kalkulasa.presentation.component.KalkulasaBarsChart
import id.kalkulasa.presentation.component.KalkulasaCard
import id.kalkulasa.presentation.component.KalkulasaChipRow
import id.kalkulasa.presentation.component.KalkulasaEmptyState
import id.kalkulasa.presentation.component.KalkulasaErrorState
import id.kalkulasa.presentation.component.KalkulasaFilterChip
import id.kalkulasa.presentation.component.KalkulasaIconMedallion
import id.kalkulasa.presentation.component.KalkulasaPill
import id.kalkulasa.presentation.component.LabeledValueRow
import id.kalkulasa.presentation.component.OnLifecycleResume
import id.kalkulasa.presentation.component.SectionHeader
import id.kalkulasa.presentation.theme.Rugi
import id.kalkulasa.presentation.theme.Sukses

@Composable
fun ReportsScreen(
    viewModel: ReportsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val mostProfitable by viewModel.mostProfitable.collectAsStateWithLifecycle()
    val trend by viewModel.trend.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbar = remember { SnackbarHostState() }
    OnLifecycleResume { viewModel.load() }
    LaunchedEffect(error) {
        error?.let { snackbar.showSnackbar(it); viewModel.clearError() }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                context.getString(R.string.reports_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )

            if (state.error) {
                KalkulasaErrorState(
                    title = context.getString(R.string.error_generic),
                    onRetry = viewModel::load,
                )
            }

            KalkulasaChipRow {
                listOf(
                    ReportPeriod.TODAY to R.string.period_today,
                    ReportPeriod.DAYS_7 to R.string.period_7_days,
                    ReportPeriod.DAYS_30 to R.string.period_30_days,
                    ReportPeriod.THIS_MONTH to R.string.period_this_month,
                ).forEach { (period, label) ->
                    KalkulasaFilterChip(
                        label = context.getString(label),
                        selected = state.period == period,
                        onClick = { viewModel.selectPeriod(period) },
                    )
                }
            }

            val report = state.report
            if (!state.loading && report.jumlahTransaksi == 0 && report.omzet == 0L) {
                KalkulasaEmptyState(title = context.getString(R.string.reports_empty), body = "")
            }

            KalkulasaCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        KalkulasaIconMedallion(icon = Icons.Rounded.Assessment, size = 36.dp, iconSize = 19.dp)
                        Text(
                            context.getString(R.string.profit_loss),
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 10.dp),
                        )
                        KalkulasaPill(
                            text = String.format(java.util.Locale.getDefault(), "%.1f%%", report.marginPersen),
                            containerColor = if (report.marginPersen >= 0) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.errorContainer
                            },
                            contentColor = if (report.marginPersen >= 0) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onErrorContainer
                            },
                        )
                    }
                    Column(modifier = Modifier.padding(top = 6.dp)) {
                        Text(
                            context.getString(R.string.net_profit_full),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            RupiahFormatter.format(report.labaBersih),
                            style = MaterialTheme.typography.displaySmall,
                            color = if (report.labaBersih < 0) Rugi else Sukses,
                            maxLines = 1,
                        )
                    }
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                    )
                    LabeledValueRow(context.getString(R.string.revenue), RupiahFormatter.format(report.omzet))
                    LabeledValueRow(context.getString(R.string.cogs), "- ${RupiahFormatter.format(report.hpp)}")
                    LabeledValueRow(context.getString(R.string.gross_profit), RupiahFormatter.format(report.labaKotor))
                    LabeledValueRow(context.getString(R.string.operating_expense), "- ${RupiahFormatter.format(report.pengeluaran)}")
                    LabeledValueRow(context.getString(R.string.inventory_value), RupiahFormatter.format(report.nilaiPersediaan))
                }
            }

            if (trend.isNotEmpty()) {
                SectionHeader(context.getString(R.string.reports_trend))
                KalkulasaCard {
                    KalkulasaBarsChart(
                        points = trend.map { it.label to it.omzet },
                        contentDescription = context.getString(
                            R.string.reports_trend_content,
                            RupiahFormatter.format(report.omzet),
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(170.dp)
                            .padding(16.dp),
                    )
                }
            }

            if (mostProfitable.isNotEmpty()) {
                SectionHeader(context.getString(R.string.reports_most_profitable))
                KalkulasaCard {
                    Column(modifier = Modifier.padding(vertical = 6.dp)) {
                        mostProfitable.forEachIndexed { index, item ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.namaProduk, style = MaterialTheme.typography.bodyLarge, maxLines = 1)
                                    Text(
                                        context.getString(R.string.units_sold, DateFormatter.formatQty(item.qty)),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Text(
                                    RupiahFormatter.format(item.profit),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (item.profit >= 0) Sukses else Rugi,
                                )
                            }
                            if (index != mostProfitable.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                )
                            }
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = viewModel::exportPdf,
                    enabled = !state.exporting,
                    modifier = Modifier.weight(1f),
                ) {
                    Text(context.getString(R.string.export_pdf))
                }
                OutlinedButton(
                    onClick = viewModel::exportCsv,
                    enabled = !state.exporting,
                    modifier = Modifier.weight(1f),
                ) {
                    Text(context.getString(R.string.export_csv))
                }
            }
            OutlinedButton(
                onClick = viewModel::shareWhatsapp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(context.getString(R.string.share_whatsapp))
            }
        }
    }
}
