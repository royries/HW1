package com.example.hw1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.hw1.ui.HighscoresActivity

class MenuActivity : AppCompatActivity() {

    private lateinit var menu_BTN_buttons_slow: Button
    private lateinit var menu_BTN_buttons_fast: Button
    private lateinit var menu_BTN_sensor: Button
    private lateinit var menu_BTN_highscores: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        findViews()
        initViews()
    }

    private fun findViews() {
        menu_BTN_buttons_slow = findViewById(R.id.menu_BTN_buttons_slow)
        menu_BTN_buttons_fast = findViewById(R.id.menu_BTN_buttons_fast)
        menu_BTN_sensor = findViewById(R.id.menu_BTN_sensor)
        menu_BTN_highscores = findViewById(R.id.menu_BTN_highscores)
    }

    private fun initViews() {
        menu_BTN_buttons_slow.setOnClickListener { openGame(mode = "buttons", speed = "slow") }
        menu_BTN_buttons_fast.setOnClickListener { openGame(mode = "buttons", speed = "fast") }
        menu_BTN_sensor.setOnClickListener { openGame(mode = "sensor", speed = "slow") }

        menu_BTN_highscores.setOnClickListener {
            val intent = Intent(this, HighscoresActivity::class.java)
            startActivity(intent)
        }
    }

    private fun openGame(mode: String, speed: String) {
        val intent = Intent(this, GameActivity::class.java)
        intent.putExtra("MODE", mode)
        intent.putExtra("SPEED", speed)
        startActivity(intent)
    }
}