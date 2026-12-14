package id.kalkulasa.presentation.settings

import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import id.kalkulasa.core.datastore.SettingsDataStore
import id.kalkulasa.core.datastore.ThemeMode
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.domain.model.BusinessProfile
import id.kalkulasa.domain.repository.BackupRepository
import id.kalkulasa.domain.repository.ProfileRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

sealed interface SettingsEvent {
    /** User-facing message, SAVED marker, or RESTORED marker. */
    data class Message(val text: String) : SettingsEvent
}

data class SettingsUiState(
    val namaUsaha: String = "",
    val jenisUsaha: String = "",
    val businessLoaded: Boolean = false,
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val settings: SettingsDataStore,
    private val profileRepository: ProfileRepository,
    private val backupRepository: BackupRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(SettingsUiState())
    val state: StateFlow<SettingsUiState> = _state.asStateFlow()

    val themeMode: StateFlow<ThemeMode> = settings.themeMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ThemeMode.SYSTEM)

    val hasPin: StateFlow<Boolean> = settings.hasPin
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val warungMode: StateFlow<Boolean> = settings.warungMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun setWarungMode(enabled: Boolean) {
        viewModelScope.launch { settings.setWarungMode(enabled) }
    }

    val biometricEnabled: StateFlow<Boolean> = settings.biometricEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), true)

    fun setBiometricEnabled(enabled: Boolean) {
        viewModelScope.launch { settings.setBiometricEnabled(enabled) }
    }

    private val _language = MutableStateFlow(id.kalkulasa.core.localization.LanguagePreference.get(context))
    val language: StateFlow<String> = _language.asStateFlow()

    /** Persist the language choice; the caller should recreate the activity. */
    fun setLanguage(lang: String) {
        id.kalkulasa.core.localization.LanguagePreference.set(context, lang)
        _language.value = lang
    }

    private val _events = Channel<SettingsEvent>(Channel.BUFFERED)
    val events: Flow<SettingsEvent> = _events.receiveAsFlow()

    init {
        viewModelScope.launch {
            val profile = profileRepository.getProfile()
            _state.value = SettingsUiState(
                namaUsaha = profile?.namaUsaha ?: "",
                jenisUsaha = profile?.jenisUsaha ?: "",
                businessLoaded = true,
            )
        }
    }

    fun onNama(value: String) { _state.value = _state.value.copy(namaUsaha = value) }
    fun onJenis(value: String) { _state.value = _state.value.copy(jenisUsaha = value) }

    fun saveProfile() {
        viewModelScope.launch {
            val current = profileRepository.getProfile()
            val state = _state.value
            profileRepository.saveProfile(
                BusinessProfile(
                    id = current?.id ?: java.util.UUID.randomUUID().toString(),
                    namaUsaha = state.namaUsaha.trim().ifEmpty { current?.namaUsaha ?: "Usaha Saya" },
                    jenisUsaha = state.jenisUsaha.trim().ifEmpty { current?.jenisUsaha ?: "Warung" },
                    modalAwal = current?.modalAwal ?: 0L,
                    dibuatPada = current?.dibuatPada ?: System.currentTimeMillis(),
                ),
            )
            _events.send(SettingsEvent.Message("SAVED"))
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { settings.setThemeMode(mode) }
    }

    fun setPin(pin: String) {
        viewModelScope.launch { settings.setPin(pin); _events.send(SettingsEvent.Message("SAVED")) }
    }

    fun removePin(pin: String) {
        if (pin.length != 6) {
            viewModelScope.launch { _events.send(SettingsEvent.Message("PIN_WRONG")) }
            return
        }
        viewModelScope.launch {
            if (settings.verifyPin(pin)) {
                settings.removePin()
                _events.send(SettingsEvent.Message("SAVED"))
            } else {
                _events.send(SettingsEvent.Message("PIN_WRONG"))
            }
        }
    }

    /** Export a full JSON backup to the public Downloads folder (app-specific dir below API 29). */
    fun backupNow() {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            val fileName = "kalkulasa-backup-${DateFormatter.fileStamp(System.currentTimeMillis())}.json"
            var pendingUri: Uri? = null
            val location: String = try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    val resolver = context.contentResolver
                    val values = android.content.ContentValues().apply {
                        put(MediaStore.Downloads.DISPLAY_NAME, fileName)
                        put(MediaStore.Downloads.MIME_TYPE, "application/json")
                        put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                        put(MediaStore.Downloads.IS_PENDING, 1)
                    }
                    val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                    pendingUri = uri
                    if (uri != null) {
                        resolver.openOutputStream(uri)?.use { backupRepository.exportTo(it) }
                            ?: error("output stream unavailable")
                        values.clear()
                        values.put(MediaStore.Downloads.IS_PENDING, 0)
                        resolver.update(uri, values, null, null)
                        pendingUri = null
                        fileName
                    } else {
                        writeBackupToAppDir(fileName)
                    }
                } else {
                    writeBackupToAppDir(fileName)
                }
            } catch (e: Exception) {
                pendingUri?.let { context.contentResolver.delete(it, null, null) }
                _events.send(SettingsEvent.Message("ERROR"))
                return@launch
            }
            _events.send(SettingsEvent.Message("BACKUP:$location"))
        }
    }

    fun autoBackupIfNeeded() {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            val today = DateFormatter.fileStamp(System.currentTimeMillis()).take(8)
            if (settings.lastBackupDay.first() == today) return@launch
            runCatching {
                writeBackupToAppDir("kalkulasa-auto-$today.json")
                settings.markBackedUp(today)
            }
        }
    }

    private suspend fun writeBackupToAppDir(fileName: String): String {
        val dir = context.getExternalFilesDir(null) ?: context.filesDir
        File(dir, fileName).outputStream().use { backupRepository.exportTo(it) }
        return fileName
    }

    /** Restore from a content URI chosen by the user. */
    fun restoreFrom(uri: Uri) {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            try {
                val resolver = context.contentResolver
                val size = resolver.openAssetFileDescriptor(uri, "r")?.use { it.length }
                if (size == null || size <= 0L || size > MAX_BACKUP_BYTES) {
                    _events.send(SettingsEvent.Message(if (size != null && size > MAX_BACKUP_BYTES) "BACKUP_TOO_BIG" else "ERROR"))
                    return@launch
                }
                val json = resolver.openInputStream(uri)?.use { it.bufferedReader().readText() }
                if (json == null) {
                    _events.send(SettingsEvent.Message("ERROR"))
                    return@launch
                }
                backupRepository.importJson(json)
                    .onSuccess { _events.send(SettingsEvent.Message("RESTORED")) }
                    .onFailure { _events.send(SettingsEvent.Message("ERROR")) }
            } catch (e: Exception) {
                _events.send(SettingsEvent.Message(e.message ?: "ERROR"))
            }
        }
    }

    /** Share the last backup? Kept minimal: restore only + backup export. */
    fun ignore() = Unit

    private companion object {
        const val MAX_BACKUP_BYTES = 25L * 1024 * 1024 // 25 MB is enough for years of shop data
    }
}
