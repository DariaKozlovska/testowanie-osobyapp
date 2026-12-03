package pl.testowanie.osoby

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun DeleteScreen(repo: PersonRepository) {
    var people by remember { mutableStateOf(repo.getAll()) }
    var toDelete by remember { mutableStateOf<Person?>(null) }

    if (people.isEmpty()) {
        EmptyState("Brak osób do usunięcia")
    } else {
        LazyColumn(
            Modifier.fillMaxSize().testTag("delete_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(people, key = { it.id }) { p ->
                PersonCard(p) {
                    IconButton(
                        onClick = { toDelete = p },
                        modifier = Modifier.testTag("delete_${p.id}")
                    ) { Icon(Icons.Filled.Delete, contentDescription = "Usuń ${p.firstName} ${p.lastName}") }
                }
            }
        }
    }

    toDelete?.let { p ->
        AlertDialog(
            onDismissRequest = { toDelete = null },
            title = { Text("Usunąć osobę?") },
            text = { Text("${p.firstName} ${p.lastName} zostanie trwale usunięta.") },
            confirmButton = {
                TextButton(
                    modifier = Modifier.testTag("confirm_delete"),
                    onClick = { repo.delete(p.id); people = repo.getAll(); toDelete = null }
                ) { Text("Usuń") }
            },
            dismissButton = {
                TextButton(
                    modifier = Modifier.testTag("cancel_delete"),
                    onClick = { toDelete = null }
                ) { Text("Anuluj") }
            }
        )
    }
}