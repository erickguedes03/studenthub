package br.com.guedes.authentication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SucessoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sucesso)

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        val btnListar = findViewById<Button>(R.id.btnListar)

        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        btnListar.setOnClickListener {
            startActivity(Intent(this, ListaActivity::class.java))
            finish()
        }
    }
}
