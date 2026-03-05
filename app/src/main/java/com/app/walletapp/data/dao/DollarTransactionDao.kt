package com.app.walletapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.app.walletapp.data.DollarTransaction

@Dao
interface DollarTransactionDao {

    //Inserta una transacción (COMPRA o VENTA)
    @Insert
    suspend fun insert(transaction: DollarTransaction)

    //Devuelve todas las transacciones
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    suspend fun getAllTransactions(): List<DollarTransaction>
}