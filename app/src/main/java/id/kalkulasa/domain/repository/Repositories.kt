package id.kalkulasa.domain.repository

import androidx.paging.PagingData
import id.kalkulasa.domain.model.Attendance
import id.kalkulasa.domain.model.ActivityLog
import id.kalkulasa.domain.model.BusinessProfile
import id.kalkulasa.domain.model.CashBreakdown
import id.kalkulasa.domain.model.CategorySpend
import id.kalkulasa.domain.model.PurchaseRecord
import id.kalkulasa.domain.model.CapitalEntry
import id.kalkulasa.domain.model.Category
import id.kalkulasa.domain.model.CategoryType
import id.kalkulasa.domain.model.Customer
import id.kalkulasa.domain.model.DailyPoint
import id.kalkulasa.domain.model.Employee
import id.kalkulasa.domain.model.Expense
import id.kalkulasa.domain.model.Kasbon
import id.kalkulasa.domain.model.PayrollRecord
import id.kalkulasa.domain.model.PeriodReport
import id.kalkulasa.domain.model.Payable
import id.kalkulasa.domain.model.PayablePayment
import id.kalkulasa.domain.model.Product
import id.kalkulasa.domain.model.ProductProfit
import id.kalkulasa.domain.model.ProductSales
import id.kalkulasa.domain.model.Receivable
import id.kalkulasa.domain.model.Sale
import id.kalkulasa.domain.model.Budget
import id.kalkulasa.domain.model.Deposit
import id.kalkulasa.domain.model.CashAudit
import id.kalkulasa.domain.model.Bundle
import id.kalkulasa.domain.model.Supplier
import id.kalkulasa.domain.model.StockTransfer
import id.kalkulasa.domain.model.RecurringExpense
import id.kalkulasa.domain.model.ProfitShare
import id.kalkulasa.domain.model.ChecklistItem
import id.kalkulasa.domain.model.WorkShift
import id.kalkulasa.domain.model.Preorder
import id.kalkulasa.domain.model.PreorderLine
import id.kalkulasa.domain.model.Voucher
import id.kalkulasa.domain.model.SaleLine
import id.kalkulasa.domain.model.SalesTarget
import id.kalkulasa.domain.model.StockMovement
import id.kalkulasa.domain.model.SupplierSpend
import id.kalkulasa.domain.usecase.ImportProdukUseCase
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun observeProfile(): Flow<BusinessProfile?>
    suspend fun getProfile(): BusinessProfile?
    suspend fun saveProfile(profile: BusinessProfile)
}

interface ProductRepository {
    fun observeActive(query: String = ""): Flow<List<Product>>
    fun observeAll(query: String = ""): Flow<List<Product>>
    fun observeLowStockCount(): Flow<Int>
    fun observeLowStock(): Flow<List<Product>>
    fun observeInventoryValue(): Flow<Long>
    suspend fun getById(id: String): Product?
    suspend fun getByBarcode(barcode: String): Product?
    suspend fun getAll(): List<Product>
    suspend fun save(product: Product)
    suspend fun setArchived(id: String, archived: Boolean)
    /** Bulk-import products atomically. Returns count imported. */
    suspend fun importProducts(products: List<ImportProdukUseCase.ImportedProduct>): Int
    suspend fun setPinned(id: String, pinned: Boolean)
    suspend fun setFavorite(id: String, favorite: Boolean)
    suspend fun searchFts(query: String, limit: Int = 50): List<Product>
}

data class SearchResult(val products: List<String>, val customers: List<String>)

interface SearchRepository {
    suspend fun search(query: String, limit: Int = 50): SearchResult
}

interface EmployeeRepository {
    fun observeAll(): Flow<List<Employee>>
    suspend fun save(employee: Employee)
    suspend fun setActive(id: String, aktif: Boolean)
    suspend fun getById(id: String): Employee?
}

interface AttendanceRepository {
    fun observeBetween(from: Long, to: Long): Flow<List<Attendance>>
    suspend fun mark(karyawanId: String, tanggal: Long, status: String, upahDibayar: Long, catatan: String?): Result<Unit>
    suspend fun getBetween(from: Long, to: Long): List<Attendance>
}

interface KasbonRepository {
    suspend fun add(karyawanId: String, nominal: Long, catatan: String?)
    suspend fun getForEmployee(karyawanId: String, from: Long, to: Long): List<Kasbon>
}

interface PayrollRepository {
    fun observeAll(): Flow<List<PayrollRecord>>
    suspend fun pay(
        karyawan: Employee,
        from: Long,
        to: Long,
        upah: Long,
        kasbon: Long,
        dibayar: Long,
        kategoriNama: String,
        catatan: String,
    ): Result<Unit>
}

interface SupplierRepository {
    suspend fun supplierSpend(): List<SupplierSpend>
    suspend fun purchasesFromSupplier(name: String, from: Long, to: Long): List<PurchaseRecord>
}

