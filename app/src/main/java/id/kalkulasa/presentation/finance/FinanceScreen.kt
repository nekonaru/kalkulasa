@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.foundation.ExperimentalFoundationApi::class,
)
package id.kalkulasa.presentation.finance

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.HourglassEmpty
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.material.icons.rounded.Savings
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Sell
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material.icons.rounded.Warehouse
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.kalkulasa.R
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.core.util.RupiahFormatter
import id.kalkulasa.domain.model.CapitalEntryType
import id.kalkulasa.domain.model.Category
import id.kalkulasa.presentation.component.AmountField
import id.kalkulasa.presentation.component.KalkulasaCard
import id.kalkulasa.presentation.component.KalkulasaIconMedallion
import id.kalkulasa.presentation.component.KalkulasaPill
import id.kalkulasa.presentation.component.SearchField
import id.kalkulasa.presentation.component.KalkulasaEmptyState
import id.kalkulasa.presentation.component.OnLifecycleResume
import id.kalkulasa.presentation.component.SectionHeader
import id.kalkulasa.presentation.theme.HeroBrush
import id.kalkulasa.presentation.theme.OnHero
import id.kalkulasa.presentation.theme.Rugi
import id.kalkulasa.presentation.theme.Sukses
import kotlinx.coroutines.flow.collectLatest

