package com.example.uitokorc

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val logoWelcome = findViewById<ImageView>(R.id.logoWelcome)
        val inputNama   = findViewById<EditText>(R.id.inputNama)
        val btnMasuk    = findViewById<Button>(R.id.btnMasuk)

        // Animasi Fade-In logo
        logoWelcome.alpha = 0f
        logoWelcome.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(900)
            .setStartDelay(350)
            .start()

        btnMasuk.setOnClickListener {
            val nama = inputNama.text.toString().trim()

            if (nama.isEmpty()) {
                inputNama.error = "Nama tidak boleh kosong!"
                inputNama.requestFocus()
            } else {
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("EXTRA_NAMA", nama)
                startActivity(intent)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            }
        }
    }
}
