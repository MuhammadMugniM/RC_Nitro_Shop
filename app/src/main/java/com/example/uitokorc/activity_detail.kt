package com.example.uitokorc

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class DetailActivity : AppCompatActivity() {

    // Data class untuk produk
    data class Produk(
        val nama: String,
        val harga: String,
        val rating: String,
        val headerColorHex: String,
        val badgeLabel: String,
        val spesifikasi: List<Pair<String, String>>,
        val deskripsi: String
    )

    // Database produk statis
    companion object {
        val katalog: Map<String, Produk> = mapOf(
            "RC Plane" to Produk(
                nama = "Volantex Ranger EX 2400",
                harga = "Rp 4.200.000",
                rating = "⭐ 4.8 (127 ulasan)",
                headerColorHex = "#1D4ED8",
                badgeLabel = "✈ RC PLANE",
                spesifikasi = listOf(
                    Pair("Wingspan", "2.400 mm"),
                    Pair("Panjang Badan", "1.615 mm"),
                    Pair("Berat Kosong", "580 gram"),
                    Pair("Motor", "Brushless 35A"),
                    Pair("ESC", "40A BEC"),
                    Pair("Baterai", "4S 5000mAh LiPo"),
                    Pair("Kecepatan Maks", "~120 km/h"),
                    Pair("Jangkauan", "1.500 meter"),
                    Pair("Sistem Radio", "6-Channel 2.4GHz"),
                    Pair("Material", "EPO Foam + Carbon")
                ),
                deskripsi = "Volantex Ranger EX 2400 adalah pesawat RC fixed-wing trainer premium yang " +
                        "dirancang untuk pilot menengah hingga mahir. Dengan wingspan mencapai 2.400mm, " +
                        "pesawat ini memberikan stabilitas terbang yang luar biasa bahkan dalam kondisi angin " +
                        "sedang. Ditenagai motor brushless 35A dengan ESC 40A, performa akselerasi terasa " +
                        "responsif dan torsi tinggi saat takeoff.\n\n" +
                        "Struktur badan terbuat dari bahan EPO Foam yang ringan namun tahan benturan, " +
                        "dikombinasikan dengan rangka carbon fiber di sayap untuk menambah kekakuan. " +
                        "Jangkauan sinyal radio 6-channel 2.4GHz mencapai 1.5km, memungkinkan manuver " +
                        "lanjutan seperti inverted flight, roll, dan loop dengan presisi tinggi.\n\n" +
                        "Cocok untuk sport flying, FPV racing (dengan tambahan kamera), maupun aerobatik ringan. " +
                        "Paket sudah termasuk pesawat ARF, motor, ESC, dan servo. Baterai dan remote " +
                        "dijual terpisah."
            ),
            "RC Car" to Produk(
                nama = "Traxxas Slash 4X4 Ultimate",
                harga = "Rp 6.800.000",
                rating = "⭐ 4.9 (214 ulasan)",
                headerColorHex = "#16A34A",
                badgeLabel = "🚗 RC CAR",
                spesifikasi = listOf(
                    Pair("Skala", "1:10"),
                    Pair("Drive System", "4WD Brushless"),
                    Pair("Motor", "Velineon 3500KV"),
                    Pair("ESC", "VXL-3S Waterproof"),
                    Pair("Kecepatan Maks", "> 100 km/h"),
                    Pair("Suspensi", "Independent 4-Wheel"),
                    Pair("Baterai", "2S / 3S LiPo"),
                    Pair("Waterproof", "Full Waterproof"),
                    Pair("Ground Clearance", "38 mm"),
                    Pair("Panjang Total", "567 mm")
                ),
                deskripsi = "Traxxas Slash 4X4 Ultimate adalah raja mobil RC short-course truck yang " +
                        "telah teruji di berbagai lintasan balap profesional. Sistem gerak 4WD dengan " +
                        "motor Velineon 3500KV mampu menghasilkan kecepatan gila-gilaan melampaui 100 km/h " +
                        "di lintasan lurus.\n\n" +
                        "ESC VXL-3S dengan teknologi waterproof membuat Slash 4X4 Ultimate tak takut " +
                        "basah—sempurna untuk balapan di lintasan becek, pasir basah, atau saat hujan. " +
                        "Suspensi independen 4-roda menyerap benturan dengan mulus sehingga mobil tetap " +
                        "stabil saat melayang di udara dan mendarat.\n\n" +
                        "Chassis low-CG (center of gravity) mengurangi risiko terguling saat cornering " +
                        "agresif. Bodi polycarb yang tangguh melindungi komponen internal. Tersedia dalam " +
                        "berbagai warna livery. Paket RTR (Ready to Run) — tinggal charge baterai dan " +
                        "langlang gas!"
            ),
            "RC Boat" to Produk(
                nama = "Aquacraft Revolt 30 Brushless",
                harga = "Rp 3.500.000",
                rating = "⭐ 4.7 (89 ulasan)",
                headerColorHex = "#0284C7",
                badgeLabel = "⛵ RC BOAT",
                spesifikasi = listOf(
                    Pair("Panjang", "762 mm"),
                    Pair("Lebar", "220 mm"),
                    Pair("Motor", "Brushless 2848"),
                    Pair("Kecepatan Maks", "~80 km/h"),
                    Pair("Baterai", "3S 2200mAh LiPo"),
                    Pair("ESC", "30A Waterproof"),
                    Pair("Sistem Radio", "2-Channel 2.4GHz"),
                    Pair("Waterproof", "Full IP67"),
                    Pair("Material Hull", "ABS Plastic"),
                    Pair("Berat", "820 gram")
                ),
                deskripsi = "Aquacraft Revolt 30 Brushless adalah kapal RC catamaran berperforma tinggi " +
                        "yang dirancang untuk kecepatan dan manuverabilitas di atas air. Dengan motor " +
                        "brushless 2848 dan ESC 30A waterproof, kapal ini merobek permukaan air dengan " +
                        "kecepatan hingga 80 km/h—sensasi balapan air yang sesungguhnya!\n\n" +
                        "Hull catamaran dari bahan ABS berkualitas tinggi memberikan stabilitas sempurna " +
                        "bahkan di perairan bergelombang. Desain self-righting memastikan kapal dapat kembali " +
                        "ke posisi normal secara otomatis jika terbalik—tidak perlu khawatir kehilangan " +
                        "kapal saat manuver ekstrem.\n\n" +
                        "Sistem radio 2-channel 2.4GHz dengan jangkauan 200m sudah lebih dari cukup " +
                        "untuk kolam, danau kecil, hingga sungai tenang. Paket RTR — baterai LiPo 3S " +
                        "dan charger sudah termasuk. Siap berlayar dalam 30 menit dari buka kotak!"
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Hubungkan semua view dari XML
        val tvNamaProduk    = findViewById<TextView>(R.id.tvNamaProduk)
        val tvHarga         = findViewById<TextView>(R.id.tvHarga)
        val tvRating        = findViewById<TextView>(R.id.tvRating)
        val tvDeskripsi     = findViewById<TextView>(R.id.tvDeskripsi)
        val tvBadge         = findViewById<TextView>(R.id.tvBadgeKategori)
        val tableSpek       = findViewById<TableLayout>(R.id.tableSpek)
        val headerArea      = findViewById<android.view.View>(R.id.headerArea)
        val btnBack         = findViewById<MaterialCardView>(R.id.btnBack)
        val btnBeli         = findViewById<android.widget.Button>(R.id.btnBeli)
        val imgProduk       = findViewById<ImageView>(R.id.imgProduk)

        // Ambil data dari Intent
        val kategori = intent.getStringExtra("EXTRA_KATEGORI")
        val search   = intent.getStringExtra("EXTRA_SEARCH")

        // Ganti foto secara dinamis berdasarkan kategori
        when (kategori) {
            "RC Plane" -> imgProduk.setImageResource(R.drawable.foto_plane)
            "RC Car"   -> imgProduk.setImageResource(R.drawable.foto_car)
            "RC Boat"  -> imgProduk.setImageResource(R.drawable.foto_boat)
        }

        // Cari data produk di dalam database statis
        val produk: Produk? = when {
            !kategori.isNullOrEmpty() -> katalog[kategori]
            !search.isNullOrEmpty()   -> cariProduk(search)
            else                      -> null
        }

        if (produk != null) {
            // Isi teks dan warna
            tvNamaProduk.text = produk.nama
            tvHarga.text      = produk.harga
            tvRating.text     = produk.rating
            tvDeskripsi.text  = produk.deskripsi
            tvBadge.text      = produk.badgeLabel
            headerArea.setBackgroundColor(Color.parseColor(produk.headerColorHex))

            // Isi tabel spesifikasi secara dinamis
            tableSpek.removeAllViews()
            produk.spesifikasi.forEachIndexed { index, (label, value) ->
                val row = TableRow(this)
                row.layoutParams = TableRow.LayoutParams(
                    TableRow.LayoutParams.MATCH_PARENT,
                    TableRow.LayoutParams.WRAP_CONTENT
                )

                // Background baris selang-seling
                row.setBackgroundColor(
                    if (index % 2 == 0) Color.parseColor("#0A1525")
                    else Color.TRANSPARENT
                )
                row.setPadding(0, 0, 0, 0)

                // Label kiri
                val tvLabel = TextView(this).apply {
                    text = label
                    textSize = 13f
                    setTextColor(Color.parseColor("#9CA3AF"))
                    setPadding(0, 14, 16, 14)
                    layoutParams = TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f)
                }

                // Value kanan
                val tvValue = TextView(this).apply {
                    text = value
                    textSize = 13f
                    setTextColor(Color.parseColor("#F9FAFB"))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    setPadding(0, 14, 0, 14)
                    gravity = Gravity.END
                    layoutParams = TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f)
                }

                row.addView(tvLabel)
                row.addView(tvValue)
                tableSpek.addView(row)
            }

        } else {
            // Kondisi jika produk tidak ditemukan
            tvNamaProduk.text = if (!search.isNullOrEmpty()) "Hasil: \"$search\"" else "Produk Tidak Ditemukan"
            tvHarga.text      = "-"
            tvRating.text     = "⭐ -"
            tvDeskripsi.text  = if (!search.isNullOrEmpty())
                "Maaf, produk dengan kata kunci \"$search\" belum tersedia di toko kami. " +
                        "Silakan coba kata kunci lain atau pilih kategori di halaman utama."
            else
                "Produk tidak ditemukan."
            tvBadge.text      = "🔍 SEARCH"
            headerArea.setBackgroundColor(Color.parseColor("#1C2E46"))
        }

        // Tombol Kembali
        btnBack.setOnClickListener {
            finish()
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
        }

        // Tombol Beli
        btnBeli.setOnClickListener {
            Toast.makeText(
                this,
                "🛒 ${produk?.nama ?: "Produk"} ditambahkan ke keranjang!",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // Fungsi pencarian
    private fun cariProduk(keyword: String): Produk? {
        val kw = keyword.lowercase()
        return katalog.values.firstOrNull { produk ->
            produk.nama.lowercase().contains(kw) ||
                    produk.badgeLabel.lowercase().contains(kw) ||
                    produk.deskripsi.lowercase().contains(kw) ||
                    produk.spesifikasi.any { it.second.lowercase().contains(kw) }
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}