package id.kalkulasa.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object OnboardingRoute

@Serializable
object HomeRoute

@Serializable
object CashierRoute

@Serializable
object StockRoute

@Serializable
object FinanceRoute

@Serializable
object ReportsRoute

@Serializable
object SettingsRoute

@Serializable
object PiutangRoute

@Serializable
object CustomersRoute

@Serializable
object RestockRoute

@Serializable
object CategoriesRoute

@Serializable
object SalesHistoryRoute

@Serializable
object ImportProductsRoute

@Serializable
object SuppliersRoute

@Serializable
data class SupplierDetailRoute(val supplier: String)

@Serializable
object EmployeesRoute

@Serializable
object PayableRoute

@Serializable
object StatementsRoute

@Serializable
object TargetRoute

@Serializable
object OpnameRoute

@Serializable
object ActivityRoute

@Serializable
object AgingRoute

@Serializable
object InsightsRoute

@Serializable
object PaymentHistoryRoute

@Serializable
object AttendanceReportRoute

@Serializable
object PromotionRoute

@Serializable
object FinanceMoreRoute

@Serializable
object CrmRoute

@Serializable
object DataToolsRoute

@Serializable
object KasirProRoute

@Serializable
object GudangProRoute

@Serializable
object KeuanganProRoute

@Serializable
object KaryawanProRoute

@Serializable
object CrmProRoute

@Serializable
object SistemRoute

@Serializable
object GudangLanjutanRoute

@Serializable
object KeuanganLanjutanRoute

@Serializable
object BroadcastRoute

@Serializable
object ShiftProRoute

@Serializable
object KeuanganAkhirRoute

@Serializable
object GudangLengkapRoute

@Serializable
object MultiKasRoute

@Serializable
object PayrollBatchRoute

object Routes {
    const val NO_SUPPLIER = "__no_supplier__"
}
