package com.example.sensorpuzzle.data

import kotlinx.coroutines.flow.Flow

class GameRepository(private val dao: RecordDao) {
    suspend fun insert(score: Int, date: String) =
        dao.insert(RecordEntity(score = score, date = date))

    fun getAll(): Flow<List<RecordEntity>> = dao.getAll()

    suspend fun getBestScore(): Int = dao.getBestScore() ?: 0
}