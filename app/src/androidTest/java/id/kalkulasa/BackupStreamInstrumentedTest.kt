package id.kalkulasa

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.data.local.entity.ProductEntity
import id.kalkulasa.data.repository.BackupRepositoryImpl
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream

@RunWith(AndroidJUnit4::class)
class BackupStreamInstrumentedTest {

    @Test
    fun streamed_export_imports_into_fresh_database() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        fun newDb() = Room.inMemoryDatabaseBuilder(context, KalkulasaDatabase::class.java)
            .allowMainThreadQueries()
            .addCallback(KalkulasaDatabase.FTS_CALLBACK)
            .build()

        val source = newDb()
        try {
            val now = System.currentTimeMillis()
            source.productDao().upsert(
                ProductEntity(
                    id = "p1",
                    nama = "Kopi Susu",
                    kategoriId = null,
                    satuan = "gelas",
                    barcode = "8990001",
                    hargaBeliRata2 = 3_000L,
                    hargaJual = 5_000L,
                    stok = 7.0,
                    stokMinimum = 1.0,
                    fotoUri = null,
                    diarsipkan = false,
                    updatedAt = now,
                    deviceId = "test",
                ),
            )
            val bytes = ByteArrayOutputStream()
            BackupRepositoryImpl(source).exportTo(bytes)
            val json = bytes.toString(Charsets.UTF_8.name())
            assertTrue(json.startsWith("{\"app\":\"kalkulasa\""))
            assertTrue(json.contains("\"nama\":\"Kopi Susu\""))

            val restored = newDb()
            try {
                val result = BackupRepositoryImpl(restored).importJson(json)
                assertTrue("import failed: ${result.exceptionOrNull()}", result.isSuccess)
                val product = restored.productDao().getAllActive().single()
                assertEquals("Kopi Susu", product.nama)
                assertEquals(7.0, product.stok, 0.0)
            } finally {
                restored.close()
            }
        } finally {
            source.close()
        }
    }
}
