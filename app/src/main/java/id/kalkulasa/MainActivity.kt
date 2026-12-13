package id.kalkulasa

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dagger.hilt.android.AndroidEntryPoint
import id.kalkulasa.core.datastore.SettingsDataStore
import id.kalkulasa.core.datastore.ThemeMode
import id.kalkulasa.presentation.MainViewModel
import id.kalkulasa.presentation.RootState
import id.kalkulasa.presentation.navigation.KalkulasaNavHost
import id.kalkulasa.presentation.theme.KalkulasaTheme
import javax.inject.Inject
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.isSystemInDarkTheme

// FragmentActivity (not ComponentActivity) so the biometric prompt can be
// owned by this activity on the PIN lock screen.
@AndroidEntryPoint
class MainActivity : androidx.fragment.app.FragmentActivity() {

    @Inject
    lateinit var settings: SettingsDataStore

    private val viewModel: MainViewModel by viewModels()

    // Reactive deep link state so shortcuts tapped while the app is already
    // running (or still locked) are handled, not only the cold-start intent.
    private var deepLinkUri by mutableStateOf<String?>(null)
    private var deepLinkTick by mutableStateOf(0)

    override fun attachBaseContext(newBase: Context) {
        val lang = id.kalkulasa.core.localization.LanguagePreference.get(newBase)
        val locale = java.util.Locale.forLanguageTag(lang)
        java.util.Locale.setDefault(locale)
        val config = android.content.res.Configuration(newBase.resources.configuration)
        config.setLocale(locale)
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Keep the splash on screen until the root state is resolved, so the
        // app never flashes a second loading screen.
        installSplashScreen().setKeepOnScreenCondition {
            viewModel.state.value is RootState.Loading
        }
        enableEdgeToEdge()
        deepLinkUri = intent.data?.toString()
        deepLinkTick = 1
        setContent {
            val biometricEnabled by settings.biometricEnabled.collectAsStateWithLifecycle(initialValue = true)
            val themeMode by settings.themeMode.collectAsStateWithLifecycle(initialValue = ThemeMode.SYSTEM)
            val darkTheme = when (themeMode) {
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }
            KalkulasaTheme(darkTheme = darkTheme) {
                val state by viewModel.state.collectAsStateWithLifecycle()
                when (val current = state) {
                    is RootState.Loading -> Box(
                        Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
                        contentAlignment = Alignment.Center,
                    ) { CircularProgressIndicator(color = MaterialTheme.colorScheme.primary) }
                    is RootState.Locked -> id.kalkulasa.presentation.lock.PinLockScreen(
                        onUnlock = viewModel::unlock,
                        biometricEnabled = biometricEnabled,
                    )
                    is RootState.Ready -> KalkulasaNavHost(
                        needsOnboarding = current.needsOnboarding,
                        deepLink = deepLinkUri,
                        deepLinkTick = deepLinkTick,
                    )
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        deepLinkUri = intent.data?.toString()
        deepLinkTick++
    }
}