@Composable
fun FinanceScreen(
    onOpenPiutang: () -> Unit,
    onOpenCustomers: () -> Unit,
    onOpenSuppliers: () -> Unit,
    onOpenEmployees: () -> Unit,
    onOpenPayable: () -> Unit,
    onOpenStatements: () -> Unit,
    onOpenTarget: () -> Unit,
    onOpenActivity: () -> Unit,
    onOpenAging: () -> Unit,
    onOpenInsights: () -> Unit,
    onOpenPromotion: () -> Unit,
    onOpenFinanceMore: () -> Unit,
    onOpenCrm: () -> Unit,
    onOpenDataTools: () -> Unit,
    onOpenKasirPro: () -> Unit,
    onOpenGudangPro: () -> Unit,
    onOpenKeuanganPro: () -> Unit,
    onOpenKaryawanPro: () -> Unit,
    onOpenCrmPro: () -> Unit,
    onOpenSistem: () -> Unit,
    onOpenGudangLanjutan: () -> Unit,
    onOpenKeuanganLanjutan: () -> Unit,
    onOpenBroadcast: () -> Unit,
    onOpenShiftPro: () -> Unit,
    onOpenKeuanganAkhir: () -> Unit,
    onOpenGudangLengkap: () -> Unit,
    onOpenMultikas: () -> Unit,
    onOpenPayrollBatch: () -> Unit,
    viewModel: FinanceViewModel = hiltViewModel(),
) {
    val balance by viewModel.cashBalance.collectAsStateWithLifecycle()
    val piutangOutstanding by viewModel.piutangOutstanding.collectAsStateWithLifecycle()
    val payableOutstanding by viewModel.payableOutstanding.collectAsStateWithLifecycle()
    val items by viewModel.items.collectAsStateWithLifecycle()
    val categories by viewModel.expenseCategories.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbar = remember { SnackbarHostState() }

    var sheet by remember { mutableStateOf<SheetMode?>(null) }
    var menuQuery by remember { mutableStateOf("") }

    OnLifecycleResume { viewModel.refreshBalance() }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is FinanceEvent.Message -> snackbar.showSnackbar(
                    if (event.text == "SAVED") context.getString(R.string.saved_generic) else event.text,
                )
            }
        }
    }

    val menuEntries = listOf(
        FinanceMenuEntry(R.string.piutang_open, Icons.Rounded.Payments, onOpenPiutang, R.string.finance_group_operasional),
        FinanceMenuEntry(R.string.customers_title, Icons.Rounded.Person, onOpenCustomers, R.string.finance_group_partners),
        FinanceMenuEntry(R.string.suppliers_entry, Icons.Rounded.LocalShipping, onOpenSuppliers, R.string.finance_group_partners),
        FinanceMenuEntry(R.string.employees_title, Icons.Rounded.Badge, onOpenEmployees, R.string.finance_group_people),
        FinanceMenuEntry(R.string.payable_open, Icons.Rounded.AccountBalanceWallet, onOpenPayable, R.string.finance_group_operasional),
        FinanceMenuEntry(R.string.statements_open, Icons.Rounded.Description, onOpenStatements, R.string.finance_group_operasional),
        FinanceMenuEntry(R.string.target_title, Icons.Rounded.Flag, onOpenTarget, R.string.finance_group_operasional),
        FinanceMenuEntry(R.string.insights_open, Icons.Rounded.Insights, onOpenInsights, R.string.finance_group_operasional),
        FinanceMenuEntry(R.string.activity_open, Icons.Rounded.Timeline, onOpenActivity, R.string.finance_group_operasional),
        FinanceMenuEntry(R.string.aging_open, Icons.Rounded.HourglassEmpty, onOpenAging, R.string.finance_group_operasional),
        FinanceMenuEntry(R.string.promotion_open, Icons.Rounded.Sell, onOpenPromotion, R.string.finance_group_partners),
        FinanceMenuEntry(R.string.finance_more_open, Icons.Rounded.MoreHoriz, onOpenFinanceMore, R.string.finance_group_more),
        FinanceMenuEntry(R.string.crm_open, Icons.Rounded.ChatBubble, onOpenCrm, R.string.finance_group_partners),
        FinanceMenuEntry(R.string.data_tools_open, Icons.Rounded.Build, onOpenDataTools, R.string.finance_group_more),
        FinanceMenuEntry(R.string.kasir_pro_open, Icons.Rounded.PointOfSale, onOpenKasirPro, R.string.finance_group_more),
        FinanceMenuEntry(R.string.gudang_pro_open, Icons.Rounded.Inventory2, onOpenGudangPro, R.string.finance_group_more),
        FinanceMenuEntry(R.string.keuangan_pro_open, Icons.Rounded.AccountBalance, onOpenKeuanganPro, R.string.finance_group_more),
        FinanceMenuEntry(R.string.karyawan_pro_open, Icons.Rounded.Badge, onOpenKaryawanPro, R.string.finance_group_people),
        FinanceMenuEntry(R.string.crm_pro_open, Icons.Rounded.ChatBubble, onOpenCrmPro, R.string.finance_group_partners),
        FinanceMenuEntry(R.string.sistem_open, Icons.Rounded.Settings, onOpenSistem, R.string.finance_group_more),
        FinanceMenuEntry(R.string.gudang_lanjutan_open, Icons.Rounded.Warehouse, onOpenGudangLanjutan, R.string.finance_group_more),
        FinanceMenuEntry(R.string.keuangan_lanjutan_open, Icons.Rounded.AccountBalance, onOpenKeuanganLanjutan, R.string.finance_group_more),
        FinanceMenuEntry(R.string.broadcast_open, Icons.Rounded.Campaign, onOpenBroadcast, R.string.finance_group_partners),
        FinanceMenuEntry(R.string.shift_pro_open, Icons.Rounded.Schedule, onOpenShiftPro, R.string.finance_group_people),
        FinanceMenuEntry(R.string.keuangan_akhir_open, Icons.Rounded.Archive, onOpenKeuanganAkhir, R.string.finance_group_more),
        FinanceMenuEntry(R.string.gudang_lengkap_open, Icons.Rounded.Inventory2, onOpenGudangLengkap, R.string.finance_group_more),
        FinanceMenuEntry(R.string.multikas_open, Icons.Rounded.Savings, onOpenMultikas, R.string.finance_group_more),
        FinanceMenuEntry(R.string.payroll_batch_open, Icons.Rounded.Groups, onOpenPayrollBatch, R.string.finance_group_people),
    )

    val gridState = rememberLazyGridState()
    val fabExpanded by remember {
        derivedStateOf { gridState.firstVisibleItemIndex == 0 && gridState.firstVisibleItemScrollOffset < 24 }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { sheet = SheetMode.EXPENSE },
                expanded = fabExpanded,
                icon = { Icon(Icons.Rounded.Payments, contentDescription = null) },
                text = { Text(context.getString(R.string.add_expense)) },
            )
        },
    ) { padding ->
        LazyVerticalGrid(
            state = gridState,
            // Two columns on phones, more on tablets, so tiles keep a sane width.
            columns = GridCells.Adaptive(minSize = 160.dp),
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                // Balance hero: cash on the gradient surface, open receivables
                // and payables as quiet chips, capital actions below.
                val heroGlow = id.kalkulasa.presentation.theme.AmberCuan
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(HeroBrush),
                ) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val glowRadius = size.width * 0.75f
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    heroGlow.copy(alpha = 0.34f),
                                    Color.Transparent,
                                ),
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
                    }
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            context.getString(R.string.cash_balance),
                            style = MaterialTheme.typography.labelMedium,
                            color = OnHero.copy(alpha = 0.82f),
                        )
                        Text(
                            RupiahFormatter.format(balance),
                            style = MaterialTheme.typography.headlineLarge,
                            color = OnHero,
                            maxLines = 1,
                        )
                        if (piutangOutstanding > 0L || payableOutstanding > 0L) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (piutangOutstanding > 0L) {
                                    HeroChip(
                                        label = context.getString(R.string.piutang_open),
                                        amount = RupiahFormatter.format(piutangOutstanding),
                                    )
                                }
                                if (payableOutstanding > 0L) {
                                    HeroChip(
                                        label = context.getString(R.string.payable_open),
                                        amount = RupiahFormatter.format(payableOutstanding),
                                    )
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            TextButton(
                                onClick = { sheet = SheetMode.CAPITAL },
                                colors = ButtonDefaults.textButtonColors(contentColor = OnHero),
                            ) { Text(context.getString(R.string.add_capital)) }
                            TextButton(
                                onClick = { sheet = SheetMode.PRIVATE_DRAW },
                                colors = ButtonDefaults.textButtonColors(contentColor = OnHero),
                            ) { Text(context.getString(R.string.add_private_draw)) }
                        }
                    }
                }
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                SectionHeader(title = context.getString(R.string.finance_menu))
            }
            item(span = { GridItemSpan(maxLineSpan) }) {
                SearchField(
                    value = menuQuery,
                    onValueChange = { menuQuery = it },
                    placeholder = context.getString(R.string.finance_menu_search_hint),
                    onClear = { menuQuery = "" },
                )
            }
            listOf(
                R.string.finance_group_operasional,
                R.string.finance_group_people,
                R.string.finance_group_partners,
                R.string.finance_group_more,
            ).forEach { groupRes ->
                val groupEntries = menuEntries.filter { entry ->
                    entry.groupRes == groupRes &&
                        (menuQuery.isBlank() ||
                            context.getString(entry.labelRes).contains(menuQuery, ignoreCase = true))
                }
                if (groupEntries.isNotEmpty()) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        SectionHeader(title = context.getString(groupRes))
                    }
                    gridItems(
                        groupEntries,
                        key = { it.labelRes },
                    ) { entry ->
                        val badge = when (entry.labelRes) {
                            R.string.piutang_open -> piutangOutstanding.takeIf { it > 0L }
                            R.string.payable_open -> payableOutstanding.takeIf { it > 0L }
                            else -> null
                        }?.let { RupiahFormatter.format(it) }
                        FinanceMenuTile(entry, badge)
                    }
                }
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                SectionHeader(title = context.getString(R.string.finance_history))
            }
            if (items.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    KalkulasaEmptyState(
                        title = context.getString(R.string.finance_empty),
                        body = "",
                    )
                }
            } else {
                gridItems(
                    items = items,
                    span = { GridItemSpan(maxLineSpan) },
                    key = { when (it) { is FinanceItem.Capital -> "c-${it.entry.id}"; is FinanceItem.ExpenseItem -> "e-${it.expense.id}"; is FinanceItem.Purchase -> "p-${it.purchase.id}" } },
                ) { item ->
                    androidx.compose.foundation.layout.Box(modifier = Modifier.animateItem()) {
                        FinanceRow(item)
                    }
                }
            }
        }
    }

    when (sheet) {
        SheetMode.CAPITAL -> AmountSheet(
            title = context.getString(R.string.add_capital),
            showCategory = false,
            categories = categories,
            onDismiss = { sheet = null },
            onSave = { nominal, catatan, category ->
                viewModel.addCapital(nominal, catatan, CapitalEntryType.TAMBAH_MODAL)
                sheet = null
            },
        )
        SheetMode.PRIVATE_DRAW -> AmountSheet(
            title = context.getString(R.string.add_private_draw),
            showCategory = false,
            categories = categories,
            onDismiss = { sheet = null },
            onSave = { nominal, catatan, category ->
                viewModel.addCapital(nominal, catatan, CapitalEntryType.PRIVE)
                sheet = null
            },
        )
        SheetMode.EXPENSE -> AmountSheet(
            title = context.getString(R.string.add_expense),
            showCategory = true,
            categories = categories,
            onDismiss = { sheet = null },
            onSave = { nominal, catatan, category ->
                viewModel.addExpense(category?.id, category?.nama ?: context.getString(R.string.expense_lainnya), nominal, catatan)
                sheet = null
            },
        )
        null -> Unit
    }
}

