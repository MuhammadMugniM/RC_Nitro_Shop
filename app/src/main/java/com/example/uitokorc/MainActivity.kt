package com.example.uitokorc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- GREETING ---
        val namaUser = intent.getStringExtra("EXTRA_NAMA") ?: ""
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)

        tvGreeting.text = if (namaUser.isNotEmpty()) {
            "Halo, Bro $namaUser!"
        } else {
            "Halo, Bro!"
        }

        val btnPlane = findViewById<Button>(R.id.btnPlane)
        val btnCar = findViewById<Button>(R.id.btnCar)
        val btnBoat = findViewById<Button>(R.id.btnBoat)
        val search = findViewById<EditText>(R.id.search)

        btnPlane.setOnClickListener {
            Toast.makeText(this, "Membuka RC Plane", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("EXTRA_KATEGORI", "RC Plane")
            startActivity(intent)
        }

        btnCar.setOnClickListener {
            Toast.makeText(this, "Membuka RC Car", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("EXTRA_KATEGORI", "RC Car")
            startActivity(intent)
        }

        btnBoat.setOnClickListener {
            Toast.makeText(this, "Membuka RC Boat", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("EXTRA_KATEGORI", "RC Boat")
            startActivity(intent)
        }


        search.setOnEditorActionListener { _, _, _ ->
            val keyword = search.text.toString()

            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("EXTRA_SEARCH", keyword)
            startActivity(intent)

            true
        }
    }
}