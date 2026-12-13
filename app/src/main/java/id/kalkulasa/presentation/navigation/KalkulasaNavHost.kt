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
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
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

private data class TabItem(val route: String, val labelRes: Int, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private val tabs = listOf(
    TabItem(Routes.HOME, R.string.nav_home, Icons.Rounded.Home),
    TabItem(Routes.CASHIER, R.string.nav_cashier, Icons.Rounded.PointOfSale),
    TabItem(Routes.STOCK, R.string.nav_stock, Icons.Rounded.Inventory2),
    TabItem(Routes.FINANCE, R.string.nav_finance, Icons.Rounded.AccountBalanceWallet),
    TabItem(Routes.REPORTS, R.string.nav_reports, Icons.Rounded.Assessment),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KalkulasaNavHost(startDestination: String, deepLink: String? = null) {
    val navController = rememberNavController()
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route
    val showChrome = currentRoute in tabs.map { it.route }
    // Medium and expanded widths get a rail on the left; compact keeps the bar.
    val useRail = LocalConfiguration.current.screenWidthDp >= 600

    fun selectTab(route: String) {
        navController.navigate(route) {
            popUpTo(Routes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    // Open the requested tab when the app is launched from a shortcut, widget
    // action or external kalkulasa:// link. Runs after unlock too, because the
    // NavHost only enters composition once the root state is Ready.
    androidx.compose.runtime.LaunchedEffect(deepLink) {
        val route = when (deepLink) {
            "kalkulasa://cashier" -> Routes.CASHIER
            "kalkulasa://stock" -> Routes.STOCK
            "kalkulasa://reports" -> Routes.REPORTS
            else -> null
        }
        if (route != null) {
            navController.navigate(route) { launchSingleTop = true }
        }
    }

    Scaffold(
        topBar = {
            if (showChrome) {
                TopAppBar(
                    title = { Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge) },
                    actions = {
                        IconButton(onClick = { navController.navigate(Routes.SETTINGS) }) {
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
                            selected = currentRoute == tab.route,
                            onClick = { selectTab(tab.route) },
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
                            selected = currentRoute == tab.route,
                            onClick = { selectTab(tab.route) },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(stringResource(tab.labelRes)) },
                        )
                    }
                }
            }
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.weight(1f),
            enterTransition = {
                if (!animate) EnterTransition.None else
                    fadeIn(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium)) +
                        slideInHorizontally(
                            initialOffsetX = { it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium),
                        )
            },
            exitTransition = {
                if (!animate) ExitTransition.None else
                    fadeOut(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short))
            },
            popEnterTransition = {
                if (!animate) EnterTransition.None else
                    fadeIn(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.medium))
            },
            popExitTransition = {
                if (!animate) ExitTransition.None else
                    fadeOut(tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short)) +
                        slideOutHorizontally(
                            targetOffsetX = { it / 16 },
                            animationSpec = tween(id.kalkulasa.presentation.theme.KalkulasaMotion.short),
                        )
            },
        ) {
            composable(Routes.ONBOARDING) {
                OnboardingScreen(
                    onDone = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.ONBOARDING) { inclusive = true }
                        }
                    },
                )
            }
            composable(Routes.HOME) {
                HomeScreen(
                    onOpenCashier = { navController.navigateSingleTopTo(Routes.CASHIER) },
                    onOpenPiutang = { navController.navigate(Routes.PIUTANG) },
                    onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                )
            }
            composable(Routes.CASHIER) {
                CashierScreen(
                    onOpenSalesHistory = { navController.navigate(Routes.SALES_HISTORY) },
                )
            }
            composable(Routes.STOCK) {
                StockScreen(
                    onOpenRestock = { navController.navigate(Routes.RESTOCK) },
                    onOpenCategories = { navController.navigate(Routes.CATEGORIES) },
                    onOpenImport = { navController.navigate(Routes.IMPORT_PRODUCTS) },
                    onOpenOpname = { navController.navigate(Routes.OPNAME) },
                )
            }
            composable(Routes.OPNAME) {
                StockOpnameScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.CATEGORIES) {
                CategoriesScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.SALES_HISTORY) {
                SalesHistoryScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.IMPORT_PRODUCTS) {
                ImportProductsScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.FINANCE) {
                FinanceScreen(
                    onOpenPiutang = { navController.navigate(Routes.PIUTANG) },
                    onOpenCustomers = { navController.navigate(Routes.CUSTOMERS) },
                    onOpenSuppliers = { navController.navigate(Routes.SUPPLIERS) },
                    onOpenEmployees = { navController.navigate(Routes.EMPLOYEES) },
                    onOpenPayable = { navController.navigate(Routes.PAYABLE) },
                    onOpenStatements = { navController.navigate(Routes.STATEMENTS) },
                    onOpenTarget = { navController.navigate(Routes.TARGET) },
                    onOpenActivity = { navController.navigate(Routes.ACTIVITY) },
                    onOpenAging = { navController.navigate(Routes.AGING) },
                    onOpenInsights = { navController.navigate(Routes.INSIGHTS) },
                    onOpenPromotion = { navController.navigate(Routes.PROMOTION) },
                    onOpenFinanceMore = { navController.navigate(Routes.FINANCE_MORE) },
                    onOpenCrm = { navController.navigate(Routes.CRM) },
                    onOpenDataTools = { navController.navigate(Routes.DATA_TOOLS) },
                    onOpenKasirPro = { navController.navigate(Routes.KASIR_PRO) },
                    onOpenGudangPro = { navController.navigate(Routes.GUDANG_PRO) },
                    onOpenKeuanganPro = { navController.navigate(Routes.KEUANGAN_PRO) },
                    onOpenKaryawanPro = { navController.navigate(Routes.KARYAWAN_PRO) },
                    onOpenCrmPro = { navController.navigate(Routes.CRM_PRO) },
                    onOpenSistem = { navController.navigate(Routes.SISTEM) },
                    onOpenGudangLanjutan = { navController.navigate(Routes.GUDANG_LANJUTAN) },
                    onOpenKeuanganLanjutan = { navController.navigate(Routes.KEUANGAN_LANJUTAN) },
                    onOpenBroadcast = { navController.navigate(Routes.BROADCAST) },
                    onOpenShiftPro = { navController.navigate(Routes.SHIFT_PRO) },
                    onOpenKeuanganAkhir = { navController.navigate(Routes.KEUANGAN_AKHIR) },
                    onOpenGudangLengkap = { navController.navigate(Routes.GUDANG_LENGKAP) },
                    onOpenMultikas = { navController.navigate(Routes.MULTIKAS) },
                    onOpenPayrollBatch = { navController.navigate(Routes.PAYROLL_BATCH) },
                )
            }
            composable(Routes.ACTIVITY) { ActivityScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.AGING) { AgingScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.INSIGHTS) { InsightsScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.PAYMENT_HISTORY) { PaymentHistoryScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.ATTENDANCE_REPORT) { AttendanceReportScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.PROMOTION) { PromotionScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.FINANCE_MORE) { FinanceMoreScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.CRM) { CrmScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.DATA_TOOLS) { DataToolsScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.KASIR_PRO) { KasirProScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.GUDANG_PRO) { GudangProScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.KEUANGAN_PRO) { KeuanganProScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.KARYAWAN_PRO) { KaryawanProScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.CRM_PRO) { CrmProScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.SISTEM) { SistemScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.GUDANG_LANJUTAN) { GudangLanjutanScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.KEUANGAN_LANJUTAN) { KeuanganLanjutanScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.BROADCAST) { BroadcastScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.SHIFT_PRO) { ShiftProScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.KEUANGAN_AKHIR) { KeuanganAkhirScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.GUDANG_LENGKAP) { GudangLengkapScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.MULTIKAS) { MultiKasScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.PAYROLL_BATCH) { PayrollBatchScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.TARGET) {
                TargetScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.STATEMENTS) {
                StatementsScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.PAYABLE) {
                PayableScreen(
                    onBack = { navController.popBackStack() },
                    onOpenHistory = { navController.navigate(Routes.PAYMENT_HISTORY) },
                )
            }
            composable(Routes.EMPLOYEES) {
                EmployeeScreen(
                    onBack = { navController.popBackStack() },
                    onOpenReport = { navController.navigate(Routes.ATTENDANCE_REPORT) },
                )
            }
            composable(Routes.SUPPLIERS) {
                SupplierScreen(
                    onBack = { navController.popBackStack() },
                    onOpenSupplier = { name ->
                        val key = name.ifBlank { Routes.NO_SUPPLIER }
                        navController.navigate("${Routes.SUPPLIER_DETAIL}/${android.net.Uri.encode(key)}")
                    },
                )
            }
            composable(
                route = "${Routes.SUPPLIER_DETAIL}/{supplier}",
                arguments = listOf(
                    navArgument("supplier") {
                        type = NavType.StringType
                        nullable = false
                        defaultValue = Routes.NO_SUPPLIER
                    },
                ),
            ) {
                SupplierPurchasesScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.PIUTANG) {
                PiutangScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.CUSTOMERS) {
                CustomersScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.RESTOCK) {
                RestockScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.REPORTS) { ReportsScreen() }
            composable(Routes.SETTINGS) {
                SettingsScreen(onBack = { navController.popBackStack() })
            }
        }
        }
    }
}

private fun NavHostController.navigateSingleTopTo(route: String) {
    navigate(route) {
        popUpTo(Routes.HOME) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
