package com.example.zakatemas

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.view.Menu
import android.view.MenuItem
import android.view.Window
import androidx.core.view.WindowCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById(R.id.toolbar))
        window.statusBarColor = android.graphics.Color.parseColor("#1B5E20")
        window.statusBarColor = android.graphics.Color.parseColor("#1B5E20")
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        val etBerat = findViewById<EditText>(R.id.etBerat)
        val etHarga = findViewById<EditText>(R.id.etHarga)
        val rgJenis = findViewById<RadioGroup>(R.id.rgJenis)
        val btnKira = findViewById<Button>(R.id.btnKira)
        val tvJumlahNilai = findViewById<TextView>(R.id.tvJumlahNilai)
        val tvNilaiZakat = findViewById<TextView>(R.id.tvNilaiZakat)
        val tvJumlahZakat = findViewById<TextView>(R.id.tvJumlahZakat)

        btnKira.setOnClickListener {
            val beratStr = etBerat.text.toString()
            val hargaStr = etHarga.text.toString()
            val jenisSelected = rgJenis.checkedRadioButtonId

            // Validation
            if (beratStr.isEmpty()) {
                etBerat.error = "Sila masukkan berat emas"
                return@setOnClickListener
            }
            if (hargaStr.isEmpty()) {
                etHarga.error = "Sila masukkan harga emas"
                return@setOnClickListener
            }
            if (jenisSelected == -1) {
                Toast.makeText(this, "Sila pilih jenis emas", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val berat = beratStr.toDouble()
            val harga = hargaStr.toDouble()
            val uruf = if (jenisSelected == R.id.rbKeep) 85.0 else 200.0

            // Pengiraan
            val jumlahNilai = berat * harga
            val beratTolakUruf = berat - uruf
            val nilaiZakat = if (beratTolakUruf > 0) beratTolakUruf * harga else 0.0
            val jumlahZakat = nilaiZakat * 0.025

            // Papar output
            tvJumlahNilai.text = "Jumlah Nilai Emas: RM %.2f".format(jumlahNilai)
            tvNilaiZakat.text = "Nilai Emas Kena Zakat: RM %.2f".format(nilaiZakat)
            tvJumlahZakat.text = "Jumlah Zakat: RM %.2f".format(jumlahZakat)
        }
    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_share -> {
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.type = "text/plain"
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Cuba app Zakat Emas: https://github.com/yourusername/zakatemas")
                startActivity(Intent.createChooser(shareIntent, "Share via"))
                true
            }
            R.id.action_about -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}