interface CategoryRepository {
    fun observeByType(jenis: String): Flow<List<Category>>
    fun observeAll(): Flow<List<Category>>
    fun observeProductCategories(): Flow<List<Category>> = observeByType(CategoryType.PRODUCT)
    suspend fun addCategory(name: String, jenis: String)
    suspend fun rename(id: String, name: String)
    suspend fun delete(id: String)
}

interface StockRepository {
    fun observeRecentMovements(limit: Int = 100): Flow<List<StockMovement>>
    suspend fun recordStockIn(
        productId: String,
        qty: Double,
        hargaBeli: Long,
        pemasok: String?,
        catatan: String?,
        batch: String? = null,
        expiry: Long? = null,
    ): Result<Unit>
    suspend fun recordAdjustment(productId: String, newQty: Double, reason: String): Result<Unit>
    /** Apply a physical stock take atomically. Returns the number of products changed. */
    suspend fun applyAdjustments(items: List<Pair<String, Double>>, reason: String): Result<Int>
    suspend fun expiring(): List<Triple<String, Long, Double>>
    suspend fun priceHistory(productId: String): List<Pair<Long, Long>>
}

interface CustomerRepository {
    fun observeAll(): Flow<List<Customer>>
    fun observeAll(query: String): Flow<List<Customer>>
    suspend fun getById(id: String): Customer?
    suspend fun getByName(name: String): Customer?
    suspend fun resetPoints(id: String)
    suspend fun updateNotes(id: String, catatan: String?, tag: String?)
}

interface ReceivableRepository {
    fun observeAll(): Flow<List<Receivable>>
    fun observeOutstanding(): Flow<Long>
    suspend fun addManual(namaPelanggan: String, nominal: Long, jatuhTempo: Long?, catatan: String?): Result<Unit>
    suspend fun recordPayment(id: String, amount: Long): Result<Unit>
}

interface SalesTargetRepository {
    fun observeAll(): Flow<List<SalesTarget>>
    suspend fun save(jenis: String, nominal: Long): Result<Unit>
}

interface ActivityRepository {
    fun observeRecent(limit: Int = 200): Flow<List<ActivityLog>>
}

interface PayablePaymentRepository {
    fun observeRecent(limit: Int = 100): Flow<List<PayablePayment>>
    suspend fun sumBetween(from: Long, to: Long): Long
}

interface PreorderRepository {
    fun observeAll(): Flow<List<Preorder>>
    suspend fun getWithItems(id: String): Pair<Preorder, List<PreorderLine>>?
    suspend fun save(nama: String?, catatan: String?, items: List<PreorderLine>): Result<Unit>
    suspend fun mark(id: String, status: String): Result<Unit>
}

interface BundleRepository {
    fun observeActive(): Flow<List<Bundle>>
    suspend fun save(nama: String, hargaPaket: Long, items: List<Pair<String, Double>>): Result<Unit>
    suspend fun itemsFor(id: String): List<Pair<String, Double>>
}

interface SupplierRepositoryPro {
    fun observeAll(): Flow<List<Supplier>>
    suspend fun save(nama: String, telepon: String?, leadTimeDays: Int): Result<Unit>
}

interface TransferRepository {
    fun observeAll(): Flow<List<StockTransfer>>
    suspend fun save(dari: String, ke: String, catatan: String?, items: List<Pair<String, Double>>): Result<Unit>
}

interface RecurringExpenseRepository {
    fun observeActive(): Flow<List<RecurringExpense>>
    suspend fun save(kategori: String, nominal: Long, hari: Int): Result<Unit>
    suspend fun runOnce(id: String): Result<Unit>
}

interface ProfitShareRepository {
    fun observeActive(): Flow<List<ProfitShare>>
    suspend fun save(nama: String, persentase: Int): Result<Unit>
}

interface ChecklistRepository {
    fun observeItems(): Flow<List<ChecklistItem>>
    suspend fun toggle(itemId: String, selesai: Boolean): Result<Unit>
    suspend fun add(nama: String, fase: String): Result<Unit>
}

interface ShiftRepository {
    fun observeShifts(): Flow<List<id.kalkulasa.domain.model.WorkShift>>
    suspend fun saveShift(nama: String, mulai: Int, selesai: Int): Result<Unit>
    suspend fun setPin(employeeId: String, pin: String): Result<Unit>
    suspend fun verifyPin(employeeId: String, pin: String): Boolean
    suspend fun addOvertime(employeeId: String, menit: Int, upahHarian: Long): Result<Unit>
}

interface CashAccountRepository {
    fun observeActive(): Flow<List<id.kalkulasa.domain.model.CashAccount>>
    suspend fun add(nama: String, saldoAwal: Long): Result<Unit>
}

