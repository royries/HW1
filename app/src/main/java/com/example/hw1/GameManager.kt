package com.example.hw1

import java.util.Random

class GameManager {

    companion object {
        const val ROWS = 6
        const val COLS = 3
        private const val START_LIVES = 3
        private const val MAX_OBSTACLES = 4
    }

    private var playerCol: Int = COLS / 2
    private var lives: Int = START_LIVES
    private val obstacles = mutableListOf<Obstacle>()
    private val random = Random()

    fun resetGame(): GameState {
        playerCol = COLS / 2
        lives = START_LIVES
        obstacles.clear()


        repeat(2) {
            spawnNewObstacle()
        }

        return buildState(GameEvent.NONE)
    }

    fun movePlayerLeft(): GameState {
        if (playerCol > 0) {
            playerCol--
        }
        return buildState(GameEvent.NONE)
    }

    fun movePlayerRight(): GameState {
        if (playerCol < COLS - 1) {
            playerCol++
        }
        return buildState(GameEvent.NONE)
    }

    fun tick(): GameState {

        val iterator = obstacles.iterator()
        while (iterator.hasNext()) {
            val o = iterator.next()
            o.row++

            if (o.row >= ROWS) {
                iterator.remove()
            }
        }


        var event = GameEvent.NONE
        val crashed = obstacles.any { it.row == ROWS - 1 && it.col == playerCol }
        if (crashed) {
            lives--
            event = if (lives <= 0) GameEvent.GAME_OVER else GameEvent.CRASH


            obstacles.removeAll { it.row == ROWS - 1 && it.col == playerCol }
        }


        if (obstacles.size < MAX_OBSTACLES) {

            if (random.nextFloat() < 0.7f) {
                spawnNewObstacle()
            }
        }

        return buildState(event)
    }

    private fun spawnNewObstacle() {

        val occupiedCols = obstacles
            .filter { it.row == 0 }
            .map { it.col }
            .toSet()

        val availableCols = (0 until COLS).filter { it !in occupiedCols }
        if (availableCols.isEmpty()) return

        val col = availableCols[random.nextInt(availableCols.size)]
        obstacles.add(Obstacle(row = 0, col = col))
    }

    private fun buildState(event: GameEvent): GameState {

        val copyList = obstacles.map { it.copy() }
        return GameState(
            obstacles = copyList,
            playerCol = playerCol,
            lives = lives,
            event = event
        )
    }
}
