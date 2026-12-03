package pl.testowanie.osoby

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(go: (String) -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Baza danych osobowych", style = MaterialTheme.typography.headlineSmall)
        tabs.forEach { t ->
            Button(
                onClick = { go(t.route) },
                modifier = Modifier.fillMaxWidth().testTag("btn_${t.route}")
            ) { Text(t.label) }
        }
    }
}