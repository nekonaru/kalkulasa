package id.kalkulasa.presentation.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.kalkulasa.R
import id.kalkulasa.presentation.categories.CategoriesScreen
import id.kalkulasa.presentation.component.KalkulasaMark
import id.kalkulasa.presentation.employee.EmployeeScreen
import id.kalkulasa.presentation.payable.PayableScreen
import id.kalkulasa.presentation.statements.StatementsScreen
import id.kalkulasa.presentation.target.TargetScreen
import id.kalkulasa.presentation.opname.StockOpnameScreen
import id.kalkulasa.presentation.activity.ActivityScreen
import id.kalkulasa.presentation.aging.AgingScreen
import id.kalkulasa.presentation.insights.InsightsScreen
import id.kalkulasa.presentation.paymenthistory.PaymentHistoryScreen
import id.kalkulasa.presentation.attendancereport.AttendanceReportScreen
import id.kalkulasa.presentation.promotion.PromotionScreen
import id.kalkulasa.presentation.financemore.FinanceMoreScreen
import id.kalkulasa.presentation.crm.CrmScreen
import id.kalkulasa.presentation.datatools.DataToolsScreen
import id.kalkulasa.presentation.kasirpro.KasirProScreen
import id.kalkulasa.presentation.gudangpro.GudangProScreen
import id.kalkulasa.presentation.keuanganpro.KeuanganProScreen
import id.kalkulasa.presentation.karyawanpro.KaryawanProScreen
import id.kalkulasa.presentation.crmpro.CrmProScreen
import id.kalkulasa.presentation.sistem.SistemScreen
import id.kalkulasa.presentation.gudanglanjutan.GudangLanjutanScreen
import id.kalkulasa.presentation.keuanganlanjutan.KeuanganLanjutanScreen
import id.kalkulasa.presentation.broadcast.BroadcastScreen
import id.kalkulasa.presentation.shiftpro.ShiftProScreen
import id.kalkulasa.presentation.keuanganakhir.KeuanganAkhirScreen
import id.kalkulasa.presentation.gudanglengkap.GudangLengkapScreen
import id.kalkulasa.presentation.multikas.MultiKasScreen
import id.kalkulasa.presentation.payrollbatch.PayrollBatchScreen
import id.kalkulasa.presentation.cashier.CashierScreen
import id.kalkulasa.presentation.customer.CustomersScreen
import id.kalkulasa.presentation.finance.FinanceScreen
import id.kalkulasa.presentation.home.HomeScreen
import id.kalkulasa.presentation.piutang.PiutangScreen
import id.kalkulasa.presentation.products.ImportProductsScreen
import id.kalkulasa.presentation.supplier.SupplierPurchasesScreen
import id.kalkulasa.presentation.supplier.SupplierScreen
import id.kalkulasa.presentation.sales.SalesHistoryScreen
import id.kalkulasa.presentation.stock.RestockScreen
import id.kalkulasa.presentation.onboarding.OnboardingScreen
import id.kalkulasa.presentation.reports.ReportsScreen
import id.kalkulasa.presentation.settings.SettingsScreen
import id.kalkulasa.presentation.stock.StockScreen
import id.kalkulasa.presentation.theme.KalkulasaMotion
import id.kalkulasa.presentation.theme.LocalDarkTheme
import id.kalkulasa.presentation.theme.rememberReducedMotion

private data class TabItem(
    val routeName: String,
    val labelRes: Int,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val select: (NavHostController) -> Unit,
)

