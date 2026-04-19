package com.example.alkewallet

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import java.text.NumberFormat
import java.util.Locale

class HomeActivity : AppCompatActivity() {

    private lateinit var walletViewModel: WalletViewModel
    private lateinit var txtBalance: TextView
    private var currentBalance: Double = 1250000.0 // Saldo inicial base

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 1. Inicializar componentes
        txtBalance = findViewById(R.id.txt_balance)
        val btnQuickDeposit = findViewById<Button>(R.id.btn_quick_deposit)

        // 2. Configurar el ViewModel
        walletViewModel = ViewModelProvider(this).get(WalletViewModel::class.java)

        // 3. Función para mostrar el saldo formateado
        fun updateBalanceDisplay(amount: Double) {
            val format = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
            // Forzamos el tipo Double para evitar la ambigüedad del error
            val formattedText = format.format(amount as Double)
            txtBalance.text = formattedText
        }

        // Mostramos el saldo inicial apenas abre
        updateBalanceDisplay(currentBalance)

        // 4. Configurar el botón verde
        btnQuickDeposit.setOnClickListener {
            try {
                // Registramos en la base de datos
                walletViewModel.addTransaction(100.0, "Bono Rápido", "Ingreso")

                // Actualizamos la variable local y la pantalla de inmediato
                currentBalance += 100.0
                updateBalanceDisplay(currentBalance)

                Toast.makeText(this, "¡Bono de $100 aplicado!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this, "Error al procesar: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}