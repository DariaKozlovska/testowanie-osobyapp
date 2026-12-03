package pl.testowanie.osoby

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun PersonCard(p: Person, action: @Composable (() -> Unit)? = null) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("${p.firstName} ${p.lastName}", style = MaterialTheme.typography.titleMedium)
                Text("Ur.: ${p.birthDate}")
                Text("Tel.: ${p.phone}")
                Text("E-mail: ${p.email}")
                Text("Adres: ${p.address}")
            }
            action?.invoke()
        }
    }
}

@Composable
fun EmptyState(text: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.testTag("empty_state"))
    }
}