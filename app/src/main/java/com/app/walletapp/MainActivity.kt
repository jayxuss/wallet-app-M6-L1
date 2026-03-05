package com.app.walletapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import androidx.room.Room
import com.app.walletapp.adapter.TransactionAdapter
import com.app.walletapp.data.DollarTransaction
import com.app.walletapp.data.database.AppDatabase
import kotlinx.coroutines.Dispatchers

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var buyButton: Button
    private lateinit var sellButton: Button
    private lateinit var amountEditText: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TransactionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //Inicializar la base de datos
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "dollar_database"
        ).build()

        recyclerView = findViewById(R.id.recyclerTransactions)
        adapter = TransactionAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
        loadTransactions()

        buyButton = findViewById(R.id.buyButton)
        sellButton = findViewById(R.id.sellButton)
        amountEditText = findViewById(R.id.amountEditText)

        //Evento click botón comprar
        buyButton.setOnClickListener {
            saveTransaction("BUY")
        }

        //Evento click boton vender
        sellButton.setOnClickListener {
            saveTransaction("SELL")
        }
    }

    //Función para insertar transacción a la base de datos
    private fun saveTransaction(type: String) {
        val amountText = amountEditText.text.toString()

        if (amountText.isEmpty()) {
            Toast.makeText(this, "Ingresa un monto!", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountText.toDouble()
        val transaction = DollarTransaction(
            amount = amount,
            type = type,
            timestamp = System.currentTimeMillis()
        )
        lifecycleScope.launch(Dispatchers.IO) {
            db.dollarTransactionDao().insert(transaction)
            launch(Dispatchers.Main) {
                Toast.makeText(
                    this@MainActivity,
                    "Transacción realizada",
                    Toast.LENGTH_SHORT
                ).show()
                amountEditText.text.clear()
                loadTransactions()
            }
        }
    }

    //Función para cargar las transacciones a la vista
    private fun loadTransactions() {
        lifecycleScope.launch(Dispatchers.IO) {
            val transactions = db.dollarTransactionDao().getAllTransactions()
            launch(Dispatchers.Main) {
                adapter.updateData(transactions)
            }
        }
    }
}