private enum class SheetMode { CAPITAL, PRIVATE_DRAW, EXPENSE }

private data class FinanceMenuEntry(
    val labelRes: Int,
    val icon: ImageVector,
    val onClick: () -> Unit,
    val groupRes: Int,
)

@Composable
private fun HeroChip(label: String, amount: String) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(OnHero.copy(alpha = 0.12f))
            .padding(horizontal = 10.dp, vertical = 6.dp),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = OnHero.copy(alpha = 0.78f),
            maxLines = 1,
        )
        Text(
            amount,
            style = MaterialTheme.typography.labelLarge,
            color = OnHero,
            maxLines = 1,
        )
    }
}

@Composable
private fun FinanceMenuTile(entry: FinanceMenuEntry, badge: String? = null) {
    KalkulasaCard(
        onClick = entry.onClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                KalkulasaIconMedallion(icon = entry.icon, size = 38.dp, iconSize = 20.dp)
                badge?.let {
                    KalkulasaPill(
                        text = it,
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
            }
            Text(
                stringResource(entry.labelRes),
                style = MaterialTheme.typography.titleSmall,
                maxLines = 2,
                minLines = 2,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun FinanceRow(item: FinanceItem) {
    val context = LocalContext.current
    val (label, signedNominal, isIncome) = when (item) {
        is FinanceItem.Capital -> {
            val entry = item.entry
            when (entry.tipe) {
                CapitalEntryType.MODAL_AWAL -> Triple(context.getString(R.string.entry_capital_initial), entry.nominal, true)
                CapitalEntryType.TAMBAH_MODAL -> Triple(context.getString(R.string.entry_capital_add), entry.nominal, true)
                CapitalEntryType.PRIVE -> Triple(context.getString(R.string.entry_private_draw), entry.nominal, false)
                else -> Triple(entry.tipe, entry.nominal, true)
            }
        }
        is FinanceItem.ExpenseItem -> Triple(
            "${context.getString(R.string.entry_expense)}: ${item.expense.kategoriNama}",
            item.expense.nominal,
            false,
        )
        is FinanceItem.Purchase -> {
            val pemasok = item.purchase.pemasok?.takeIf { it.isNotBlank() }
                ?: context.getString(R.string.supplier_unknown)
            Triple("${context.getString(R.string.entry_purchase)}: $pemasok", item.purchase.total, false)
        }
    }
    val tone = if (isIncome) Sukses else Rugi
    KalkulasaCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            KalkulasaIconMedallion(
                icon = if (isIncome) Icons.Rounded.ArrowUpward else Icons.Rounded.ArrowDownward,
                size = 40.dp,
                iconSize = 20.dp,
                containerColor = tone.copy(alpha = 0.14f),
                contentColor = tone,
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(label, style = MaterialTheme.typography.bodyLarge, maxLines = 2)
                Text(
                    DateFormatter.formatDateTime(item.waktu) + (when (item) {
                        is FinanceItem.Capital -> item.entry.catatan
                        is FinanceItem.ExpenseItem -> item.expense.catatan
                        is FinanceItem.Purchase -> item.purchase.catatan
                    }?.let { " · $it" } ?: ""),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                (if (isIncome) "+" else "-") + RupiahFormatter.format(signedNominal),
                style = MaterialTheme.typography.titleSmall,
                color = tone,
            )
        }
    }
}

@Composable
private fun AmountSheet(
    title: String,
    showCategory: Boolean,
    categories: List<Category>,
    onDismiss: () -> Unit,
    onSave: (nominal: String, catatan: String, category: Category?) -> Unit,
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var nominal by remember { mutableStateOf("") }
    var catatan by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var categoryExpanded by remember { mutableStateOf(false) }

    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
            if (showCategory) {
                ExposedDropdownMenuBox(expanded = categoryExpanded, onExpandedChange = { categoryExpanded = !categoryExpanded }) {
                    OutlinedTextField(
                        value = selectedCategory?.nama ?: context.getString(R.string.expense_lainnya),
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(context.getString(R.string.expense_category)) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                    )
                    DropdownMenu(expanded = categoryExpanded, onDismissRequest = { categoryExpanded = false }) {
                        categories.forEach { category ->
                            DropdownMenuItem(text = { Text(category.nama) }, onClick = { selectedCategory = category; categoryExpanded = false })
                        }
                    }
                }
            }
            AmountField(
                value = nominal,
                onValueChange = { nominal = it },
                label = context.getString(R.string.amount),
            )
            OutlinedTextField(
                value = catatan,
                onValueChange = { catatan = it },
                label = { Text(context.getString(R.string.note)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                onClick = { onSave(nominal, catatan, selectedCategory) },
                enabled = nominal.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(52.dp),
            ) { Text(context.getString(R.string.button_save)) }
        }
    }
}
