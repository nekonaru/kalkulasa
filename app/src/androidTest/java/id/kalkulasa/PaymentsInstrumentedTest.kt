package id.kalkulasa

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.data.local.entity.PayableEntity
import id.kalkulasa.data.local.entity.ReceivableEntity
import id.kalkulasa.data.repository.PayableRepositoryImpl
import id.kalkulasa.data.repository.ReceivableRepositoryImpl
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PaymentsInstrumentedTest {

    @Test
    fun receivable_partial_overpay_and_settle() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val db = Room.inMemoryDatabaseBuilder(context, KalkulasaDatabase::class.java)
            .allowMainThreadQueries()
            .addCallback(KalkulasaDatabase.FTS_CALLBACK)
            .build()
        try {
            val now = System.currentTimeMillis()
            db.receivableDao().upsert(
                ReceivableEntity(
                    id = "r1",
                    namaPelanggan = "Budi",
                    nominal = 10_000L,
                    terbayar = 0L,
                    waktu = now,
                    updatedAt = now,
                    deviceId = "test",
                ),
            )
            val repo = ReceivableRepositoryImpl(db, db.changeLogDao(), "test")

            assertTrue(repo.recordPayment("r1", 4_000L).isSuccess)
            assertEquals(4_000L, db.receivableDao().getById("r1")!!.terbayar)

            // Overpaying the remainder must fail and leave the balance untouched.
            assertTrue(repo.recordPayment("r1", 7_000L).isFailure)
            assertEquals(4_000L, db.receivableDao().getById("r1")!!.terbayar)

            assertTrue(repo.recordPayment("r1", 6_000L).isSuccess)
            assertEquals(10_000L, db.receivableDao().getById("r1")!!.terbayar)
        } finally {
            db.close()
        }
    }

    @Test
    fun payable_payment_writes_history_row() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val db = Room.inMemoryDatabaseBuilder(context, KalkulasaDatabase::class.java)
            .allowMainThreadQueries()
            .addCallback(KalkulasaDatabase.FTS_CALLBACK)
            .build()
        try {
            val now = System.currentTimeMillis()
            db.payableDao().upsert(
                PayableEntity(
                    id = "p1",
                    pemasok = "PT Sumber",
                    nominal = 8_000L,
                    terbayar = 0L,
                    waktu = now,
                    updatedAt = now,
                    deviceId = "test",
                ),
            )
            val repo = PayableRepositoryImpl(db, "test")

            assertTrue(repo.recordPayment("p1", 9_000L).isFailure)
            assertEquals(0L, db.payableDao().getById("p1")!!.terbayar)
            assertTrue(db.payablePaymentDao().getAll().isEmpty())

            assertTrue(repo.recordPayment("p1", 3_000L).isSuccess)
            assertEquals(3_000L, db.payableDao().getById("p1")!!.terbayar)
            val history = db.payablePaymentDao().getAll()
            assertEquals(1, history.size)
            assertEquals(3_000L, history.single().nominal)
            assertEquals("p1", history.single().payableId)
        } finally {
            db.close()
        }
    }
}
