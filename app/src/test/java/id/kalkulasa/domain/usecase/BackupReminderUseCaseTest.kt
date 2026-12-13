package id.kalkulasa.domain.usecase

import com.google.common.truth.Truth.assertThat
import org.junit.Test
import java.text.SimpleDateFormat
import java.util.Locale

class BackupReminderUseCaseTest {

    private val now = 1_700_000_000_000L
    private val dayMillis = 24L * 60 * 60 * 1000

    private fun stamp(millis: Long): String =
        SimpleDateFormat("yyyyMMdd", Locale.US).format(millis)

    @Test
    fun missing_or_invalid_stamp_has_no_age() {
        assertThat(BackupReminderUseCase.daysSince(null, now)).isNull()
        assertThat(BackupReminderUseCase.daysSince("20260230", now)).isNull()
        assertThat(BackupReminderUseCase.daysSince("not-a-date", now)).isNull()
        assertThat(BackupReminderUseCase.daysSince("2026-12-13", now)).isNull()
    }

    @Test
    fun age_counts_whole_days() {
        assertThat(BackupReminderUseCase.daysSince(stamp(now), now)).isEqualTo(0)
        assertThat(BackupReminderUseCase.daysSince(stamp(now - 6 * dayMillis), now)).isEqualTo(6)
        assertThat(BackupReminderUseCase.daysSince(stamp(now - 7 * dayMillis), now)).isEqualTo(7)
        assertThat(BackupReminderUseCase.daysSince(stamp(now - 30 * dayMillis), now)).isEqualTo(30)
    }

    @Test
    fun future_stamp_counts_as_zero() {
        assertThat(BackupReminderUseCase.daysSince(stamp(now + 2 * dayMillis), now)).isEqualTo(0)
    }

    @Test
    fun reminder_needed_when_missing_invalid_or_stale() {
        assertThat(BackupReminderUseCase.needsReminder(null, now)).isTrue()
        assertThat(BackupReminderUseCase.needsReminder("bad", now)).isTrue()
        assertThat(BackupReminderUseCase.needsReminder(stamp(now - 6 * dayMillis), now)).isFalse()
        assertThat(BackupReminderUseCase.needsReminder(stamp(now - 7 * dayMillis), now)).isTrue()
    }
}
