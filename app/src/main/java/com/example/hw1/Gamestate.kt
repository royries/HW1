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
    val lives: Int,
    val score: Int,
    val playerCol: Int,
    val obstacles: List<Obstacle>,
    val cheeses: List<GameObject>,
    val event: GameEvent
)

