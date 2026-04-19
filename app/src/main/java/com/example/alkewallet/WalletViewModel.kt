package com.example.alkewallet

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers

// Esta clase es el "Cocinero" que prepara los datos para la pantalla
class WalletViewModel(application: Application) : AndroidViewModel(application) {

    // 1. Aquí conectamos con el archivo AppDatabase que creaste antes
    private val database = AppDatabase.getDatabase(application)

    // 2. Aquí llamamos a la función "transactionDao" (¡Ya no dirá que no se usa!)
    private val transactionDao = database.transactionDao()

    // 3. Función para guardar una transacción (Enviar o Recibir dinero)
    fun addTransaction(monto: Double, descripcion: String, tipo: String) {
        // Usamos viewModelScope para que la app no se bloquee mientras guarda datos
        viewModelScope.launch(Dispatchers.IO) {
            val nuevaTransaccion = TransactionEntity(
                amount = monto,
                date = "19/04/2026", // Fecha actual (ejemplo)
                description = descripcion,
                type = tipo
            )
            transactionDao.insertTransaction(nuevaTransaccion)
        }
    }
}