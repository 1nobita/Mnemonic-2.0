package com.example

import android.app.Application
import androidx.room.Room
import com.example.data.AppDatabase
import com.example.data.AppRepository

class MnemonicApplication : Application() {
    val database by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "mnemonic_database"
        ).build()
    }
    val repository by lazy { AppRepository(database.mnemDao(), database.contextStateDao()) }
}
