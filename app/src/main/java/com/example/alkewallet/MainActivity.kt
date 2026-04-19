package com.example.alkewallet

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    private lateinit var walletViewModel: WalletViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicializamos el ViewModel
        walletViewModel = ViewModelProvider(this).get(WalletViewModel::class.java)

        // IMPORTANTE: El ID debe ser btnReceiveMoney para que coincida con tu XML
        val botonRecibir = findViewById<Button>(R.id.btnReceiveMoney)

        botonRecibir.setOnClickListener {
            // Ejecutamos la transacción en la base de datos
            walletViewModel.addTransaction(100.0, "Depósito de prueba", "Ingreso")

            // Mostramos el mensaje de éxito
            Toast.makeText(this, "¡Has recibido $100 con éxito!", Toast.LENGTH_SHORT).show()
        }

        // Configuración para que la app use toda la pantalla (Edge-to-Edge)
        val mainView = findViewById<android.view.View>(R.id.main)
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}