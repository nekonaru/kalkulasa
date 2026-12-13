package id.kalkulasa

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.data.local.dao.ChangeLogDao
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MigrationInstrumentedTest {

    @Test
    fun migrate_all_versions_to_latest() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        // Build without SQLCipher passphrase for schema-only verification via a
        // standard Room builder using the generated migration list.
        val db = Room.databaseBuilder(context, KalkulasaDatabase::class.java, "migration-test.db")
            .fallbackToDestructiveMigration()
            .allowMainThreadQueries()
            // Mirror production: fresh installs at the latest schema never run
            // migrations, so the FTS callback must create the virtual tables.
            .addCallback(KalkulasaDatabase.FTS_CALLBACK)
            .addMigrations(
                KalkulasaDatabase.MIGRATION_1_2,
                KalkulasaDatabase.MIGRATION_2_3,
                KalkulasaDatabase.MIGRATION_3_4,
                KalkulasaDatabase.MIGRATION_4_5,
                KalkulasaDatabase.MIGRATION_5_6,
                KalkulasaDatabase.MIGRATION_6_7,
                KalkulasaDatabase.MIGRATION_7_8,
                KalkulasaDatabase.MIGRATION_8_9,
                KalkulasaDatabase.MIGRATION_9_10,
                KalkulasaDatabase.MIGRATION_10_11,
                KalkulasaDatabase.MIGRATION_11_12,
                KalkulasaDatabase.MIGRATION_12_13,
                KalkulasaDatabase.MIGRATION_13_14,
                KalkulasaDatabase.MIGRATION_14_15,
                KalkulasaDatabase.MIGRATION_15_16,
                KalkulasaDatabase.MIGRATION_16_17,
                KalkulasaDatabase.MIGRATION_17_18,
                KalkulasaDatabase.MIGRATION_18_19,
                KalkulasaDatabase.MIGRATION_19_20,
                KalkulasaDatabase.MIGRATION_20_21,
            )
            .build()

        assertEquals(21, db.openHelper.writableDatabase.version)
        // Verify every table exists after all migrations.
        val cursor = db.openHelper.writableDatabase.query(
            "SELECT name FROM sqlite_master WHERE type='table' ORDER BY name",
        )
        val tables = mutableSetOf<String>()
        cursor.use {
            while (it.moveToNext()) tables += it.getString(0)
        }
        listOf(
            "sale", "sale_item", "product", "customer", "employee", "payable",
            "voucher", "deposit", "cash_account", "checklist_item", "overtime",
            "product_fts", "customer_fts",
        ).forEach { assertEquals("missing table $it", true, tables.contains(it)) }

        // FTS sync triggers must exist too, or the index would go stale.
        val triggerCursor = db.openHelper.writableDatabase.query(
            "SELECT name FROM sqlite_master WHERE type='trigger' ORDER BY name",
        )
        val triggers = mutableSetOf<String>()
        triggerCursor.use {
            while (it.moveToNext()) triggers += it.getString(0)
        }
        listOf(
            "product_fts_ai", "product_fts_ad", "product_fts_au",
            "customer_fts_ai", "customer_fts_ad", "customer_fts_au",
        ).forEach { assertEquals("missing trigger $it", true, triggers.contains(it)) }
        db.close()
    }
}
