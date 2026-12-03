package pl.testowanie.osoby

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun ListScreen(repo: PersonRepository) {
    val people = remember { repo.getAll() }
    if (people.isEmpty()) {
        EmptyState("Brak zapisanych osób")
        return
    }
    LazyColumn(
        Modifier.fillMaxSize().testTag("people_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(people, key = { it.id }) { p -> PersonCard(p) }
    }
}