package com.example.pertemuan5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val data = intent.getStringExtra(dataTerima)
        var _showData = findViewById<TextView>(R.id.showData)
        _showData.text = data

        var _btnExplicit1 = findViewById<Button>(R.id.btnExplicit1)

        _btnExplicit1.setOnClickListener {
            val intent = Intent(
                this@MainActivity3,
                MainActivity::class.java
            )

            startActivity(intent)
        }
    }

    companion object {
        const val dataTerima = "extra_dataTerima"
    }
}