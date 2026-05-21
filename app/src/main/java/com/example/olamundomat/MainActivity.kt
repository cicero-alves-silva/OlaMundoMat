package com.example.olamundomat

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonOk: Button = findViewById(R.id.btOk)
        buttonOk.setOnClickListener { view ->
            val editTextNome: EditText = findViewById(R.id.etNome)
            val textViewResultado: TextView = findViewById(R.id.tvResultado)
            val nome = editTextNome.text.toString()
            textViewResultado.text = "Bem-vindo(a) $nome"
        }
    }
}