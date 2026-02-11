package com.example.mobile_tugas1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val switchMode = findViewById<Switch>(R.id.sw_mode)
        val etNama = findViewById<EditText>(R.id.et_nama)
        val btnSapa = findViewById<Button>(R.id.btn_sapa)
        val output = findViewById<TextView>(R.id.output)

        btnSapa.setOnClickListener {
            val namaUser = etNama.text.toString()
                val pesan = "Hello, $namaUser!"
                output.text = pesan
            }
        switchMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Aktifkan Dark Mode
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                Toast.makeText(this, "Mode Gelap Aktif", Toast.LENGTH_SHORT).show()
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                Toast.makeText(this, "Mode Terang Aktif", Toast.LENGTH_SHORT).show()
            }
        }
    }
}