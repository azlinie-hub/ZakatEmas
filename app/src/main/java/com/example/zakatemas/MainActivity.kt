package com.example.zakatemas

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.view.Menu
import android.view.MenuItem
import androidx.core.view.WindowCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById(R.id.toolbar))
        window.statusBarColor = android.graphics.Color.parseColor("#1B5E20")
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val rgType = findViewById<RadioGroup>(R.id.rgType)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvTotalValue = findViewById<TextView>(R.id.tvTotalValue)
        val tvZakatValue = findViewById<TextView>(R.id.tvZakatValue)
        val tvTotalZakat = findViewById<TextView>(R.id.tvTotalZakat)

        btnCalculate.setOnClickListener {
            val weightStr = etWeight.text.toString()
            val priceStr = etPrice.text.toString()
            val typeSelected = rgType.checkedRadioButtonId

            if (weightStr.isEmpty()) {
                etWeight.error = "Please enter gold weight"
                return@setOnClickListener
            }
            if (priceStr.isEmpty()) {
                etPrice.error = "Please enter gold price"
                return@setOnClickListener
            }
            if (typeSelected == -1) {
                Toast.makeText(this, "Please select gold type", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val weight = weightStr.toDouble()
            val price = priceStr.toDouble()
            val nisab = if (typeSelected == R.id.rbKeep) 85.0 else 200.0

            val totalValue = weight * price
            val weightMinusNisab = weight - nisab
            val zakatValue = if (weightMinusNisab > 0) weightMinusNisab * price else 0.0
            val totalZakat = zakatValue * 0.025

            tvTotalValue.text = "Total Gold Value: RM %.2f".format(totalValue)
            tvZakatValue.text = "Zakat-Eligible Value: RM %.2f".format(zakatValue)
            tvTotalZakat.text = "Total Zakat: RM %.2f".format(totalZakat)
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
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Try the Zakat Gold app: https://github.com/azlinie-hub/ZakatEmas")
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