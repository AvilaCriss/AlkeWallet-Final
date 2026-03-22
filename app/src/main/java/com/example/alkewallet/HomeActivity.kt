package com.example.alkewallet

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ESTA LÍNEA ES CLAVE
        setContentView(R.layout.activity_home)
    }
}