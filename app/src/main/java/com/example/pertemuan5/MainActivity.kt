package com.example.pertemuan5

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    /*lateinit var _varCoba : String

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Dahlah","onDestroy berjalan")
        Log.d("Dahlah",_varCoba)
    }

    override fun onStop() {
        super.onStop()
        Log.d("MasaAppGue","onStop berjalan")
    }

    override fun onPause() {
        super.onPause()
        Log.d("IyeAppLu","onPause berjalan")
    }

    override fun onResume() {
        super.onResume()
        Log.d("AppGue?","onResume berjalan")
    }

    override fun onStart() {
        super.onStart()
        Log.d("AppSaya", "onStart jalan")
    }*/

    // Activitas terakhir
    private lateinit var _returnHasil : TextView
    private val resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
            result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            val selectedItem = result.data?.getStringExtra(
                MainActivity5.SelectedItem
            )
            _returnHasil.text = selectedItem
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Move Page
        var _btnExplicit1 = findViewById<Button>(R.id.btnExplicit1)

        _btnExplicit1.setOnClickListener {
            val intent = Intent(
                this@MainActivity,
                MainActivity2::class.java
            )

            startActivity(intent)
        }

        // Kirim Data
        var _dataKirim = findViewById<EditText>(R.id.dataKirim)
        var _btnExplicit2 = findViewById<Button>(R.id.btnExplicit2)

        _btnExplicit2.setOnClickListener {
            val intentWithData = Intent(
                this@MainActivity,
                MainActivity3::class.java
            ).apply {
                putExtra(MainActivity3.dataTerima, _dataKirim.text.toString())
            }
            startActivity(intentWithData)
        }

        // Kirim object
        val isiPegawai : ArrayList<Pegawai> = arrayListOf()

        isiPegawai.add(Pegawai(1,"Joice","Informatika"))
        isiPegawai.add(Pegawai(2,"Darrel","Informatika"))


        var _btnExplicit3 = findViewById<Button>(R.id.btnExplicit3)

        _btnExplicit3.setOnClickListener {
            val intentWithData = Intent(
                this@MainActivity,
                MainActivity4::class.java
            ).apply {
                putExtra(MainActivity4.dataPegawai, isiPegawai)
            }
            startActivity(intentWithData)
        }

        //
        _returnHasil = findViewById(R.id.returnHasil)

        var _btnExplicit4 = findViewById<Button>(R.id.btnExplicit4)
        _btnExplicit4.setOnClickListener {
            val intentWithResult = Intent(
                this@MainActivity,
                MainActivity5::class.java
            )

            resultLauncher.launch(intentWithResult)
        }
    }
}