package br.com.guedes.authentication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class CadastroActivity : AppCompatActivity() {

    private val firestore = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val edtNome = findViewById<EditText>(R.id.edtNome)
        val edtIdade = findViewById<EditText>(R.id.edtIdade)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        btnSalvar.setOnClickListener {
            val nome = edtNome.text.toString()
            val idade = edtIdade.text.toString().toIntOrNull()

            if (nome.isEmpty() || idade == null) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dbLocal = DatabaseHelper(this)
            dbLocal.inserirPessoa(nome, idade)

            val estudante = hashMapOf("nome" to nome, "idade" to idade)
            firestore.collection("students")
                .add(estudante)
                .addOnSuccessListener {
                    startActivity(Intent(this, SucessoActivity::class.java))
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Erro ao salvar no Firestore", Toast.LENGTH_SHORT).show()
                }
        }
    }
}
