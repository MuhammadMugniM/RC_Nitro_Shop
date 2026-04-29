package com.example.uitokorc

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- GREETING ---
        val namaUser    = intent.getStringExtra("EXTRA_NAMA") ?: ""
        val tvGreeting  = findViewById<TextView>(R.id.tvGreeting)

        tvGreeting.text = if (namaUser.isNotEmpty()) {
            "Halo, $namaUser! 👋"
        } else {
            "Halo, Bro! 👋"
        }

        // --- VIEWS ---
        val btnPlane    = findViewById<MaterialCardView>(R.id.btnPlane)
        val btnCar      = findViewById<MaterialCardView>(R.id.btnCar)
        val btnBoat     = findViewById<MaterialCardView>(R.id.btnBoat)
        val btnProfile  = findViewById<MaterialCardView>(R.id.btnProfile)
        val search      = findViewById<EditText>(R.id.search)

        // --- ANIMASI MASUK (slide dari bawah) ---
        val cards = listOf(btnPlane, btnCar, btnBoat)
        cards.forEachIndexed { index, card ->
            card.alpha = 0f
            card.translationY = 80f
            card.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(450)
                .setStartDelay((index * 100 + 200).toLong())
                .start()
        }

        // --- CLICK LISTENERS ---
        btnPlane.setOnClickListener {
            navigateToDetail("RC Plane")
        }

        btnCar.setOnClickListener {
            navigateToDetail("RC Car")
        }

        btnBoat.setOnClickListener {
            navigateToDetail("RC Boat")
        }

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("EXTRA_NAMA", namaUser)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }

        // --- SEARCH ---
        search.setOnEditorActionListener { view, actionId, event ->
            val isEnterKey = event != null && event.keyCode == KeyEvent.KEYCODE_ENTER
            if (isEnterKey || actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH) {
                Toast.makeText(this, "Tunggu update selanjutnya \uD83E\uDEE1", Toast.LENGTH_SHORT).show()
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(view.windowToken, 0)
                search.text.clear()
                true
            } else {
                false
            }
        }
    }

    private fun navigateToDetail(kategori: String) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("EXTRA_KATEGORI", kategori)
        startActivity(intent)
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
    }
}