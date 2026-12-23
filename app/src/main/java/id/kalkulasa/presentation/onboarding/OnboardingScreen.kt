package id.kalkulasa.presentation.onboarding

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.kalkulasa.R
import id.kalkulasa.presentation.component.KalkulasaIconMedallion
import id.kalkulasa.presentation.component.KalkulasaMark
import id.kalkulasa.presentation.theme.KalkulasaMotion
import id.kalkulasa.presentation.theme.rememberReducedMotion

@Composable
fun OnboardingScreen(
    onDone: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        OnboardingBackdrop()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            StaggeredIn(index = 0) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    KalkulasaMark(size = 46.dp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = context.getString(R.string.app_name),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }
            StaggeredIn(index = 1) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = context.getString(R.string.onboarding_welcome),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = context.getString(R.string.onboarding_subtitle),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            StaggeredIn(index = 2) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BenefitRow(icon = Icons.Rounded.PointOfSale, labelRes = R.string.onboarding_benefit_cashier)
                    BenefitRow(icon = Icons.Rounded.Inventory2, labelRes = R.string.onboarding_benefit_stock)
                    BenefitRow(icon = Icons.Rounded.Assessment, labelRes = R.string.onboarding_benefit_report)
                }
            }
            StaggeredIn(index = 3) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = state.namaUsaha,
                        onValueChange = viewModel::onNama,
                        label = { Text(context.getString(R.string.label_business_name)) },
                        placeholder = { Text(context.getString(R.string.hint_business_name)) },
                        singleLine = true,
                        isError = state.error == "NAME_REQUIRED",
                        supportingText = {
                            if (state.error == "NAME_REQUIRED") {
                                Text(context.getString(R.string.onboarding_name_required))
                            }
                        },
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = state.jenisUsaha,
                        onValueChange = viewModel::onJenis,
                        label = { Text(context.getString(R.string.label_business_type)) },
                        placeholder = { Text(context.getString(R.string.hint_business_type)) },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = state.modalAwal,
                        onValueChange = viewModel::onModal,
                        label = { Text(context.getString(R.string.label_initial_capital)) },
                        placeholder = { Text(context.getString(R.string.hint_initial_capital)) },
                        singleLine = true,
                        prefix = {
                            Text(
                                "Rp",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.bodyLarge,
                            )
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
            StaggeredIn(index = 4) {
                Button(
                    onClick = { viewModel.save(onDone) },
                    enabled = !state.saving,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = MaterialTheme.shapes.large,
                ) {
                    if (state.saving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = MaterialTheme.colorScheme.onPrimary,
                            strokeWidth = 2.dp,
                        )
                    } else {
                        Text(context.getString(R.string.button_start), style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
            StaggeredIn(index = 5) {
                Text(
                    text = context.getString(R.string.onboarding_local_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun BenefitRow(icon: ImageVector, labelRes: Int) {
    val context = LocalContext.current
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            KalkulasaIconMedallion(icon = icon, size = 40.dp, iconSize = 21.dp)
            Text(
                text = context.getString(labelRes),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f),
            )
            Icon(
                Icons.Rounded.Check,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun OnboardingBackdrop() {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    Canvas(modifier = Modifier.fillMaxSize()) {
        val topRadius = size.width * 0.9f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(primary.copy(alpha = 0.10f), Color.Transparent),
                center = Offset(size.width * 0.95f, size.height * 0.06f),
                radius = topRadius,
            ),
            radius = topRadius,
            center = Offset(size.width * 0.95f, size.height * 0.06f),
        )
        val bottomRadius = size.width * 0.8f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(secondary.copy(alpha = 0.07f), Color.Transparent),
                center = Offset(size.width * 0.0f, size.height * 0.75f),
                radius = bottomRadius,
            ),
            radius = bottomRadius,
            center = Offset(size.width * 0.0f, size.height * 0.75f),
        )
    }
}

/**
 * One-shot entrance: content fades and rises into place, later blocks follow
 * the first with a short stagger. Everything settles under reduced motion.
 */
@Composable
private fun StaggeredIn(index: Int, content: @Composable () -> Unit) {
    val reduced = rememberReducedMotion()
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { shown = true }
    val delay = if (reduced) 0 else index * KalkulasaMotion.stagger
    val progress by animateFloatAsState(
        targetValue = if (shown) 1f else 0f,
        animationSpec = tween(
            durationMillis = if (reduced) 0 else KalkulasaMotion.medium,
            delayMillis = delay,
            easing = KalkulasaMotion.enter,
        ),
        label = "staggeredIn$index",
    )
    Box(
        modifier = Modifier.graphicsLayer {
            alpha = progress
            translationY = (1f - progress) * 14.dp.toPx()
        },
    ) {
        content()
    }
}