private val tabs = listOf(
    TabItem(HomeRoute::class.qualifiedName.orEmpty(), R.string.nav_home, Icons.Rounded.Home) { nav ->
        nav.navigate(HomeRoute) {
            popUpTo<HomeRoute> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    },
    TabItem(CashierRoute::class.qualifiedName.orEmpty(), R.string.nav_cashier, Icons.Rounded.PointOfSale) { nav ->
        nav.navigate(CashierRoute) {
            popUpTo<HomeRoute> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    },
    TabItem(StockRoute::class.qualifiedName.orEmpty(), R.string.nav_stock, Icons.Rounded.Inventory2) { nav ->
        nav.navigate(StockRoute) {
            popUpTo<HomeRoute> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    },
    TabItem(FinanceRoute::class.qualifiedName.orEmpty(), R.string.nav_finance, Icons.Rounded.AccountBalanceWallet) { nav ->
        nav.navigate(FinanceRoute) {
            popUpTo<HomeRoute> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    },
    TabItem(ReportsRoute::class.qualifiedName.orEmpty(), R.string.nav_reports, Icons.Rounded.Assessment) { nav ->
        nav.navigate(ReportsRoute) {
            popUpTo<HomeRoute> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    },
)

/** Tab position for transition direction. Detail routes sit outside the tabs. */
private fun routeOrder(route: String?): Int =
    tabs.indexOfFirst { it.routeName == route }

private fun isTab(route: String?): Boolean = routeOrder(route) >= 0

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KalkulasaNavHost(needsOnboarding: Boolean, deepLink: String? = null, deepLinkTick: Int = 0) {
    val navController = rememberNavController()
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route
    val showChrome = currentRoute in tabs.map { it.routeName }
    // Medium and expanded widths get a rail on the left; compact keeps the dock.
    val useRail = LocalConfiguration.current.screenWidthDp >= 600
    val animate = !rememberReducedMotion()

    // Open the requested tab when the app is launched from a shortcut, widget
    // action or external kalkulasa:// link. Runs after unlock too, because the
    // NavHost only enters composition once the root state is Ready.
    androidx.compose.runtime.LaunchedEffect(deepLink, deepLinkTick) {
        val tab = when (deepLink) {
            "kalkulasa://cashier" -> tabs[1]
            "kalkulasa://stock" -> tabs[2]
            "kalkulasa://finance" -> tabs[3]
            "kalkulasa://reports" -> tabs[4]
            else -> null
        }
        tab?.select(navController)
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            if (showChrome) {
                KalkulasaTopBar(onSettings = { navController.navigate(SettingsRoute) })
            }
        },
        bottomBar = {
            if (showChrome && !useRail) {
                KalkulasaDock(
                    currentRoute = currentRoute,
                    onSelect = { it.select(navController) },
                )
            }
        },
    ) { padding ->
        Row(modifier = Modifier.padding(padding)) {
            if (showChrome && useRail) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.background,
                    header = {
                        KalkulasaMark(size = 38.dp, modifier = Modifier.padding(vertical = 12.dp))
                    },
                ) {
                    tabs.forEach { tab ->
                        val selected = currentRoute == tab.routeName
                        NavigationRailItem(
                            selected = selected,
                            onClick = { tab.select(navController) },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(stringResource(tab.labelRes)) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            ),
                        )
                    }
                }
            }
            NavHost(
                navController = navController,
                startDestination = if (needsOnboarding) OnboardingRoute else HomeRoute,
                modifier = Modifier.weight(1f),
                enterTransition = {
                    when {
                        !animate -> EnterTransition.None
                        isTab(initialState.destination.route) && isTab(targetState.destination.route) ->
                            fadeIn(tween(KalkulasaMotion.medium))
                        else -> fadeIn(tween(KalkulasaMotion.medium)) +
                            slideInHorizontally(
                                animationSpec = tween(KalkulasaMotion.medium, easing = KalkulasaMotion.enter),
                                initialOffsetX = { it / 8 },
                            )
                    }
                },
                exitTransition = {
                    if (!animate) {
                        ExitTransition.None
                    } else if (isTab(initialState.destination.route) && isTab(targetState.destination.route)) {
                        fadeOut(tween(KalkulasaMotion.short))
                    } else {
                        fadeOut(tween(KalkulasaMotion.short)) +
                            slideOutHorizontally(
                                animationSpec = tween(KalkulasaMotion.short, easing = KalkulasaMotion.exit),
                                targetOffsetX = { -it / 16 },
                            )
                    }
                },
                popEnterTransition = {
                    when {
                        !animate -> EnterTransition.None
                        isTab(initialState.destination.route) && isTab(targetState.destination.route) ->
                            fadeIn(tween(KalkulasaMotion.medium))
                        else -> fadeIn(tween(KalkulasaMotion.medium)) +
                            slideInHorizontally(
                                animationSpec = tween(KalkulasaMotion.medium, easing = KalkulasaMotion.enter),
                                initialOffsetX = { -it / 8 },
                            )
                    }
                },
                popExitTransition = {
                    if (!animate) {
                        ExitTransition.None
                    } else if (isTab(initialState.destination.route) && isTab(targetState.destination.route)) {
                        fadeOut(tween(KalkulasaMotion.short))
                    } else {
                        fadeOut(tween(KalkulasaMotion.short)) +
                            slideOutHorizontally(
                                animationSpec = tween(KalkulasaMotion.short, easing = KalkulasaMotion.exit),
                                targetOffsetX = { it / 8 },
                            )
                    }
                },
            ) {
                kalkulasaDestinations(navController)
            }
        }
    }
}

@Composable
private fun KalkulasaTopBar(onSettings: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        KalkulasaMark(size = 34.dp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.weight(1f))
        FilledTonalIconButton(
            onClick = onSettings,
            shape = RoundedCornerShape(14.dp),
            colors = IconButtonDefaults.filledTonalIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                contentColor = MaterialTheme.colorScheme.onSurface,
            ),
        ) {
            Icon(Icons.Rounded.Settings, contentDescription = stringResource(R.string.nav_settings))
        }
    }
}

