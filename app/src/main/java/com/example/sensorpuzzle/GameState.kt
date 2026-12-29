package com.example.sensorpuzzle

enum class Challenge(val title: String) {
    FLIP("Переверни телефон"),
    SHAKE("Потряси"),
    DARK("Закрой датчик"),
    CHARGE("Заряди"),
    SHOUT("Крикни")
}

data class GameState(
    val challenge: Challenge = Challenge.FLIP,
    val progress: Float = 0f,
    val score: Int = 0,
    val isSolved: Boolean = false,
    val bestScore: Int = 0
)