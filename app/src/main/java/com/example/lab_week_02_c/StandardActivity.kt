package com.example.lab_week_02_c

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.util.Log
import android.widget.Button
import android.content.Intent

class StandardActivity : AppCompatActivity() {
    companion object {
        private const val DEBUG = "DEBUG"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_standard)

        Log.d(DEBUG, "onCreate")

        findViewById<Button>(R.id.button_standard).setOnClickListener {
            // Tekan tombol -> selalu buat instance baru dari StandardActivity
            startActivity(
                Intent(this, StandardActivity::class.java)
            )
        }
    }
}
