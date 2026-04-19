package com.example.uitokorc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val inputNama = findViewById<EditText>(R.id.inputNama)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)

        btnMasuk.setOnClickListener {
            val nama = inputNama.text.toString().trim()

            if (nama.isEmpty()) {
                inputNama.error = "Nama tidak boleh kosong!"
                inputNama.requestFocus()
            } else {
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("EXTRA_NAMA", nama)
                startActivity(intent)
            }
        }
    }
}