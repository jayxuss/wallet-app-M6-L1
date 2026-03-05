package com.app.walletapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.walletapp.data.DollarTransaction
import com.app.walletapp.data.dao.DollarTransactionDao

@Database(entities = [DollarTransaction::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun dollarTransactionDao(): DollarTransactionDao
}