package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MnemDao {
    @Query("SELECT * FROM memories ORDER BY timestamp DESC")
    fun getAllMnems(): Flow<List<Mnem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMnem(mnem: Mnem)

    @Query("DELETE FROM memories WHERE id = :id")
    suspend fun deleteMnemById(id: Int)
}

@Dao
interface ContextStateDao {
    @Query("SELECT * FROM context_states ORDER BY timestamp DESC")
    fun getAllContexts(): Flow<List<ContextState>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContext(context: ContextState)
}
