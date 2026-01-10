package com.example.hw1.utilities

import com.example.hw1.models.HighScore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class HighScoreManager {

    companion object {

        private const val MAX_HIGHSCORES = 10
        private val gson = Gson()

        fun addHighScore(score: Int, lat: Double = 0.0, lon: Double = 0.0) {
            val list = getHighScores().toMutableList()
            list.add(HighScore(score = score, lat = lat, lon = lon))

            val top10 = list
                .sortedByDescending { it.score }
                .take(MAX_HIGHSCORES)

            saveHighScores(top10)
        }

        fun getHighScores(): List<HighScore> {
            val sp = SharedPreferencesManager.getInstance()
            val json = sp.getString(Constants.SP_KEYS.HIGHSCORES, "[]")

            val type = object : TypeToken<List<HighScore>>() {}.type
            return gson.fromJson(json, type) ?: emptyList()
        }

        private fun saveHighScores(highScores: List<HighScore>) {
            val sp = SharedPreferencesManager.getInstance()
            val json = gson.toJson(highScores)
            sp.putString(Constants.SP_KEYS.HIGHSCORES, json)
        }
    }
}