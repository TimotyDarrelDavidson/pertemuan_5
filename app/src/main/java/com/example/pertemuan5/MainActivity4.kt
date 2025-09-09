package com.example.pertemuan5

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity4 : AppCompatActivity() {
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val intentPegawai = intent.getParcelableArrayListExtra<Pegawai>(
            dataPegawai,
            Pegawai::class.java
        )

        val isiText = "NIP : ${intentPegawai!![0].NIP.toString()}\n" +
                "Nama : ${intentPegawai!![0].Nama.toString()}\n" +
                "Dept : ${intentPegawai!![0].Dept.toString()}\n" +
                "NIP : ${intentPegawai?.get(1)?.NIP.toString()}\n" +
                "Nama : ${intentPegawai?.get(1)?.Nama.toString()}\n" +
                "Dept : ${intentPegawai?.get(1)?.Dept.toString()}\n"

        val _showDataPegawai = findViewById<TextView>(R.id.showDataPegawai)
        _showDataPegawai.text = isiText

        var _btnExplicit1 = findViewById<Button>(R.id.btnExplicit1)

        _btnExplicit1.setOnClickListener {
            val intent = Intent(
                this@MainActivity4,
                MainActivity::class.java
            )

            startActivity(intent)
        }
    }

    companion object {
        val dataPegawai = "Kirim data Pegawai"
    }
}