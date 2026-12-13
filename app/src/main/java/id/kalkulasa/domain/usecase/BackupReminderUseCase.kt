package id.kalkulasa.domain.usecase

import java.text.SimpleDateFormat
import java.util.Locale

/** Age of the last backup stamp written by settings (yyyyMMdd). Pure Kotlin, unit-tested. */
object BackupReminderUseCase {

    private const val DAY_MILLIS = 24L * 60 * 60 * 1000

    fun daysSince(day: String?, nowMillis: Long): Int? {
        if (day == null) return null
        val format = SimpleDateFormat("yyyyMMdd", Locale.US).apply { isLenient = false }
        val parsed = try {
            format.parse(day)
        } catch (_: Exception) {
            return null
        } ?: return null
        // Reject input that parses but does not round-trip (for example 20260230).
        if (format.format(parsed) != day) return null
        return ((nowMillis - parsed.time) / DAY_MILLIS).toInt().coerceAtLeast(0)
    }

    fun needsReminder(day: String?, nowMillis: Long): Boolean {
        val days = daysSince(day, nowMillis) ?: return true
        return days >= 7
    }
}
