package com.example.sensorpuzzle.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordDao {
    @Insert
    suspend fun insert(record: RecordEntity)

    @Query("SELECT * FROM records ORDER BY score DESC")
    fun getAll(): Flow<List<RecordEntity>>

    @Query("SELECT MAX(score) FROM records")
    suspend fun getBestScore(): Int?
}