/**
 * Floating dark bottom dock. The selected tab gets a coral capsule and a
 * spring-scaled icon; labels stay visible so every destination is readable at
 * a glance. A haptic tick confirms the switch on devices that support it.
 */
@Composable
private fun KalkulasaDock(currentRoute: String?, onSelect: (TabItem) -> Unit) {
    val haptic = LocalHapticFeedback.current
    val dark = LocalDarkTheme.current
    val dockColor = if (dark) {
        MaterialTheme.colorScheme.surfaceContainerHigh
    } else {
        MaterialTheme.colorScheme.inverseSurface
    }
    val unselectedDock = if (dark) {
        MaterialTheme.colorScheme.onSurfaceVariant
    } else {
        MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.72f)
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(34.dp),
            color = dockColor,
            border = BorderStroke(
                1.dp,
                if (dark) {
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                } else {
                    MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.14f)
                },
            ),
            shadowElevation = if (dark) 0.dp else 14.dp,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 62.dp)
                    .padding(horizontal = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                tabs.forEach { tab ->
                    val selected = currentRoute == tab.routeName
                    val container by androidx.compose.animation.animateColorAsState(
                        targetValue = if (selected) MaterialTheme.colorScheme.primary else androidx.compose.ui.graphics.Color.Transparent,
                        animationSpec = tween(KalkulasaMotion.medium, easing = KalkulasaMotion.enter),
                        label = "dockContainer",
                    )
                    val content by androidx.compose.animation.animateColorAsState(
                        targetValue = if (selected) MaterialTheme.colorScheme.onPrimary else unselectedDock,
                        animationSpec = tween(KalkulasaMotion.medium),
                        label = "dockContent",
                    )
                    val iconScale by animateFloatAsState(
                        targetValue = if (selected) 1.12f else 1f,
                        animationSpec = KalkulasaMotion.expressiveSpring,
                        label = "dockIconScale",
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(18.dp))
                            .selectable(
                                selected = selected,
                                role = androidx.compose.ui.semantics.Role.Tab,
                                onClick = {
                                    if (!selected) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onSelect(tab)
                                    }
                                },
                            )
                            .padding(vertical = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 44.dp, height = 26.dp)
                                .clip(CircleShape)
                                .background(container),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = null,
                                modifier = Modifier
                                    .size(20.dp)
                                    .graphicsLayer {
                                        scaleX = iconScale
                                        scaleY = iconScale
                                    },
                                tint = content,
                            )
                        }
                        Text(
                            text = stringResource(tab.labelRes),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            color = content,
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}


