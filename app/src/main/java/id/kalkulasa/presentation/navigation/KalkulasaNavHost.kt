package id.kalkulasa.presentation.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Settings
import id.kalkulasa.R
import id.kalkulasa.presentation.categories.CategoriesScreen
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

/** Tab position for transition direction. Onboarding sits before every tab. */
private fun routeOrder(route: String?): Int {
    val index = tabs.indexOfFirst { it.routeName == route }
    return if (index >= 0) index else -1
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KalkulasaNavHost(needsOnboarding: Boolean, deepLink: String? = null, deepLinkTick: Int = 0) {
    val navController = rememberNavController()
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route
    val showChrome = currentRoute in tabs.map { it.routeName }
    // Medium and expanded widths get a rail on the left; compact keeps the bar.
    val useRail = LocalConfiguration.current.screenWidthDp >= 600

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
        topBar = {
            if (showChrome) {
                TopAppBar(
                    title = { Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge) },
                    actions = {
                        IconButton(onClick = { navController.navigate(SettingsRoute) }) {
                            Icon(Icons.Rounded.Settings, contentDescription = stringResource(R.string.nav_settings))
                        }
                    },
                )
            }
        },
        bottomBar = {
            if (showChrome && !useRail) {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.routeName,
                            onClick = { tab.select(navController) },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(stringResource(tab.labelRes)) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        val animate = !id.kalkulasa.presentation.theme.rememberReducedMotion()
        Row(modifier = Modifier.padding(padding)) {
            if (showChrome && useRail) {
                NavigationRail {
                    tabs.forEach { tab ->
                        NavigationRailItem(
                            selected = currentRoute == tab.routeName,
                            onClick = { tab.select(navController) },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(stringResource(tab.labelRes)) },
                        )
                    }
                }
            }
        if (needsOnboarding) {
            NavHost(
                navController = navController,
                startDestination = OnboardingRoute,
                modifier = Modifier.weight(1f),
                enterTransition = {
                val forward = routeOrder(targetState.destination.route) >= routeOrder(initialState.destination.route)
                if (!animate) EnterTransition.None else
                    fadeIn(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium)) +
                        slideInHorizontally(
                            initialOffsetX = { if (forward) it / 16 else -it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium),
                        )
            },
                exitTransition = {
                if (!animate) ExitTransition.None else
                    fadeOut(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short))
            },
                popEnterTransition = {
                val forward = routeOrder(targetState.destination.route) >= routeOrder(initialState.destination.route)
                if (!animate) EnterTransition.None else
                    fadeIn(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium)) +
                        slideInHorizontally(
                            initialOffsetX = { if (forward) it / 16 else -it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium),
                        )
            },
                popExitTransition = {
                val forward = routeOrder(targetState.destination.route) >= routeOrder(initialState.destination.route)
                if (!animate) ExitTransition.None else
                    fadeOut(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short)) +
                        slideOutHorizontally(
                            targetOffsetX = { if (forward) -it / 16 else it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short),
                        )
            },
        ) {
                kalkulasaDestinations(navController)
            }
        } else {
            NavHost(
                navController = navController,
                startDestination = HomeRoute,
                modifier = Modifier.weight(1f),
                enterTransition = {
                val forward = routeOrder(targetState.destination.route) >= routeOrder(initialState.destination.route)
                if (!animate) EnterTransition.None else
                    fadeIn(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium)) +
                        slideInHorizontally(
                            initialOffsetX = { if (forward) it / 16 else -it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium),
                        )
            },
                exitTransition = {
                if (!animate) ExitTransition.None else
                    fadeOut(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short))
            },
                popEnterTransition = {
                val forward = routeOrder(targetState.destination.route) >= routeOrder(initialState.destination.route)
                if (!animate) EnterTransition.None else
                    fadeIn(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium)) +
                        slideInHorizontally(
                            initialOffsetX = { if (forward) it / 16 else -it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium),
                        )
            },
                popExitTransition = {
                val forward = routeOrder(targetState.destination.route) >= routeOrder(initialState.destination.route)
                if (!animate) ExitTransition.None else
                    fadeOut(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short)) +
                        slideOutHorizontally(
                            targetOffsetX = { if (forward) -it / 16 else it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short),
                        )
            },
        ) {
                kalkulasaDestinations(navController)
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
            }}
