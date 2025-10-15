package br.com.guedes.authentication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "meubanco.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE IF NOT EXISTS pessoas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                idade INTEGER
            );
        """.trimIndent()
        db.execSQL(createTable)
        Log.d("DB", "Tabela 'pessoas' criada com sucesso!")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS pessoas")
        onCreate(db)
    }

    fun inserirPessoa(nome: String, idade: Int) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nome", nome)
            put("idade", idade)
        }
        db.insert("pessoas", null, values)
        Log.d("DB", "Pessoa inserida: $nome, idade $idade")
    }

    fun listarPessoas() {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM pessoas", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
                val idade = cursor.getInt(cursor.getColumnIndexOrThrow("idade"))
                Log.d("DB", "ID: $id | Nome: $nome | Idade: $idade")
            } while (cursor.moveToNext())
        } else {
            Log.d("DB", "Nenhum registro encontrado.")
        }

        cursor.close()
    }
}
