package com.example.sensorpuzzle

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.sensorpuzzle.data.AppDatabase
import com.example.sensorpuzzle.data.GameRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = GameRepository(AppDatabase.get(app).recordDao())

    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state

    init {
        viewModelScope.launch {
            _state.update { it.copy(bestScore = repository.getBestScore()) }
        }
    }

    fun setProgress(value: Float) {
        _state.update { it.copy(progress = value.coerceIn(0f, 1f)) }
    }

    fun solve() {
        val current = _state.value
        if (current.isSolved) return
        val newScore = current.score + 1
        _state.update { it.copy(isSolved = true, score = newScore) }

        viewModelScope.launch {
            repository.insert(newScore, "2026-12-01")
            delay(1500)
            nextChallenge()
        }
    }

    private fun nextChallenge() {
        _state.update { s ->
            val next = Challenge.values()[(s.challenge.ordinal + 1) % Challenge.values().size]
            s.copy(challenge = next, progress = 0f, isSolved = false)
        }
    }
}