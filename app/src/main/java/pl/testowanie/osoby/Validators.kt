package pl.testowanie.osoby

import android.util.Patterns
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle

object Validators {
    private val dateFmt: DateTimeFormatter =
        DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT)

    fun name(value: String, label: String): String? = when {
        value.isBlank() -> "$label jest wymagane"
        value.trim().length < 2 -> "$label jest za krótkie"
        value.trim().length > 50 -> "$label jest za długie (max 50)"
        !value.trim().all { it.isLetter() || it == ' ' || it == '-' || it == '\'' } ->
            "$label może zawierać tylko litery"
        else -> null
    }

    fun birthDate(value: String, today: LocalDate = LocalDate.now()): String? {
        if (value.isBlank()) return "Data urodzenia jest wymagana"
        return try {
            val d = LocalDate.parse(value.trim(), dateFmt)
            when {
                d.isAfter(today) -> "Data urodzenia nie może być z przyszłości"
                d.isBefore(today.minusYears(150)) -> "Nieprawidłowa data urodzenia"
                else -> null
            }
        } catch (e: DateTimeParseException) {
            "Użyj formatu dd.MM.rrrr (np. 25.03.1999)"
        }
    }

    fun phone(value: String): String? {
        if (value.isBlank()) return "Numer telefonu jest wymagany"
        val digits = value.replace(Regex("[\\s-]"), "").removePrefix("+48")
        return if (digits.matches(Regex("\\d{9}"))) null
        else "Numer telefonu musi mieć 9 cyfr (opcjonalnie +48)"
    }

    fun email(value: String): String? = when {
        value.isBlank() -> "E-mail jest wymagany"
        !Patterns.EMAIL_ADDRESS.matcher(value.trim()).matches() -> "Nieprawidłowy adres e-mail"
        else -> null
    }

    fun address(value: String): String? = when {
        value.isBlank() -> "Adres jest wymagany"
        value.trim().length < 5 -> "Adres jest za krótki"
        value.trim().length > 150 -> "Adres jest za długi (max 150)"
        else -> null
    }
}