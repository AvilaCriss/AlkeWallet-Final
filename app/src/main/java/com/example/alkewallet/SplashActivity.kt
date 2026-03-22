package com.example.alkewallet

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Retraso de 3 segundos
        Handler(Looper.getMainLooper()).postDelayed({
            // CAMBIO AQUÍ: Ahora vamos a LoginSignupActivity en lugar de MainActivity
            val intent = Intent(this, LoginSignupActivity::class.java)
            startActivity(intent)
            finish()
        }, 3000)
    }
}