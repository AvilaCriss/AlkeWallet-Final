package com.example.alkewallet

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Buscamos el botón por el ID que pusiste en el XML
        val btnLogin = findViewById<Button>(R.id.btn_login_final)

        // 2. Programamos la acción del clic
        btnLogin.setOnClickListener {
            // 3. Le decimos que viaje a la HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}