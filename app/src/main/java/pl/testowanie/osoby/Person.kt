package pl.testowanie.osoby

data class Person(
    val id: Long = 0,
    val firstName: String,
    val lastName: String,
    val birthDate: String,   // dd.MM.yyyy
    val phone: String,
    val email: String,
    val address: String
)