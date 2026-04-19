package com.example.uitokorc

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvJudul = findViewById<TextView>(R.id.tvJudul)

        val kategori = intent.getStringExtra("EXTRA_KATEGORI")
        val search = intent.getStringExtra("EXTRA_SEARCH")

        when {
            !kategori.isNullOrEmpty() -> {
                tvJudul.text = " - $kategori -"
            }

            !search.isNullOrEmpty() -> {
                tvJudul.text = "🔍 Hasil: $search"
            }

            else -> {
                tvJudul.text = "Tidak ada data"
            }
        }
    }
}