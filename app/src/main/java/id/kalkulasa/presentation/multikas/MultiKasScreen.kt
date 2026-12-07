@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package id.kalkulasa.presentation.multikas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.kalkulasa.R
import id.kalkulasa.core.util.RupiahFormatter
import id.kalkulasa.presentation.component.OnLifecycleResume
import id.kalkulasa.presentation.component.KalkulasaBackButton

@Composable
fun MultiKasScreen(
    onBack: () -> Unit,
    viewModel: MultiKasViewModel = hiltViewModel(),
) {
    val accounts by viewModel.accounts.collectAsStateWithLifecycle()
    val yearly by viewModel.yearly.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var nama by remember { mutableStateOf("") }
    var saldo by remember { mutableStateOf("") }
    OnLifecycleResume { viewModel.load() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(context.getString(R.string.multikas_title)) },
                navigationIcon = { KalkulasaBackButton(onBack) },
            )
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                Text(context.getString(R.string.multikas_accounts), style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(nama, { nama = it }, label = { Text(context.getString(R.string.multikas_name)) }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(saldo, { saldo = it.filter(Char::isDigit) }, label = { Text(context.getString(R.string.multikas_initial)) }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Button(onClick = { viewModel.addAccount(nama, saldo); nama = "" }, modifier = Modifier.fillMaxWidth()) { Text(context.getString(R.string.multikas_add)) }
                accounts.forEach { a ->
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), modifier = Modifier.fillMaxWidth().padding(top = 6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(a.nama)
                            Text(RupiahFormatter.format(a.saldoAwal))
                        }
                    }
                }
            }
            item {
                Text(context.getString(R.string.budget_yearly_title), style = MaterialTheme.typography.titleMedium)
                yearly.forEach { (year, total) ->
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), modifier = Modifier.fillMaxWidth().padding(top = 6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(year)
                            Text(RupiahFormatter.format(total))
                        }
                    }
                }
            }
        }
    }
}
