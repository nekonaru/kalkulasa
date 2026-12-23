@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package id.kalkulasa.presentation.settings

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.kalkulasa.BuildConfig
import id.kalkulasa.R
import id.kalkulasa.core.datastore.ThemeMode
import id.kalkulasa.presentation.component.OnLifecycleResume
import id.kalkulasa.presentation.component.SectionHeader
import id.kalkulasa.presentation.component.KalkulasaCard
import id.kalkulasa.presentation.component.KalkulasaFilterChip
import kotlinx.coroutines.flow.collectLatest
import id.kalkulasa.presentation.component.KalkulasaBackButton

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val hasPin by viewModel.hasPin.collectAsStateWithLifecycle()
    val warungMode by viewModel.warungMode.collectAsStateWithLifecycle()
    val biometricEnabled by viewModel.biometricEnabled.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    OnLifecycleResume { viewModel.autoBackupIfNeeded() }
    val context = LocalContext.current
    val snackbar = remember { SnackbarHostState() }

    var pinDialog by remember { mutableStateOf(false) }
    var removingPin by remember { mutableStateOf(false) }
    var removePinInput by remember { mutableStateOf("") }
    var pinRemovalPending by remember { mutableStateOf(false) }
    var restoreConfirm by remember { mutableStateOf(false) }

    val pickBackup = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let { viewModel.restoreFrom(it) }
    }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is SettingsEvent.Message -> {
                    val message = when {
                        event.text == "SAVED" -> context.getString(R.string.saved_generic)
                        event.text == "RESTORED" -> context.getString(R.string.restore_done)
                        event.text.startsWith("BACKUP:") -> context.getString(R.string.backup_done) + ": " + event.text.removePrefix("BACKUP:")
                        event.text == "BACKUP_TOO_BIG" -> context.getString(R.string.backup_too_big)
                        event.text == "ERROR" -> context.getString(R.string.error_backup_unreadable)
                        event.text == "PIN_WRONG" -> context.getString(R.string.pin_wrong)
                        else -> context.getString(R.string.error_generic)
                    }
                    if (event.text == "SAVED" && pinRemovalPending) {
                        removingPin = false
                        pinRemovalPending = false
                    }
                    snackbar.showSnackbar(message)
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        topBar = {
            TopAppBar(
                title = { Text(context.getString(R.string.settings_title)) },
                navigationIcon = {
                    KalkulasaBackButton(onBack)
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Business profile
            SectionHeader(context.getString(R.string.settings_business))
            KalkulasaCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OutlinedTextField(
                        value = state.namaUsaha,
                        onValueChange = viewModel::onNama,
                        label = { Text(context.getString(R.string.label_business_name)) },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = state.jenisUsaha,
                        onValueChange = viewModel::onJenis,
                        label = { Text(context.getString(R.string.label_business_type)) },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Button(onClick = viewModel::saveProfile, modifier = Modifier.fillMaxWidth()) {
                        Text(context.getString(R.string.button_save))
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

            // Appearance
            SectionHeader(context.getString(R.string.settings_appearance))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    ThemeMode.SYSTEM to R.string.theme_system,
                    ThemeMode.LIGHT to R.string.theme_light,
                    ThemeMode.DARK to R.string.theme_dark,
                ).forEach { (mode, label) ->
                    KalkulasaFilterChip(
                        label = context.getString(label),
                        selected = themeMode == mode,
                        onClick = { viewModel.setThemeMode(mode) },
                    )
                }
            }

            // Display mode (Warung vs Pro)
            SectionHeader(context.getString(R.string.settings_display_mode))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    false to R.string.mode_pro,
                    true to R.string.mode_warung,
                ).forEach { (warung, label) ->
                    KalkulasaFilterChip(
                        label = context.getString(label),
                        selected = warungMode == warung,
                        onClick = { viewModel.setWarungMode(warung) },
                    )
                }
            }

            // Language
            SectionHeader(context.getString(R.string.settings_language))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    id.kalkulasa.core.localization.LanguagePreference.INDONESIAN to R.string.language_indonesian,
                    id.kalkulasa.core.localization.LanguagePreference.ENGLISH to R.string.language_english,
                ).forEach { (lang, label) ->
                    KalkulasaFilterChip(
                        label = context.getString(label),
                        selected = language == lang,
                        onClick = {
                            viewModel.setLanguage(lang)
                            (context as? android.app.Activity)?.recreate()
                        },
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

            // Security
            SectionHeader(context.getString(R.string.settings_security))
            Text(context.getString(R.string.pin_enable), style = MaterialTheme.typography.bodyLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (hasPin) {
                    OutlinedButton(onClick = { pinDialog = true }) { Text(context.getString(R.string.pin_change)) }
                    OutlinedButton(
                        onClick = { removingPin = true; removePinInput = "" },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    ) { Text(context.getString(R.string.pin_remove)) }
                } else {
                    Button(onClick = { pinDialog = true }) { Text(context.getString(R.string.pin_set)) }
                }
            }
            if (hasPin) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(context.getString(R.string.settings_biometric_unlock), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            context.getString(R.string.settings_biometric_unlock_desc),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Switch(
                        checked = biometricEnabled,
                        onCheckedChange = viewModel::setBiometricEnabled,
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

            // Data
            SectionHeader(context.getString(R.string.settings_data))
            Button(onClick = viewModel::backupNow, modifier = Modifier.fillMaxWidth()) { Text(context.getString(R.string.backup_now)) }
            OutlinedButton(onClick = { restoreConfirm = true }, modifier = Modifier.fillMaxWidth()) { Text(context.getString(R.string.restore_now)) }

            HorizontalDivider()

            // About
            SectionHeader(context.getString(R.string.about))
            Text(
                context.getString(R.string.version, BuildConfig.VERSION_NAME),
                style = MaterialTheme.typography.bodyLarge,
            )
            Text(
                context.getString(R.string.licenses),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }

    if (pinDialog) {
        PinDialog(
            onDismiss = { pinDialog = false },
            onSet = { pin -> viewModel.setPin(pin); pinDialog = false },
        )
    }

    if (removingPin) {
        AlertDialog(
            onDismissRequest = { removingPin = false },
            title = { Text(context.getString(R.string.pin_remove)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(context.getString(R.string.pin_enable))
                    OutlinedTextField(
                        value = removePinInput,
                        onValueChange = { removePinInput = it.filter(Char::isDigit).take(6) },
                        label = { Text(context.getString(R.string.pin_enter)) },
                        singleLine = true,
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        pinRemovalPending = true
                        viewModel.removePin(removePinInput)
                    },
                    enabled = removePinInput.length == 6,
                ) {
                    Text(context.getString(R.string.button_confirm))
                }
            },
            dismissButton = { TextButton(onClick = { removingPin = false }) { Text(context.getString(R.string.button_cancel)) } },
        )
    }

    if (restoreConfirm) {
        AlertDialog(
            onDismissRequest = { restoreConfirm = false },
            title = { Text(context.getString(R.string.restore_now)) },
            text = { Text(context.getString(R.string.restore_confirm)) },
            confirmButton = {
                TextButton(onClick = {
                    restoreConfirm = false
                    pickBackup.launch(arrayOf("application/json", "*/*"))
                }) { Text(context.getString(R.string.button_confirm)) }
            },
            dismissButton = { TextButton(onClick = { restoreConfirm = false }) { Text(context.getString(R.string.button_cancel)) } },
        )
    }
}

@Composable
private fun PinDialog(
    onDismiss: () -> Unit,
    onSet: (String) -> Unit,
) {
    val context = LocalContext.current
    var pin by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(context.getString(R.string.pin_set)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = pin,
                    onValueChange = { pin = it.filter(Char::isDigit).take(6); error = null },
                    label = { Text(context.getString(R.string.pin_new)) },
                    singleLine = true,
                    isError = error != null,
                    supportingText = error?.let { { Text(it) } },
                )
                OutlinedTextField(
                    value = confirm,
                    onValueChange = { confirm = it.filter(Char::isDigit).take(6); error = null },
                    label = { Text(context.getString(R.string.pin_confirm)) },
                    singleLine = true,
                    isError = error != null,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                when {
                    pin.length < 6 -> error = context.getString(R.string.pin_too_short)
                    pin != confirm -> error = context.getString(R.string.pin_mismatch)
                    else -> onSet(pin)
                }
            }) { Text(context.getString(R.string.button_save)) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(context.getString(R.string.button_cancel)) } },
    )
}
