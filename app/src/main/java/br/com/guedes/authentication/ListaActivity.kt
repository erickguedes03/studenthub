package br.com.guedes.authentication

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class ListaActivity : AppCompatActivity() {

    private val firestore = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val txtLista = findViewById<TextView>(R.id.txtLista)

        firestore.collection("students")
            .get()
            .addOnSuccessListener { result ->
                val builder = StringBuilder()
                for (doc in result) {
                    val nome = doc.getString("nome")
                    val idade = doc.getLong("idade")
                    builder.append("👤 $nome - ${idade} anos\n")
                }
                txtLista.text = builder.toString()
            }
            .addOnFailureListener {
                txtLista.text = "Erro ao carregar estudantes."
            }
    }
}
