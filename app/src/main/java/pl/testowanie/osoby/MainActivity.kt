package pl.testowanie.osoby

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repo = PersonRepository(applicationContext)
        setContent { MaterialTheme { App(repo) } }
    }
}

data class Tab(val route: String, val label: String, val icon: ImageVector)

val tabs = listOf(
    Tab("add", "Dodaj osobę", Icons.Filled.Add),
    Tab("list", "Lista osób", Icons.AutoMirrored.Filled.List),
    Tab("delete", "Usuń osobę", Icons.Filled.Delete)
)

private fun titleFor(route: String) = when (route) {
    "add" -> "Dodaj osobę"
    "list" -> "Lista osób"
    "delete" -> "Usuń osobę"
    else -> "Osoby"
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun App(repo: PersonRepository) {
    val nav = rememberNavController()
    val route = nav.currentBackStackEntryAsState().value?.destination?.route ?: "home"

    Scaffold(
        modifier = Modifier.semantics { testTagsAsResourceId = true },
        topBar = {
            TopAppBar(
                title = { Text(titleFor(route)) },
                navigationIcon = {
                    if (route != "home") {
                        IconButton(
                            onClick = { nav.popBackStack() },
                            modifier = Modifier.testTag("back_button")
                        ) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Wstecz") }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                tabs.forEach { t ->
                    NavigationBarItem(
                        modifier = Modifier.testTag("tab_${t.route}"),
                        selected = route == t.route,
                        onClick = {
                            if (route != t.route) nav.navigate(t.route) { launchSingleTop = true }
                        },
                        icon = { Icon(t.icon, contentDescription = t.label) },
                        label = { Text(t.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(nav, startDestination = "home", modifier = Modifier.padding(padding)) {
            composable("home") { HomeScreen { nav.navigate(it) } }
            composable("add") { AddPersonScreen(repo) }
            composable("list") { ListScreen(repo) }
            composable("delete") { DeleteScreen(repo) }
        }
    }
}