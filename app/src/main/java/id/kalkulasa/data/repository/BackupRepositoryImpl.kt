package id.kalkulasa.data.repository

import androidx.room.withTransaction
import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.data.local.entity.BusinessProfileEntity
import id.kalkulasa.data.local.entity.CapitalEntryEntity
import id.kalkulasa.data.local.entity.CategoryEntity
import id.kalkulasa.data.local.entity.CustomerEntity
import id.kalkulasa.data.local.entity.ExpenseEntity
import id.kalkulasa.data.local.entity.ProductEntity
import id.kalkulasa.data.local.entity.PurchaseEntity
import id.kalkulasa.data.local.entity.PurchaseItemEntity
import id.kalkulasa.data.local.entity.ReceivableEntity
import id.kalkulasa.data.local.entity.SaleEntity
import id.kalkulasa.data.local.entity.SaleItemEntity
import id.kalkulasa.data.local.entity.StockMovementEntity
import id.kalkulasa.domain.repository.BackupRepository
import org.json.JSONArray
import org.json.JSONObject
import javax.inject.Inject

/** JSON backup of the whole local database. Versioned so future restores can migrate. */
class BackupRepositoryImpl @Inject constructor(
    private val db: KalkulasaDatabase,
) : BackupRepository {

    override suspend fun exportJson(): String = db.withTransaction {
        val json = JSONObject()
        json.put("app", "kalkulasa")
        json.put("backupVersion", BACKUP_VERSION)
        json.put("exportedAt", System.currentTimeMillis())

        json.put("business_profile", JSONArray().apply {
            db.businessProfileDao().getProfile()?.let { put(it.toJson()) }
        })
        json.put("category", JSONArray().also { arr -> db.categoryDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("product", JSONArray().also { arr -> db.productDao().getAllActive().forEach { arr.put(it.toJson()) } })
        json.put("stock_movement", JSONArray().also { arr -> db.stockMovementDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("purchase", JSONArray().also { arr -> db.purchaseDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("purchase_item", JSONArray().also { arr -> db.purchaseDao().getAllItems().forEach { arr.put(it.toJson()) } })
        json.put("sale", JSONArray().also { arr -> db.saleDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("sale_item", JSONArray().also { arr -> db.saleDao().getAllItems().forEach { arr.put(it.toJson()) } })
        json.put("expense", JSONArray().also { arr -> db.expenseDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("capital_entry", JSONArray().also { arr -> db.capitalEntryDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("receivable", JSONArray().also { arr -> db.receivableDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("customer", JSONArray().also { arr -> db.customerDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("employee", JSONArray().also { arr -> db.employeeDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("attendance", JSONArray().also { arr -> db.attendanceDao().getBetween(0L, Long.MAX_VALUE).forEach { arr.put(it.toJson()) } })
        json.put("kasbon", JSONArray().also { arr -> db.kasbonDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("payroll", JSONArray().also { arr -> db.payrollDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("payable", JSONArray().also { arr -> db.payableDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("sales_target", JSONArray().also { arr -> db.salesTargetDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("payable_payment", JSONArray().also { arr -> db.payablePaymentDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("voucher", JSONArray().also { arr -> db.voucherDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("deposit", JSONArray().also { arr -> db.depositDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("budget", JSONArray().also { arr -> db.budgetDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("cash_audit", JSONArray().also { arr -> db.cashAuditDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("preorder", JSONArray().also { arr -> db.preorderDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("preorder_item", JSONArray().also { arr -> db.preorderDao().getAllItems().forEach { arr.put(it.toJson()) } })
        json.put("bundle", JSONArray().also { arr -> db.bundleDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("bundle_item", JSONArray().also { arr -> db.bundleDao().getAllItems().forEach { arr.put(it.toJson()) } })
        json.put("voucher_usage", JSONArray().also { arr -> db.voucherUsageDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("supplier", JSONArray().also { arr -> db.supplierDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("stock_transfer", JSONArray().also { arr -> db.stockTransferDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("stock_transfer_item", JSONArray().also { arr -> db.stockTransferDao().getAllItems().forEach { arr.put(it.toJson()) } })
        json.put("recurring_expense", JSONArray().also { arr -> db.recurringExpenseDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("profit_share", JSONArray().also { arr -> db.profitShareDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("checklist_item", JSONArray().also { arr -> db.checklistDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("checklist_log", JSONArray().also { arr -> db.checklistDao().getAllLogs().forEach { arr.put(it.toJson()) } })
        json.put("employee_pin", JSONArray().also { arr -> db.employeePinDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("work_shift", JSONArray().also { arr -> db.workShiftDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("overtime", JSONArray().also { arr -> db.overtimeDao().getAll().forEach { arr.put(it.toJson()) } })
        json.put("cash_account", JSONArray().also { arr -> db.cashAccountDao().getAll().forEach { arr.put(it.toJson()) } })
        json.toString()
    }

    override suspend fun importJson(json: String): Result<Unit> = runCatching {
        val root = JSONObject(json)
        require(root.optString("app") == "kalkulasa") { "File backup bukan backup Kalkulasa" }
        val version = root.optInt("backupVersion", -1)
        require(version in 1..BACKUP_VERSION) { "Versi backup tidak didukung" }
        // A file that merely contains the app marker must never be allowed to wipe
        // the database. Require the core tables that every version of our exporter writes.
        val coreTables = listOf(
            "business_profile", "category", "product", "stock_movement",
            "purchase", "sale", "expense", "capital_entry",
        ) + if (version >= 2) listOf("receivable") else emptyList()
        require(coreTables.all { root.optJSONArray(it) != null }) { "Isi backup tidak valid" }
        // Empty core tables would wipe the database and leave an empty app.
        require(
            coreTables.any { (root.optJSONArray(it)?.length() ?: 0) > 0 } ||
                root.optJSONArray("business_profile")?.length()?.let { it > 0 } == true,
        ) { "Backup tidak berisi data" }

        // Parse everything before touching the database so a corrupt file changes nothing.
        val profile = root.optJSONArray("business_profile")?.optJSONObject(0)?.toBusinessProfile()
        val categories = root.optJSONArray("category")?.toList { it.toCategory() } ?: emptyList()
        val products = root.optJSONArray("product")?.toList { it.toProduct() } ?: emptyList()
        val movements = root.optJSONArray("stock_movement")?.toList { it.toStockMovement() } ?: emptyList()
        val purchases = root.optJSONArray("purchase")?.toList { it.toPurchase() } ?: emptyList()
        val purchaseItems = root.optJSONArray("purchase_item")?.toList { it.toPurchaseItem() } ?: emptyList()
        val sales = root.optJSONArray("sale")?.toList { it.toSale() } ?: emptyList()
        val saleItems = root.optJSONArray("sale_item")?.toList { it.toSaleItem() } ?: emptyList()
        val expenses = root.optJSONArray("expense")?.toList { it.toExpense() } ?: emptyList()
        val capitalEntries = root.optJSONArray("capital_entry")?.toList { it.toCapitalEntry() } ?: emptyList()
        val receivables = root.optJSONArray("receivable")?.toList { it.toReceivable() } ?: emptyList()
        val customers = root.optJSONArray("customer")?.toList { it.toCustomer() } ?: emptyList()
        val employees = root.optJSONArray("employee")?.toList { it.toEmployee() } ?: emptyList()
        val attendances = root.optJSONArray("attendance")?.toList { it.toAttendance() } ?: emptyList()
        val kasbons = root.optJSONArray("kasbon")?.toList { it.toKasbon() } ?: emptyList()
        val payrolls = root.optJSONArray("payroll")?.toList { it.toPayroll() } ?: emptyList()
        val payables = root.optJSONArray("payable")?.toList { it.toPayable() } ?: emptyList()
        val targets = root.optJSONArray("sales_target")?.toList { it.toSalesTarget() } ?: emptyList()
        val payments = root.optJSONArray("payable_payment")?.toList { it.toPayablePayment() } ?: emptyList()
        val vouchers = root.optJSONArray("voucher")?.toList { it.toVoucher() } ?: emptyList()
        val deposits = root.optJSONArray("deposit")?.toList { it.toDeposit() } ?: emptyList()
        val budgets = root.optJSONArray("budget")?.toList { it.toBudget() } ?: emptyList()
        val audits = root.optJSONArray("cash_audit")?.toList { it.toCashAudit() } ?: emptyList()
        val preorders = root.optJSONArray("preorder")?.toList { it.toPreorder() } ?: emptyList()
        val preorderItems = root.optJSONArray("preorder_item")?.toList { it.toPreorderItem() } ?: emptyList()
        val bundles = root.optJSONArray("bundle")?.toList { it.toBundle() } ?: emptyList()
        val bundleItems = root.optJSONArray("bundle_item")?.toList { it.toBundleItem() } ?: emptyList()
        val voucherUsages = root.optJSONArray("voucher_usage")?.toList { it.toVoucherUsage() } ?: emptyList()
        val suppliersPro = root.optJSONArray("supplier")?.toList { it.toSupplierPro() } ?: emptyList()
        val transfers = root.optJSONArray("stock_transfer")?.toList { it.toStockTransfer() } ?: emptyList()
        val transferItems = root.optJSONArray("stock_transfer_item")?.toList { it.toStockTransferItem() } ?: emptyList()
        val recurringExpenses = root.optJSONArray("recurring_expense")?.toList { it.toRecurringExpense() } ?: emptyList()
        val profitShares = root.optJSONArray("profit_share")?.toList { it.toProfitShare() } ?: emptyList()
        val checklistItems = root.optJSONArray("checklist_item")?.toList { it.toChecklistItem() } ?: emptyList()
        val checklistLogs = root.optJSONArray("checklist_log")?.toList { it.toChecklistLog() } ?: emptyList()
        val employeePins = root.optJSONArray("employee_pin")?.toList { it.toEmployeePin() } ?: emptyList()
        val workShifts = root.optJSONArray("work_shift")?.toList { it.toWorkShift() } ?: emptyList()
        val overtimes = root.optJSONArray("overtime")?.toList { it.toOvertime() } ?: emptyList()
        val cashAccounts = root.optJSONArray("cash_account")?.toList { it.toCashAccount() } ?: emptyList()

        db.withTransaction {
            db.clearAllTables()
            profile?.let { db.businessProfileDao().upsert(it) }
            categories.forEach { db.categoryDao().upsert(it) }
            products.forEach { db.productDao().upsert(it) }
            movements.forEach { db.stockMovementDao().insert(it) }
            purchases.forEach { db.purchaseDao().insert(it) }
            purchaseItems.forEach { db.purchaseDao().insertItem(it) }
            sales.forEach { db.saleDao().insert(it) }
            saleItems.forEach { db.saleDao().insertItem(it) }
            expenses.forEach { db.expenseDao().insert(it) }
            capitalEntries.forEach { db.capitalEntryDao().insert(it) }
            receivables.forEach { db.receivableDao().upsert(it) }
            customers.forEach { db.customerDao().upsert(it) }
            employees.forEach { db.employeeDao().upsert(it) }
            attendances.forEach { db.attendanceDao().upsert(it) }
            kasbons.forEach { db.kasbonDao().upsert(it) }
            payrolls.forEach { db.payrollDao().upsert(it) }
            payables.forEach { db.payableDao().upsert(it) }
            targets.forEach { db.salesTargetDao().upsert(it) }
            payments.forEach { db.payablePaymentDao().insert(it) }
            vouchers.forEach { db.voucherDao().upsert(it) }
            deposits.forEach { db.depositDao().upsert(it) }
            budgets.forEach { db.budgetDao().upsert(it) }
            audits.forEach { db.cashAuditDao().insert(it) }
            preorders.forEach { db.preorderDao().upsert(it) }
            preorderItems.forEach { db.preorderDao().insertItems(listOf(it)) }
            bundles.forEach { db.bundleDao().upsert(it) }
            bundleItems.forEach { db.bundleDao().insertItems(listOf(it)) }
            voucherUsages.forEach { db.voucherUsageDao().insert(it) }
            suppliersPro.forEach { db.supplierDao().upsert(it) }
            transfers.forEach { db.stockTransferDao().upsert(it) }
            transferItems.forEach { db.stockTransferDao().insertItems(listOf(it)) }
            recurringExpenses.forEach { db.recurringExpenseDao().upsert(it) }
            profitShares.forEach { db.profitShareDao().upsert(it) }
            checklistItems.forEach { db.checklistDao().upsertItem(it) }
            checklistLogs.forEach { db.checklistDao().upsertLog(it) }
            employeePins.forEach { db.employeePinDao().upsert(it) }
            workShifts.forEach { db.workShiftDao().upsert(it) }
            overtimes.forEach { db.overtimeDao().upsert(it) }
            cashAccounts.forEach { db.cashAccountDao().upsert(it) }
        }
    }

    private fun <T> JSONArray.toList(map: (JSONObject) -> T): List<T> =
        (0 until length()).map { map(getJSONObject(it)) }

    // JSON helpers
    private fun jPut(obj: JSONObject, name: String, value: Any?) {
        if (value == null) obj.put(name, JSONObject.NULL) else obj.put(name, value)
    }

    private fun JSONObject.optLongOrNull(name: String): Long? =
        if (isNull(name)) null else getLong(name)

    private fun JSONObject.optInt(name: String, default: Int): Int =
        if (has(name) && !isNull(name)) getInt(name) else default

    private fun BusinessProfileEntity.toJson() = JSONObject().apply {
        put("id", id); put("namaUsaha", namaUsaha); put("jenisUsaha", jenisUsaha)
        put("modalAwal", modalAwal); put("dibuatPada", dibuatPada); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun CategoryEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama); put("jenis", jenis); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun ProductEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama)
        jPut(this, "kategoriId", kategoriId)
        put("satuan", satuan); jPut(this, "barcode", barcode)
        put("hargaBeliRata2", hargaBeliRata2); put("hargaJual", hargaJual)
        put("stok", stok); put("stokMinimum", stokMinimum)
        jPut(this, "fotoUri", fotoUri); put("diarsipkan", diarsipkan); put("isPinned", isPinned)
        put("updatedAt", updatedAt); put("isFavorite", isFavorite)
        put("hargaGrosir", hargaGrosir); put("qtyGrosir", qtyGrosir)
        jPut(this, "lokasi", lokasi); jPut(this, "satuanKonversi", satuanKonversi); put("qtyKonversi", qtyKonversi)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun StockMovementEntity.toJson() = JSONObject().apply {
        put("id", id); put("produkId", produkId); put("tipe", tipe); put("jumlah", jumlah)
        put("hargaSatuan", hargaSatuan); jPut(this, "referensiId", referensiId)
        jPut(this, "catatan", catatan); put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "batch", batch); jPut(this, "expiry", expiry)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun PurchaseEntity.toJson() = JSONObject().apply {
        put("id", id); jPut(this, "pemasok", pemasok); put("total", total); put("waktu", waktu)
        jPut(this, "catatan", catatan); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun PurchaseItemEntity.toJson() = JSONObject().apply {
        put("id", id); put("purchaseId", purchaseId); put("produkId", produkId)
        put("jumlah", jumlah); put("hargaBeli", hargaBeli); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.EmployeeEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama)
        jPut(this, "jabatan", jabatan); jPut(this, "telepon", telepon)
        put("upahHarian", upahHarian); put("aktif", aktif); put("dibuatPada", dibuatPada); put("role", role)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.AttendanceEntity.toJson() = JSONObject().apply {
        put("id", id); put("karyawanId", karyawanId); put("tanggal", tanggal)
        put("status", status); put("upahDibayar", upahDibayar)
        jPut(this, "catatan", catatan); put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.PayablePaymentEntity.toJson() = JSONObject().apply {
        put("id", id); put("payableId", payableId); put("pemasok", pemasok)
        put("nominal", nominal); jPut(this, "catatan", catatan)
        put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.PreorderEntity.toJson() = JSONObject().apply {
        put("id", id); jPut(this, "namaPelanggan", namaPelanggan); put("status", status)
        put("total", total); jPut(this, "catatan", catatan); put("waktu", waktu)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.PreorderItemEntity.toJson() = JSONObject().apply {
        put("id", id); put("preorderId", preorderId); put("produkId", produkId)
        put("namaProduk", namaProduk); put("jumlah", jumlah); put("hargaJual", hargaJual)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.BundleEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama); put("hargaPaket", hargaPaket); put("aktif", aktif)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.BundleItemEntity.toJson() = JSONObject().apply {
        put("id", id); put("bundleId", bundleId); put("produkId", produkId); put("jumlah", jumlah)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.VoucherUsageEntity.toJson() = JSONObject().apply {
        put("id", id); put("voucherId", voucherId); put("voucherKode", voucherKode)
        put("namaPelanggan", namaPelanggan); put("saleId", saleId); put("waktu", waktu)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.EmployeePinEntity.toJson() = JSONObject().apply {
        put("id", id); put("employeeId", employeeId); put("pinHash", pinHash)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.WorkShiftEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama); put("jamMulaiMenit", jamMulaiMenit)
        put("jamSelesaiMenit", jamSelesaiMenit); put("aktif", aktif); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.OvertimeEntity.toJson() = JSONObject().apply {
        put("id", id); put("employeeId", employeeId); put("tanggal", tanggal)
        put("menit", menit); put("nominal", nominal); put("dibayar", dibayar)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.BudgetEntity.toJson() = JSONObject().apply {
        put("id", id); put("kategoriNama", kategoriNama); put("nominal", nominal); put("bulan", bulan)
        put("updatedAt", updatedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.CashAuditEntity.toJson() = JSONObject().apply {
        put("id", id); put("tanggal", tanggal); put("sistem", sistem); put("fisik", fisik)
        put("selisih", selisih); jPut(this, "catatan", catatan); put("waktu", waktu)
        put("updatedAt", updatedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.VoucherEntity.toJson() = JSONObject().apply {
        put("id", id); put("kode", kode); put("tipe", tipe); put("nilai", nilai)
        put("minimalBelanja", minimalBelanja); put("kuota", kuota); put("terpakai", terpakai)
        put("berlakuMulai", berlakuMulai); put("berlakuSampai", berlakuSampai); put("aktif", aktif)
        put("scope", scope); jPut(this, "namaPelanggan", namaPelanggan)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.DepositEntity.toJson() = JSONObject().apply {
        put("id", id); put("namaPelanggan", namaPelanggan); put("nominal", nominal)
        put("terpakai", terpakai); put("waktu", waktu); jPut(this, "catatan", catatan)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.SalesTargetEntity.toJson() = JSONObject().apply {
        put("jenis", jenis); put("nominal", nominal); put("updatedAt", updatedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.PayableEntity.toJson() = JSONObject().apply {
        put("id", id); put("pemasok", pemasok); put("nominal", nominal); put("terbayar", terbayar)
        jPut(this, "jatuhTempo", jatuhTempo); jPut(this, "catatan", catatan)
        put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.KasbonEntity.toJson() = JSONObject().apply {
        put("id", id); put("karyawanId", karyawanId); put("nominal", nominal)
        put("terpakai", terpakai); jPut(this, "catatan", catatan); put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.PayrollEntity.toJson() = JSONObject().apply {
        put("id", id); put("karyawanId", karyawanId); put("namaKaryawan", namaKaryawan)
        put("periodeAwal", periodeAwal); put("periodeAkhir", periodeAkhir)
        put("totalUpah", totalUpah); put("totalKasbon", totalKasbon); put("dibayar", dibayar)
        put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun SaleEntity.toJson() = JSONObject().apply {
        put("id", id); put("subtotal", subtotal); put("diskon", diskon); put("total", total)
        put("metodeBayar", metodeBayar); put("status", status); put("waktu", waktu)
        jPut(this, "catatan", catatan)
        jPut(this, "customerId", customerId)
        put("updatedAt", updatedAt); put("poinDitukar", poinDitukar)
        put("ppn", ppn); jPut(this, "voucherKode", voucherKode)
        jPut(this, "metodeBayar2", metodeBayar2); put("nominalBayar2", nominalBayar2); put("depositTerpakai", depositTerpakai); jPut(this, "cashAccountId", cashAccountId)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun CustomerEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama); put("poin", poin); put("kunjungan", kunjungan)
        put("totalBelanja", totalBelanja); put("updatedAt", updatedAt)
        jPut(this, "catatan", catatan); jPut(this, "tag", tag)
        jPut(this, "tanggalLahir", tanggalLahir)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun SaleItemEntity.toJson() = JSONObject().apply {
        put("id", id); put("saleId", saleId); put("produkId", produkId); put("namaProduk", namaProduk)
        put("jumlah", jumlah); put("hargaJual", hargaJual); put("hppSaatJual", hppSaatJual); put("diskonItem", diskonItem)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun ExpenseEntity.toJson() = JSONObject().apply {
        put("id", id); jPut(this, "kategoriId", kategoriId); put("kategoriNama", kategoriNama)
        put("nominal", nominal); jPut(this, "catatan", catatan); put("waktu", waktu)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun CapitalEntryEntity.toJson() = JSONObject().apply {
        put("id", id); put("tipe", tipe); put("nominal", nominal)
        jPut(this, "catatan", catatan); put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun ReceivableEntity.toJson() = JSONObject().apply {
        put("id", id); put("namaPelanggan", namaPelanggan)
        jPut(this, "saleId", saleId)
        put("nominal", nominal); put("terbayar", terbayar)
        jPut(this, "jatuhTempo", jatuhTempo)
        jPut(this, "catatan", catatan); put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun JSONObject.str(name: String): String? = if (isNull(name)) null else getString(name)
    private fun JSONObject.strOr(name: String): String? = str(name)

    private fun JSONObject.toBusinessProfile() = BusinessProfileEntity(
        id = getString("id"), namaUsaha = getString("namaUsaha"), jenisUsaha = getString("jenisUsaha"),
        modalAwal = getLong("modalAwal"), dibuatPada = getLong("dibuatPada"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toCategory() = CategoryEntity(
        id = getString("id"), nama = getString("nama"), jenis = getString("jenis"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toProduct() = ProductEntity(
        id = getString("id"), nama = getString("nama"), kategoriId = str("kategoriId"),
        satuan = getString("satuan"), barcode = str("barcode"),
        hargaBeliRata2 = getLong("hargaBeliRata2"), hargaJual = getLong("hargaJual"),
        stok = getDouble("stok"), stokMinimum = getDouble("stokMinimum"),
        fotoUri = str("fotoUri"), diarsipkan = getBoolean("diarsipkan"),
        isPinned = optBoolean("isPinned", false), isFavorite = optBoolean("isFavorite", false),
        hargaGrosir = optLong("hargaGrosir", 0L), qtyGrosir = optDouble("qtyGrosir", 0.0),
        lokasi = str("lokasi"), satuanKonversi = str("satuanKonversi"), qtyKonversi = optDouble("qtyKonversi", 0.0),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toStockMovement() = StockMovementEntity(
        id = getString("id"), produkId = getString("produkId"), tipe = getString("tipe"),
        jumlah = getDouble("jumlah"), hargaSatuan = getLong("hargaSatuan"),
        referensiId = str("referensiId"), catatan = str("catatan"), waktu = getLong("waktu"),
        batch = str("batch"), expiry = optLongOrNull("expiry"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toPurchase() = PurchaseEntity(
        id = getString("id"), pemasok = str("pemasok"), total = getLong("total"),
        waktu = getLong("waktu"), catatan = str("catatan"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toPurchaseItem() = PurchaseItemEntity(
        id = getString("id"), purchaseId = getString("purchaseId"), produkId = getString("produkId"),
        jumlah = getDouble("jumlah"), hargaBeli = getLong("hargaBeli"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toSale() = SaleEntity(
        id = getString("id"), subtotal = getLong("subtotal"), diskon = getLong("diskon"),
        total = getLong("total"), metodeBayar = getString("metodeBayar"),
        status = getString("status"), waktu = getLong("waktu"), catatan = str("catatan"),
        customerId = str("customerId"), poinDitukar = optInt("poinDitukar", 0),
        ppn = optLong("ppn", 0L), voucherKode = str("voucherKode"),
        metodeBayar2 = str("metodeBayar2"), nominalBayar2 = optLong("nominalBayar2", 0L),
        depositTerpakai = optLong("depositTerpakai", 0L), cashAccountId = str("cashAccountId"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toEmployee() = id.kalkulasa.data.local.entity.EmployeeEntity(
        id = getString("id"), nama = getString("nama"),
        jabatan = str("jabatan"), telepon = str("telepon"),
        upahHarian = getLong("upahHarian"), aktif = getBoolean("aktif"),
        role = optString("role", "KASIR"),
        dibuatPada = getLong("dibuatPada"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toAttendance() = id.kalkulasa.data.local.entity.AttendanceEntity(
        id = getString("id"), karyawanId = getString("karyawanId"), tanggal = getLong("tanggal"),
        status = getString("status"), upahDibayar = getLong("upahDibayar"),
        catatan = str("catatan"), waktu = getLong("waktu"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toPayablePayment() = id.kalkulasa.data.local.entity.PayablePaymentEntity(
        id = getString("id"), payableId = getString("payableId"), pemasok = getString("pemasok"),
        nominal = getLong("nominal"), catatan = str("catatan"), waktu = getLong("waktu"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun id.kalkulasa.data.local.entity.ChecklistItemEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama); put("fase", fase); put("aktif", aktif)
        put("updatedAt", updatedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.ChecklistLogEntity.toJson() = JSONObject().apply {
        put("id", id); put("itemId", itemId); put("tanggal", tanggal); put("selesai", selesai)
        put("updatedAt", updatedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.RecurringExpenseEntity.toJson() = JSONObject().apply {
        put("id", id); put("kategoriNama", kategoriNama); put("nominal", nominal)
        put("hariPerBulan", hariPerBulan); put("aktif", aktif); jPut(this, "terakhirDijalankan", terakhirDijalankan)
        put("updatedAt", updatedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.ProfitShareEntity.toJson() = JSONObject().apply {
        put("id", id); put("namaPenerima", namaPenerima); put("persentase", persentase)
        put("aktif", aktif); put("updatedAt", updatedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.SupplierEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama); jPut(this, "telepon", telepon); put("leadTimeDays", leadTimeDays)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.StockTransferEntity.toJson() = JSONObject().apply {
        put("id", id); put("dariLokasi", dariLokasi); put("keLokasi", keLokasi)
        jPut(this, "catatan", catatan); put("waktu", waktu); put("updatedAt", updatedAt)
        jPut(this, "deletedAt", deletedAt); put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun id.kalkulasa.data.local.entity.StockTransferItemEntity.toJson() = JSONObject().apply {
        put("id", id); put("transferId", transferId); put("produkId", produkId); put("jumlah", jumlah)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun JSONObject.toChecklistItem() = id.kalkulasa.data.local.entity.ChecklistItemEntity(
        id = getString("id"), nama = getString("nama"), fase = getString("fase"),
        aktif = getBoolean("aktif"), updatedAt = getLong("updatedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toChecklistLog() = id.kalkulasa.data.local.entity.ChecklistLogEntity(
        id = getString("id"), itemId = getString("itemId"), tanggal = getLong("tanggal"),
        selesai = getBoolean("selesai"), updatedAt = getLong("updatedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toRecurringExpense() = id.kalkulasa.data.local.entity.RecurringExpenseEntity(
        id = getString("id"), kategoriNama = getString("kategoriNama"), nominal = getLong("nominal"),
        hariPerBulan = getInt("hariPerBulan"), aktif = getBoolean("aktif"),
        terakhirDijalankan = str("terakhirDijalankan"), updatedAt = getLong("updatedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toProfitShare() = id.kalkulasa.data.local.entity.ProfitShareEntity(
        id = getString("id"), namaPenerima = getString("namaPenerima"), persentase = getInt("persentase"),
        aktif = getBoolean("aktif"), updatedAt = getLong("updatedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toSupplierPro() = id.kalkulasa.data.local.entity.SupplierEntity(
        id = getString("id"), nama = getString("nama"), telepon = str("telepon"),
        leadTimeDays = getInt("leadTimeDays"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toStockTransfer() = id.kalkulasa.data.local.entity.StockTransferEntity(
        id = getString("id"), dariLokasi = getString("dariLokasi"), keLokasi = getString("keLokasi"),
        catatan = str("catatan"), waktu = getLong("waktu"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toStockTransferItem() = id.kalkulasa.data.local.entity.StockTransferItemEntity(
        id = getString("id"), transferId = getString("transferId"), produkId = getString("produkId"),
        jumlah = getDouble("jumlah"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toPreorder() = id.kalkulasa.data.local.entity.PreorderEntity(
        id = getString("id"), namaPelanggan = str("namaPelanggan"), status = getString("status"),
        total = getLong("total"), catatan = str("catatan"), waktu = getLong("waktu"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toPreorderItem() = id.kalkulasa.data.local.entity.PreorderItemEntity(
        id = getString("id"), preorderId = getString("preorderId"), produkId = getString("produkId"),
        namaProduk = getString("namaProduk"), jumlah = getDouble("jumlah"), hargaJual = getLong("hargaJual"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toBundle() = id.kalkulasa.data.local.entity.BundleEntity(
        id = getString("id"), nama = getString("nama"), hargaPaket = getLong("hargaPaket"),
        aktif = getBoolean("aktif"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toBundleItem() = id.kalkulasa.data.local.entity.BundleItemEntity(
        id = getString("id"), bundleId = getString("bundleId"), produkId = getString("produkId"),
        jumlah = getDouble("jumlah"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toVoucherUsage() = id.kalkulasa.data.local.entity.VoucherUsageEntity(
        id = getString("id"), voucherId = getString("voucherId"), voucherKode = getString("voucherKode"),
        namaPelanggan = getString("namaPelanggan"), saleId = getString("saleId"), waktu = getLong("waktu"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toEmployeePin() = id.kalkulasa.data.local.entity.EmployeePinEntity(
        id = getString("id"), employeeId = getString("employeeId"), pinHash = getString("pinHash"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toWorkShift() = id.kalkulasa.data.local.entity.WorkShiftEntity(
        id = getString("id"), nama = getString("nama"), jamMulaiMenit = getInt("jamMulaiMenit"),
        jamSelesaiMenit = getInt("jamSelesaiMenit"), aktif = getBoolean("aktif"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toOvertime() = id.kalkulasa.data.local.entity.OvertimeEntity(
        id = getString("id"), employeeId = getString("employeeId"), tanggal = getLong("tanggal"),
        menit = getInt("menit"), nominal = getLong("nominal"), dibayar = getBoolean("dibayar"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun id.kalkulasa.data.local.entity.CashAccountEntity.toJson() = JSONObject().apply {
        put("id", id); put("nama", nama); put("saldoAwal", saldoAwal); put("aktif", aktif)
        put("updatedAt", updatedAt); jPut(this, "deletedAt", deletedAt)
        put("deviceId", deviceId); put("syncStatus", syncStatus)
    }

    private fun JSONObject.toCashAccount() = id.kalkulasa.data.local.entity.CashAccountEntity(
        id = getString("id"), nama = getString("nama"), saldoAwal = getLong("saldoAwal"),
        aktif = getBoolean("aktif"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toBudget() = id.kalkulasa.data.local.entity.BudgetEntity(
        id = getString("id"), kategoriNama = getString("kategoriNama"),
        nominal = getLong("nominal"), bulan = getString("bulan"),
        updatedAt = getLong("updatedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toCashAudit() = id.kalkulasa.data.local.entity.CashAuditEntity(
        id = getString("id"), tanggal = getLong("tanggal"), sistem = getLong("sistem"),
        fisik = getLong("fisik"), selisih = getLong("selisih"), catatan = str("catatan"),
        waktu = getLong("waktu"), updatedAt = getLong("updatedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toVoucher() = id.kalkulasa.data.local.entity.VoucherEntity(
        id = getString("id"), kode = getString("kode"), tipe = getString("tipe"),
        nilai = getLong("nilai"), minimalBelanja = getLong("minimalBelanja"),
        kuota = getInt("kuota"), terpakai = getInt("terpakai"),
        berlakuMulai = getLong("berlakuMulai"), berlakuSampai = getLong("berlakuSampai"),
        aktif = getBoolean("aktif"), scope = optString("scope", "GLOBAL"), namaPelanggan = str("namaPelanggan"),
        updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toDeposit() = id.kalkulasa.data.local.entity.DepositEntity(
        id = getString("id"), namaPelanggan = getString("namaPelanggan"),
        nominal = getLong("nominal"), terpakai = getLong("terpakai"), waktu = getLong("waktu"),
        catatan = str("catatan"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toSalesTarget() = id.kalkulasa.data.local.entity.SalesTargetEntity(
        jenis = getString("jenis"), nominal = getLong("nominal"), updatedAt = getLong("updatedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toPayable() = id.kalkulasa.data.local.entity.PayableEntity(
        id = getString("id"), pemasok = getString("pemasok"), nominal = getLong("nominal"),
        terbayar = getLong("terbayar"), jatuhTempo = optLongOrNull("jatuhTempo"), catatan = str("catatan"),
        waktu = getLong("waktu"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toKasbon() = id.kalkulasa.data.local.entity.KasbonEntity(
        id = getString("id"), karyawanId = getString("karyawanId"), nominal = getLong("nominal"),
        catatan = str("catatan"), waktu = getLong("waktu"), terpakai = optBoolean("terpakai", false),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toPayroll() = id.kalkulasa.data.local.entity.PayrollEntity(
        id = getString("id"), karyawanId = getString("karyawanId"), namaKaryawan = getString("namaKaryawan"),
        periodeAwal = getLong("periodeAwal"), periodeAkhir = getLong("periodeAkhir"),
        totalUpah = getLong("totalUpah"), totalKasbon = getLong("totalKasbon"), dibayar = getLong("dibayar"),
        waktu = getLong("waktu"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toCustomer() = CustomerEntity(
        id = getString("id"), nama = getString("nama"), poin = getLong("poin"),
        kunjungan = getInt("kunjungan"), totalBelanja = getLong("totalBelanja"),
        catatan = str("catatan"), tag = str("tag"),
        tanggalLahir = optLongOrNull("tanggalLahir"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toSaleItem() = SaleItemEntity(
        id = getString("id"), saleId = getString("saleId"), produkId = getString("produkId"),
        namaProduk = getString("namaProduk"), jumlah = getDouble("jumlah"),
        hargaJual = getLong("hargaJual"), hppSaatJual = getLong("hppSaatJual"),
        diskonItem = optLong("diskonItem", 0L),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toExpense() = ExpenseEntity(
        id = getString("id"), kategoriId = str("kategoriId"), kategoriNama = getString("kategoriNama"),
        nominal = getLong("nominal"), catatan = str("catatan"), waktu = getLong("waktu"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toCapitalEntry() = CapitalEntryEntity(
        id = getString("id"), tipe = getString("tipe"), nominal = getLong("nominal"),
        catatan = str("catatan"), waktu = getLong("waktu"), updatedAt = getLong("updatedAt"),
        deletedAt = optLongOrNull("deletedAt"), deviceId = getString("deviceId"),
        syncStatus = optString("syncStatus", "PENDING"),
    )

    private fun JSONObject.toReceivable() = ReceivableEntity(
        id = getString("id"), namaPelanggan = getString("namaPelanggan"),
        saleId = str("saleId"),
        nominal = getLong("nominal"), terbayar = getLong("terbayar"),
        jatuhTempo = optLongOrNull("jatuhTempo"),
        catatan = str("catatan"), waktu = getLong("waktu"),
        updatedAt = getLong("updatedAt"), deletedAt = optLongOrNull("deletedAt"),
        deviceId = getString("deviceId"), syncStatus = optString("syncStatus", "PENDING"),
    )

    private companion object {
        const val BACKUP_VERSION = 20
    }
}
