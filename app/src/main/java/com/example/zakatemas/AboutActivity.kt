package com.example.zakatemas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val tvWebsite = findViewById<TextView>(R.id.tvWebsite)

        tvWebsite.setOnClickListener {
            val url = "https://github.com/yourusername/zakatemas" // TUKAR ikut GitHub korang
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}