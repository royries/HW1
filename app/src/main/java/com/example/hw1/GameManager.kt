package com.example.hw1

import java.util.Random

class GameManager {

    companion object {
        const val ROWS = 6
        const val COLS = 5
        private const val START_LIVES = 3
        private const val MAX_OBSTACLES = 4
        private const val MAX_CHEESES = 2
    }

    private var playerCol = COLS / 2
    private var lives = START_LIVES
    private var score = 0

    private val obstacles = mutableListOf<Obstacle>()
    private val cheeses = mutableListOf<GameObject>()
    private val random = Random()

    fun resetGame(): GameState {
        playerCol = COLS / 2
        lives = START_LIVES
        score = 0
        obstacles.clear()
        cheeses.clear()

        repeat(2) { spawnObstacle() }
        repeat(1) { spawnCheese() }

        return buildState(GameEvent.NONE)
    }

    fun movePlayerLeft(): GameState {
        if (playerCol > 0) playerCol--
        return buildState(GameEvent.NONE)
    }

    fun movePlayerRight(): GameState {
        if (playerCol < COLS - 1) playerCol++
        return buildState(GameEvent.NONE)
    }

    fun tick(): GameState {

        score += 1

        // move obstacles
        obstacles.forEach { it.row++ }
        obstacles.removeAll { it.row >= ROWS }

        // move cheeses
        cheeses.forEach { it.row++ }
        cheeses.removeAll { it.row >= ROWS }

        var event = GameEvent.NONE

        // crash with obstacle
        val hitObstacle = obstacles.any { it.row == ROWS - 1 && it.col == playerCol }
        if (hitObstacle) {
            lives--
            event = if (lives <= 0) GameEvent.GAME_OVER else GameEvent.CRASH
            obstacles.removeAll { it.row == ROWS - 1 && it.col == playerCol }
        }

        val hitCheese = cheeses.any { it.row == ROWS - 1 && it.col == playerCol }
        if (hitCheese) {
            score += 10
            cheeses.removeAll { it.row == ROWS - 1 && it.col == playerCol }
        }

        if (obstacles.size < MAX_OBSTACLES && random.nextFloat() < 0.6f) {
            spawnObstacle()
        }

        if (cheeses.size < MAX_CHEESES && random.nextFloat() < 0.3f) {
            spawnCheese()
        }

        return buildState(event)
    }

    private fun spawnObstacle() {
        val col = random.nextInt(COLS)
        obstacles.add(Obstacle(0, col))
    }

    private fun spawnCheese() {
        val col = random.nextInt(COLS)
        cheeses.add(GameObject(0, col))
    }

    private fun buildState(event: GameEvent): GameState {
        return GameState(
            obstacles = obstacles.map { it.copy() },
            cheeses = cheeses.map { it.copy() },
            playerCol = playerCol,
            lives = lives,
            score = score,
            event = event
        )
    }
}