private fun NavGraphBuilder.kalkulasaDestinations(navController: NavHostController) {
            composable<OnboardingRoute> {
                OnboardingScreen(
                    onDone = {
                        navController.navigate(HomeRoute) {
                            popUpTo<OnboardingRoute> { inclusive = true }
                        }
                    },
                )
            }
            composable<HomeRoute> {
                HomeScreen(
                    onOpenCashier = { navController.navigate(CashierRoute) { popUpTo<HomeRoute> { saveState = true }; launchSingleTop = true; restoreState = true } },
                    onOpenPiutang = { navController.navigate(PiutangRoute) },
                    onOpenSettings = { navController.navigate(SettingsRoute) },
                    onOpenStock = { navController.navigate(StockRoute) { popUpTo<HomeRoute> { saveState = true }; launchSingleTop = true; restoreState = true } },
                    onOpenFinance = { navController.navigate(FinanceRoute) { popUpTo<HomeRoute> { saveState = true }; launchSingleTop = true; restoreState = true } },
                )
            }
            composable<CashierRoute> {
                CashierScreen(
                    onOpenSalesHistory = { navController.navigate(SalesHistoryRoute) },
                )
            }
            composable<StockRoute> {
                StockScreen(
                    onOpenRestock = { navController.navigate(RestockRoute) },
                    onOpenCategories = { navController.navigate(CategoriesRoute) },
                    onOpenImport = { navController.navigate(ImportProductsRoute) },
                    onOpenOpname = { navController.navigate(OpnameRoute) },
                )
            }
            composable<OpnameRoute> {
                StockOpnameScreen(onBack = { navController.popBackStack() })
            }
            composable<CategoriesRoute> {
                CategoriesScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<SalesHistoryRoute> {
                SalesHistoryScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<ImportProductsRoute> {
                ImportProductsScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<FinanceRoute> {
                FinanceScreen(
                    onOpenPiutang = { navController.navigate(PiutangRoute) },
                    onOpenCustomers = { navController.navigate(CustomersRoute) },
                    onOpenSuppliers = { navController.navigate(SuppliersRoute) },
                    onOpenEmployees = { navController.navigate(EmployeesRoute) },
                    onOpenPayable = { navController.navigate(PayableRoute) },
                    onOpenStatements = { navController.navigate(StatementsRoute) },
                    onOpenTarget = { navController.navigate(TargetRoute) },
                    onOpenActivity = { navController.navigate(ActivityRoute) },
                    onOpenAging = { navController.navigate(AgingRoute) },
                    onOpenInsights = { navController.navigate(InsightsRoute) },
                    onOpenPromotion = { navController.navigate(PromotionRoute) },
                    onOpenFinanceMore = { navController.navigate(FinanceMoreRoute) },
                    onOpenCrm = { navController.navigate(CrmRoute) },
                    onOpenDataTools = { navController.navigate(DataToolsRoute) },
                    onOpenKasirPro = { navController.navigate(KasirProRoute) },
                    onOpenGudangPro = { navController.navigate(GudangProRoute) },
                    onOpenKeuanganPro = { navController.navigate(KeuanganProRoute) },
                    onOpenKaryawanPro = { navController.navigate(KaryawanProRoute) },
                    onOpenCrmPro = { navController.navigate(CrmProRoute) },
                    onOpenSistem = { navController.navigate(SistemRoute) },
                    onOpenGudangLanjutan = { navController.navigate(GudangLanjutanRoute) },
                    onOpenKeuanganLanjutan = { navController.navigate(KeuanganLanjutanRoute) },
                    onOpenBroadcast = { navController.navigate(BroadcastRoute) },
                    onOpenShiftPro = { navController.navigate(ShiftProRoute) },
                    onOpenKeuanganAkhir = { navController.navigate(KeuanganAkhirRoute) },
                    onOpenGudangLengkap = { navController.navigate(GudangLengkapRoute) },
                    onOpenMultikas = { navController.navigate(MultiKasRoute) },
                    onOpenPayrollBatch = { navController.navigate(PayrollBatchRoute) },
                )
            }
            composable<ActivityRoute> { ActivityScreen(onBack = { navController.popBackStack() }) }
            composable<AgingRoute> { AgingScreen(onBack = { navController.popBackStack() }) }
            composable<InsightsRoute> { InsightsScreen(onBack = { navController.popBackStack() }) }
            composable<PaymentHistoryRoute> { PaymentHistoryScreen(onBack = { navController.popBackStack() }) }
            composable<AttendanceReportRoute> { AttendanceReportScreen(onBack = { navController.popBackStack() }) }
            composable<PromotionRoute> { PromotionScreen(onBack = { navController.popBackStack() }) }
            composable<FinanceMoreRoute> { FinanceMoreScreen(onBack = { navController.popBackStack() }) }
            composable<CrmRoute> { CrmScreen(onBack = { navController.popBackStack() }) }
            composable<DataToolsRoute> { DataToolsScreen(onBack = { navController.popBackStack() }) }
            composable<KasirProRoute> { KasirProScreen(onBack = { navController.popBackStack() }) }
            composable<GudangProRoute> { GudangProScreen(onBack = { navController.popBackStack() }) }
            composable<KeuanganProRoute> { KeuanganProScreen(onBack = { navController.popBackStack() }) }
            composable<KaryawanProRoute> { KaryawanProScreen(onBack = { navController.popBackStack() }) }
            composable<CrmProRoute> { CrmProScreen(onBack = { navController.popBackStack() }) }
            composable<SistemRoute> { SistemScreen(onBack = { navController.popBackStack() }) }
            composable<GudangLanjutanRoute> { GudangLanjutanScreen(onBack = { navController.popBackStack() }) }
            composable<KeuanganLanjutanRoute> { KeuanganLanjutanScreen(onBack = { navController.popBackStack() }) }
            composable<BroadcastRoute> { BroadcastScreen(onBack = { navController.popBackStack() }) }
            composable<ShiftProRoute> { ShiftProScreen(onBack = { navController.popBackStack() }) }
            composable<KeuanganAkhirRoute> { KeuanganAkhirScreen(onBack = { navController.popBackStack() }) }
            composable<GudangLengkapRoute> { GudangLengkapScreen(onBack = { navController.popBackStack() }) }
            composable<MultiKasRoute> { MultiKasScreen(onBack = { navController.popBackStack() }) }
            composable<PayrollBatchRoute> { PayrollBatchScreen(onBack = { navController.popBackStack() }) }
            composable<TargetRoute> {
                TargetScreen(onBack = { navController.popBackStack() })
            }
            composable<StatementsRoute> {
                StatementsScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<PayableRoute> {
                PayableScreen(
                    onBack = { navController.popBackStack() },
                    onOpenHistory = { navController.navigate(PaymentHistoryRoute) },
                )
            }
            composable<EmployeesRoute> {
                EmployeeScreen(
                    onBack = { navController.popBackStack() },
                    onOpenReport = { navController.navigate(AttendanceReportRoute) },
                )
            }
            composable<SuppliersRoute> {
                SupplierScreen(
                    onBack = { navController.popBackStack() },
                    onOpenSupplier = { name ->
                        val key = name.ifBlank { Routes.NO_SUPPLIER }
                        navController.navigate(SupplierDetailRoute(key))
                    },
                )
            }
            composable<SupplierDetailRoute> {
                SupplierPurchasesScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<PiutangRoute> {
                PiutangScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<CustomersRoute> {
                CustomersScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<RestockRoute> {
                RestockScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable<ReportsRoute> { ReportsScreen() }
            composable<SettingsRoute> {
                SettingsScreen(onBack = { navController.popBackStack() })
            }
}
