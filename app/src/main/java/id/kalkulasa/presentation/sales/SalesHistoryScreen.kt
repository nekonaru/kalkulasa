package id.kalkulasa.presentation.sales

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import id.kalkulasa.R
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.core.util.RupiahFormatter
import id.kalkulasa.domain.model.PaymentMethod
import id.kalkulasa.domain.model.Sale
import id.kalkulasa.domain.model.SaleStatus
import id.kalkulasa.presentation.component.KalkulasaChipRow
import id.kalkulasa.presentation.component.KalkulasaEmptyState
import id.kalkulasa.presentation.component.KalkulasaErrorState
import id.kalkulasa.presentation.component.KalkulasaFilterChip
import id.kalkulasa.presentation.component.KalkulasaLoadingState
import id.kalkulasa.presentation.component.KalkulasaSkeletonList
import id.kalkulasa.presentation.component.SearchField
import id.kalkulasa.presentation.component.OnLifecycleResume
import kotlinx.coroutines.flow.collectLatest
import id.kalkulasa.presentation.component.KalkulasaBackButton

@OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.foundation.ExperimentalFoundationApi::class,
)
@Composable
fun SalesHistoryScreen(
    onBack: () -> Unit,
    viewModel: SalesHistoryViewModel = hiltViewModel(),
) {
    val selectedPeriod by viewModel.period.collectAsStateWithLifecycle()
    val search by viewModel.search.collectAsStateWithLifecycle()
    val totalRevenue by viewModel.totalRevenue.collectAsStateWithLifecycle()
    val salesPaging = viewModel.sales.collectAsLazyPagingItems()
    val context = LocalContext.current
    val snackbar = remember { SnackbarHostState() }
    var saleToCancel by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState()
    OnLifecycleResume { viewModel.load() }

    // A new period starts at the top; a resume refresh keeps the scroll spot.
    LaunchedEffect(selectedPeriod) {
        listState.scrollToItem(0)
    }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is SalesHistoryEvent.Message -> snackbar.showSnackbar(
                    when (event.text) {
                        "SALE_CANCELLED" -> context.getString(R.string.sale_cancelled)
                        else -> context.getString(R.string.error_generic)
                    },
                )
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        topBar = {
            TopAppBar(
                title = { Text(context.getString(R.string.sales_history_title)) },
                navigationIcon = {
                    KalkulasaBackButton(onBack)
                },
            )
        },
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            KalkulasaChipRow {
                listOf(
                    SalesPeriod.DAYS_7 to R.string.sales_history_period_7,
                    SalesPeriod.DAYS_30 to R.string.sales_history_period_30,
                    SalesPeriod.DAYS_90 to R.string.sales_history_period_90,
                ).forEach { (periodOption, label) ->
                    KalkulasaFilterChip(
                        label = context.getString(label),
                        selected = selectedPeriod == periodOption,
                        onClick = { viewModel.selectPeriod(periodOption) },
                    )
                }
            }
            SearchField(
                value = search,
                onValueChange = viewModel::onSearchChange,
                placeholder = context.getString(R.string.sales_history_search_hint),
            )
            if (search.isBlank()) {
                Text(
                    "${context.getString(R.string.revenue)} ${RupiahFormatter.format(totalRevenue)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            when (val refresh = salesPaging.loadState.refresh) {
                is LoadState.Loading -> {
                    KalkulasaSkeletonList(modifier = Modifier.fillMaxSize())
                }
                is LoadState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        KalkulasaErrorState(
                            title = context.getString(R.string.error_generic),
                            onRetry = { salesPaging.retry() },
                            modifier = Modifier.padding(16.dp),
                        )
                    }
                }
                is LoadState.NotLoading -> {
                    if (salesPaging.itemCount == 0) {
                        KalkulasaEmptyState(title = context.getString(R.string.sales_history_empty), body = "")
                    } else {
                        LazyColumn(
                            state = listState,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            // Paging Compose 3.3 exposes items by index; peek()
                            // gives a stable key without triggering extra loads.
                            items(
                                count = salesPaging.itemCount,
                                key = { index -> salesPaging.peek(index)?.id ?: "page-$index" },
                                contentType = { "sale" },
                            ) { index ->
                                salesPaging[index]?.let { sale ->
                                    Box(modifier = Modifier.animateItem()) {
                                        SaleRow(
                                            sale = sale,
                                            onShare = { viewModel.shareReceipt(sale) },
                                            onCancel = { saleToCancel = sale.id },
                                        )
                                    }
                                }
                            }
                            val append = salesPaging.loadState.append
                            if (append is LoadState.Loading) {
                                item {
                                    KalkulasaLoadingState()
                                }
                            } else if (append is LoadState.Error) {
                                item {
                                    TextButton(
                                        onClick = { salesPaging.retry() },
                                        modifier = Modifier.fillMaxWidth(),
                                    ) {
                                        Text(context.getString(R.string.button_retry))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    saleToCancel?.let { saleId ->
        AlertDialog(
            onDismissRequest = { saleToCancel = null },
            title = { Text(context.getString(R.string.cancel_sale)) },
            text = { Text(context.getString(R.string.cancel_sale_confirm)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.cancelSale(saleId)
                    saleToCancel = null
                }) { Text(context.getString(R.string.button_confirm)) }
            },
            dismissButton = {
                TextButton(onClick = { saleToCancel = null }) { Text(context.getString(R.string.button_cancel)) }
            },
        )
    }
}

@Composable
private fun SaleRow(
    sale: Sale,
    onShare: () -> Unit,
    onCancel: () -> Unit,
) {
    val context = LocalContext.current
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(RupiahFormatter.format(sale.total), style = MaterialTheme.typography.titleMedium)
                Text(
                    DateFormatter.formatDateTime(sale.waktu) +
                        (if (sale.metodeBayar == PaymentMethod.HUTANG) " · ${context.getString(R.string.payment_hutang)}" else "") +
                        if (sale.status == SaleStatus.BATAL) " · ${context.getString(R.string.status_cancelled)}" else "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (sale.status == SaleStatus.BATAL) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Row {
                IconButton(onClick = onShare) {
                    Icon(Icons.Rounded.Share, contentDescription = context.getString(R.string.share_receipt))
                }
                TextButton(onClick = onCancel, enabled = sale.status != SaleStatus.BATAL) {
                    Text(context.getString(R.string.cancel_sale))
                }
            }
        }
    }
}
