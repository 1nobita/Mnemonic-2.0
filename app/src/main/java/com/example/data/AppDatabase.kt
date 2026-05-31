package com.example.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Mnem::class, ContextState::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun mnemDao(): MnemDao
    abstract fun contextStateDao(): ContextStateDao
}
