package com.example.hw1.models

data class HighScore(
    val score: Int,
    val lat: Double = 0.0,
    val lon: Double = 0.0,
    val time: Long = System.currentTimeMillis()
)