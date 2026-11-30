package com.example.callapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CallDao {
    @Insert
    suspend fun insertCall(call: Call)

    @Query("SELECT * FROM calls ORDER BY dateTime DESC")
    fun getAllCalls(): Flow<List<Call>>

    @Query("SELECT COUNT(*) FROM calls")
    suspend fun countCalls(): Int
}