interface VoucherRepository {
    fun observeAll(): Flow<List<Voucher>>
    suspend fun findByCode(kode: String): Voucher?
    suspend fun save(voucher: Voucher): Result<Unit>
    suspend fun consume(id: String): Result<Unit>
}

interface DepositRepository {
    fun observeAll(): Flow<List<Deposit>>
    suspend fun add(nama: String, nominal: Long, catatan: String?): Result<Unit>
    suspend fun use(nama: String, jumlah: Long): Result<Unit>
}

interface BudgetRepository {
    fun observeForMonth(bulan: String): Flow<List<Budget>>
    suspend fun save(kategori: String, nominal: Long, bulan: String): Result<Unit>
}

interface CashAuditRepository {
    fun observeRecent(limit: Int = 100): Flow<List<CashAudit>>
    suspend fun record(sistem: Long, fisik: Long, catatan: String?): Result<Unit>
}

interface PayableRepository {
    fun observeAll(): Flow<List<Payable>>
    fun observeOutstanding(): Flow<Long>
    suspend fun add(pemasok: String, nominal: Long, jatuhTempo: Long?, catatan: String?): Result<Unit>
    suspend fun recordPayment(id: String, amount: Long): Result<Unit>
    suspend fun payBatch(items: List<Pair<String, Long>>): Result<Unit>
}

interface SaleRepository {
    fun observeRecentSales(limit: Int = 50): Flow<List<Sale>>
    suspend fun recordSale(
        items: List<Pair<Product, Double>>,
        diskon: Long,
        metodeBayar: String,
        catatan: String?,
        namaPelanggan: String? = null,
        poinDitukar: Int = 0,
        ppn: Long = 0L,
        voucherKode: String? = null,
        metodeBayar2: String? = null,
        nominalBayar2: Long = 0L,
        depositTerpakai: Long = 0L,
        diskonItem: Map<String, Long> = emptyMap(),
        hargaEfektif: Map<String, Long> = emptyMap(),
    ): Result<Sale>
    suspend fun cancelSale(saleId: String): Result<Unit>
    suspend fun salesBetween(from: Long, to: Long): List<Sale>
    fun salesPaging(from: Long, to: Long, pageSize: Int = 30): Flow<PagingData<Sale>>
    fun salesSearchPaging(query: String, pageSize: Int = 30): Flow<PagingData<Sale>>
    suspend fun searchSales(query: String, limit: Int = 20): List<Sale>
    suspend fun revenueBetween(from: Long, to: Long): Long
    suspend fun cogsBetween(from: Long, to: Long): Long
    suspend fun countBetween(from: Long, to: Long): Int
    suspend fun topProductsBetween(from: Long, to: Long, limit: Int): List<ProductSales>
    suspend fun dailyTrend(days: Int): List<DailyPoint>
    suspend fun dailyPointsBetween(from: Long, to: Long): List<DailyPoint>
    suspend fun saleItems(saleId: String): List<SaleLine>
    suspend fun mostProfitableBetween(from: Long, to: Long, limit: Int): List<ProductProfit>
    suspend fun lastCompletedSale(): Pair<Sale, List<SaleLine>>?
}

interface FinanceRepository {
    fun observeRecentExpenses(limit: Int = 100): Flow<List<Expense>>
    fun observeRecentCapitalEntries(limit: Int = 100): Flow<List<CapitalEntry>>
    fun observeRecentPurchases(limit: Int = 100): Flow<List<PurchaseRecord>>
    suspend fun addCapital(tipe: String, nominal: Long, catatan: String?)
    suspend fun addExpense(kategoriId: String?, kategoriNama: String, nominal: Long, catatan: String?): Result<Unit>
    suspend fun cashBalance(): Long
    suspend fun cashBreakdown(): CashBreakdown
    suspend fun netCapital(): Long
    suspend fun unsettledKasbon(): Long
    suspend fun cashFlowBetween(from: Long, to: Long): id.kalkulasa.domain.usecase.ArusKasUseCase.Ringkasan
    suspend fun expensesByCategoryBetween(from: Long, to: Long): List<CategorySpend>
    suspend fun expensesBetween(from: Long, to: Long): Long
    suspend fun purchasesBetween(from: Long, to: Long): Long
}

interface ReportRepository {
    suspend fun reportBetween(from: Long, to: Long): PeriodReport
    suspend fun exportCsv(from: Long, to: Long): String
    suspend fun exportPdfBytes(from: Long, to: Long): ByteArray
    suspend fun shareText(from: Long, to: Long): String
}

interface BackupRepository {
    /** Serialize the whole database to a JSON string. */
    suspend fun exportJson(): String

    /**
     * Stream the same JSON document to [out] row by row, without holding the
     * whole backup in memory. The caller owns and closes the stream.
     */
    suspend fun exportTo(out: java.io.OutputStream)

    /** Replace all local data with the content of the given JSON backup. */
    suspend fun importJson(json: String): Result<Unit>
}
