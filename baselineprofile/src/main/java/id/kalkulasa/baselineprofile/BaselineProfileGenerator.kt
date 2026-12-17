package id.kalkulasa.baselineprofile

import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until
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
        device.wait(Until.findObject(By.clazz("android.widget.EditText")), TIMEOUT_MS)?.let { field ->
            field.text = "Warung Uji"
            device.waitForIdle()
        }
        tap("Mulai pakai Kalkulasa")

        // Visit every tab so all top-level destinations are in the profile.
        // Kasir is the most perf-sensitive daily journey.
        tap("Kasir")
        // Type in the cashier search field so the debounced FTS search path
        // is part of the profile as well.
        device.wait(Until.findObject(By.clazz("android.widget.EditText")), TIMEOUT_MS)?.let { field ->
            field.text = "a"
            device.waitForIdle()
        }
        tap("Stok")
        tap("Keuangan")
        tap("Laporan")
        tap("Beranda")
    }

    /**
     * Finds the node right before clicking it. Re-finding avoids the stale
     * object errors that happen when a navigation transition replaces the UI
     * between an earlier lookup and the click.
     */
    private fun androidx.benchmark.macro.MacrobenchmarkScope.tap(text: String) {
        device.wait(Until.findObject(By.text(text)), TIMEOUT_MS)?.click()
        device.waitForIdle()
    }

    private companion object {
        const val PACKAGE_NAME = "id.kalkulasa"
        const val TIMEOUT_MS = 10_000L
    }
}
