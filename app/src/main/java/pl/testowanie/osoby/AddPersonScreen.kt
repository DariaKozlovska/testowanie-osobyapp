package pl.testowanie.osoby

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun AddPersonScreen(repo: PersonRepository) {
    var first by remember { mutableStateOf("") }
    var last by remember { mutableStateOf("") }
    var birth by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var errors by remember { mutableStateOf<Map<String, String?>>(emptyMap()) }
    var info by remember { mutableStateOf<String?>(null) }

    @Composable
    fun Field(
        key: String, label: String, value: String, onChange: (String) -> Unit,
        keyboard: KeyboardType = KeyboardType.Text
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = { onChange(it); info = null },
            label = { Text(label) },
            isError = errors[key] != null,
            supportingText = { errors[key]?.let { Text(it) } },
            keyboardOptions = KeyboardOptions(keyboardType = keyboard),
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("field_$key")
        )
    }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Field("first", "Imię", first, { first = it })
        Field("last", "Nazwisko", last, { last = it })
        Field("birth", "Data urodzenia (dd.MM.rrrr)", birth, { birth = it }, KeyboardType.Number)
        Field("phone", "Numer telefonu", phone, { phone = it }, KeyboardType.Phone)
        Field("email", "E-mail", email, { email = it }, KeyboardType.Email)
        Field("address", "Adres", address, { address = it })

        Button(
            modifier = Modifier.fillMaxWidth().testTag("btn_save"),
            onClick = {
                val e = mapOf(
                    "first" to Validators.name(first, "Imię"),
                    "last" to Validators.name(last, "Nazwisko"),
                    "birth" to Validators.birthDate(birth),
                    "phone" to Validators.phone(phone),
                    "email" to Validators.email(email),
                    "address" to Validators.address(address)
                ).toMutableMap()
                if (e["email"] == null && repo.exists(email.trim())) {
                    e["email"] = "Osoba z takim e-mailem już istnieje"
                }
                errors = e
                if (e.values.all { it == null }) {
                    repo.insert(
                        Person(
                            firstName = first.trim(), lastName = last.trim(),
                            birthDate = birth.trim(), phone = phone.trim(),
                            email = email.trim(), address = address.trim()
                        )
                    )
                    first = ""; last = ""; birth = ""; phone = ""; email = ""; address = ""
                    info = "Osoba została zapisana"
                } else info = null
            }
        ) { Text("Zapisz") }

        info?.let {
            Text(it, color = MaterialTheme.colorScheme.primary, modifier = Modifier.testTag("info_saved"))
        }
    }
}