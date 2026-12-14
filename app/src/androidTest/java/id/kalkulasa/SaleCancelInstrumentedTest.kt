package id.kalkulasa

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.data.local.entity.ProductEntity
import id.kalkulasa.data.local.entity.VoucherEntity
import id.kalkulasa.data.repository.DepositRepositoryImpl
import id.kalkulasa.data.repository.SaleRepositoryImpl
import id.kalkulasa.domain.model.PaymentMethod
import id.kalkulasa.domain.model.Product
import id.kalkulasa.domain.usecase.DepositUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SaleCancelInstrumentedTest {

    @Test
    fun sale_then_cancel_restores_stock_voucher_and_deposit() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val db = Room.inMemoryDatabaseBuilder(context, KalkulasaDatabase::class.java)
            .allowMainThreadQueries()
            .addCallback(KalkulasaDatabase.FTS_CALLBACK)
            .build()
        try {
            val now = System.currentTimeMillis()
            val deviceId = "test-device"
            val depositRepository = DepositRepositoryImpl(db, deviceId)
            val saleRepository = SaleRepositoryImpl(db, db.changeLogDao(), deviceId, depositRepository)

            db.productDao().upsert(
                ProductEntity(
                    id = "p1",
                    nama = "Kopi",
                    kategoriId = null,
                    satuan = "pcs",
                    barcode = null,
                    hargaBeliRata2 = 1_000L,
                    hargaJual = 2_000L,
                    stok = 10.0,
                    stokMinimum = 1.0,
                    fotoUri = null,
                    diarsipkan = false,
                    updatedAt = now,
                    deviceId = deviceId,
                ),
            )
            db.voucherDao().upsert(
                VoucherEntity(
                    id = "v1",
                    kode = "HEMAT",
                    tipe = "NOMINAL",
                    nilai = 500L,
                    minimalBelanja = 0L,
                    kuota = 5,
                    terpakai = 0,
                    berlakuMulai = now - 1_000L,
                    berlakuSampai = now + 86_400_000L,
                    aktif = true,
                    updatedAt = now,
                    deviceId = deviceId,
                ),
            )
            depositRepository.add("Budi", 5_000L, null).getOrThrow()

            val product = Product(
                id = "p1",
                nama = "Kopi",
                kategoriId = null,
                satuan = "pcs",
                barcode = null,
                hargaBeliRata2 = 1_000L,
                hargaJual = 2_000L,
                stok = 10.0,
                stokMinimum = 1.0,
                fotoUri = null,
                diarsipkan = false,
            )
            val result = saleRepository.recordSale(
                items = listOf(product to 2.0),
                diskon = 0L,
                metodeBayar = PaymentMethod.TUNAI,
                catatan = null,
                namaPelanggan = "Budi",
                poinDitukar = 0,
                ppn = 0L,
                voucherKode = "HEMAT",
                metodeBayar2 = null,
                nominalBayar2 = 0L,
                depositTerpakai = 1_000L,
                diskonItem = emptyMap(),
                hargaEfektif = emptyMap(),
            )
            assertTrue("recordSale failed: ${result.exceptionOrNull()}", result.isSuccess)
            val sale = result.getOrThrow()

            assertEquals(8.0, db.productDao().getById("p1")!!.stok, 0.0)
            assertEquals(1, db.voucherDao().getById("v1")!!.terpakai)
            assertEquals(
                4_000L,
                db.depositDao().getForCustomer("Budi").sumOf { DepositUseCase.sisa(it.nominal, it.terpakai) },
            )

            val cancel = saleRepository.cancelSale(sale.id)
            assertTrue("cancelSale failed: ${cancel.exceptionOrNull()}", cancel.isSuccess)

            assertEquals(10.0, db.productDao().getById("p1")!!.stok, 0.0)
            assertEquals(0, db.voucherDao().getById("v1")!!.terpakai)
            assertTrue(db.voucherUsageDao().getForSale(sale.id).isEmpty())
            assertEquals(
                5_000L,
                db.depositDao().getForCustomer("Budi").sumOf { DepositUseCase.sisa(it.nominal, it.terpakai) },
            )
            assertEquals("BATAL", db.saleDao().getById(sale.id)!!.status)
        } finally {
            db.close()
        }
    }
}
