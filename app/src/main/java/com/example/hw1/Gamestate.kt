package com.example.hw1

data class Obstacle(
    var row: Int,
    val col: Int
)

enum class GameEvent {
    NONE,
    CRASH,
    GAME_OVER
}

data class GameState(
    val obstacles: List<Obstacle>,
    val playerCol: Int,
    val lives: Int,
    val event: GameEvent
)
