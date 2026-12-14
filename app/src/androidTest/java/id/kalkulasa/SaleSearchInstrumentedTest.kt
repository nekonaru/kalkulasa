package id.kalkulasa

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.data.local.entity.SaleEntity
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SaleSearchInstrumentedTest {

    private fun sale(id: String, method: String, waktu: Long) = SaleEntity(
        id = id,
        subtotal = 10_000L,
        diskon = 0L,
        total = 10_000L,
        metodeBayar = method,
        status = "SELESAI",
        waktu = waktu,
        catatan = null,
        updatedAt = waktu,
        deviceId = "test",
    )

    @Test
    fun search_sales_matches_method_and_id_newest_first() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val db = Room.inMemoryDatabaseBuilder(context, KalkulasaDatabase::class.java)
            .allowMainThreadQueries()
            .addCallback(KalkulasaDatabase.FTS_CALLBACK)
            .build()
        try {
            db.saleDao().apply {
                insert(sale("trx-001", "TUNAI", 100L))
                insert(sale("trx-002", "QRIS", 200L))
                insert(sale("trx-003", "TUNAI", 300L))
            }

            assertEquals(
                listOf("trx-003", "trx-001"),
                db.saleDao().searchSales("TUNAI", 10).map { it.id },
            )
            assertEquals(
                listOf("trx-002"),
                db.saleDao().searchSales("trx-002", 10).map { it.id },
            )
            assertEquals(
                listOf("trx-003"),
                db.saleDao().searchSales("TUNAI", 1).map { it.id },
            )
        } finally {
            db.close()
        }
    }
}
