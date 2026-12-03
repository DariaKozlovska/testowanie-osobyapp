package pl.testowanie.osoby

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class PersonRepository(context: Context) :
    SQLiteOpenHelper(context, "osoby.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """CREATE TABLE people (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                first_name TEXT NOT NULL,
                last_name TEXT NOT NULL,
                birth_date TEXT NOT NULL,
                phone TEXT NOT NULL,
                email TEXT NOT NULL,
                address TEXT NOT NULL
            )"""
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS people")
        onCreate(db)
    }

    fun insert(p: Person): Long {
        val v = ContentValues().apply {
            put("first_name", p.firstName)
            put("last_name", p.lastName)
            put("birth_date", p.birthDate)
            put("phone", p.phone)
            put("email", p.email)
            put("address", p.address)
        }
        return writableDatabase.insert("people", null, v)
    }

    fun getAll(): List<Person> {
        val list = mutableListOf<Person>()
        readableDatabase.rawQuery(
            "SELECT id, first_name, last_name, birth_date, phone, email, address " +
                    "FROM people ORDER BY last_name COLLATE NOCASE, first_name COLLATE NOCASE", null
        ).use { c ->
            while (c.moveToNext()) {
                list += Person(
                    c.getLong(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5), c.getString(6)
                )
            }
        }
        return list
    }

    fun delete(id: Long): Boolean =
        writableDatabase.delete("people", "id = ?", arrayOf(id.toString())) > 0

    fun exists(email: String): Boolean =
        readableDatabase.rawQuery(
            "SELECT 1 FROM people WHERE LOWER(email) = LOWER(?)", arrayOf(email)
        ).use { it.moveToFirst() }
}