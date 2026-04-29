package com.example.uitokorc

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // ============================================================
        // DATA IDENTITAS
        // ============================================================
        val namaDeveloper  = "Muhammad Mugni Mahbub"
        val nimDeveloper   = "NIM: 24552011240"
        val prodiDeveloper = "Teknik Informatika — Universitas Teknologi Bandung"
        val emailDeveloper = "mugnimahbub123@gmail.com"
        val igDeveloper    = "@mugnimhb._"
        val githubDev      = "github.com/MuhammadMugniM"
        // ============================================================

        val tvNamaDev       = findViewById<TextView>(R.id.tvNamaDev)
        val tvNimDev        = findViewById<TextView>(R.id.tvNimDev)
        val tvProdiDev      = findViewById<TextView>(R.id.tvProdiDev)
        val tvEmail         = findViewById<TextView>(R.id.tvEmail)
        val tvInstagram     = findViewById<TextView>(R.id.tvInstagram)
        val tvGithub        = findViewById<TextView>(R.id.tvGithub)

        val btnBack         = findViewById<ImageButton>(R.id.btnBack)
        val btnBackDash     = findViewById<Button>(R.id.btnBackToDashboard)

        tvNamaDev.text   = namaDeveloper
        tvNimDev.text    = nimDeveloper
        tvProdiDev.text  = prodiDeveloper
        tvEmail.text     = emailDeveloper
        tvInstagram.text = igDeveloper
        tvGithub.text    = githubDev

        // Animasi fade-in konten
        val root = window.decorView.rootView
        root.alpha = 0f
        root.animate().alpha(1f).setDuration(400).start()

        // Tombol kembali (header pojok atas)
        btnBack.setOnClickListener {
            finish()
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
        }

        // Tombol kembali ke dashboard (oranye bawah)
        btnBackDash.setOnClickListener {
            finish()
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}