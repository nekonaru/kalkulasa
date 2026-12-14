package id.kalkulasa.baselineprofile

import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.uiautomator.By
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class BaselineProfileGenerator {

    @get:Rule
    val baselineProfileRule = BaselineProfileRule()

    @Test
    fun startup() = baselineProfileRule.collect(
        packageName = PACKAGE_NAME,
        includeInStartupProfile = true,
    ) {
        pressHome()
        startActivityAndWait()
        device.waitForIdle()

        // First run shows onboarding. Fill the business name and continue
        // so the home screen code paths are part of the profile too. On
        // later runs the profile already exists and these lookups are no-ops.
        device.findObject(By.clazz("android.widget.EditText"))?.let { field ->
            field.text = "Warung Uji"
            device.waitForIdle()
        }
        device.findObject(By.text("Mulai pakai Kalkulasa"))?.click()
        device.waitForIdle()

        // Visit every tab so all top-level destinations are in the profile.
        // Kasir is the most perf-sensitive daily journey.
        device.findObject(By.text("Kasir"))?.click()
        device.waitForIdle()
        // Type in the cashier search field so the debounced FTS search path
        // is part of the profile as well.
        device.findObject(By.clazz("android.widget.EditText"))?.let { field ->
            field.text = "a"
            device.waitForIdle()
        }
        device.findObject(By.text("Stok"))?.click()
        device.waitForIdle()
        device.findObject(By.text("Keuangan"))?.click()
        device.waitForIdle()
        device.findObject(By.text("Laporan"))?.click()
        device.waitForIdle()
        device.findObject(By.text("Beranda"))?.click()
        device.waitForIdle()
    }

    private companion object {
        const val PACKAGE_NAME = "id.kalkulasa"
    }
}
