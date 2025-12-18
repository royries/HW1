package com.example.hw1

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible

class MainActivity : AppCompatActivity() {

    private lateinit var heart1: ImageView
    private lateinit var heart2: ImageView
    private lateinit var heart3: ImageView
    private lateinit var btnLeft: ImageButton
    private lateinit var btnRight: ImageButton


    private lateinit var cellViews: Array<Array<ImageView>>


    private val gameManager = GameManager()

    private val handler = Handler(Looper.getMainLooper())
    private val gameLoop = object : Runnable {
        override fun run() {
            val state = gameManager.tick()
            applyStateToUi(state)
            handleGameEvent(state)

            handler.postDelayed(this, 1000L)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        heart1 = findViewById(R.id.heart1)
        heart2 = findViewById(R.id.heart2)
        heart3 = findViewById(R.id.heart3)
        btnLeft = findViewById(R.id.btnLeft)
        btnRight = findViewById(R.id.btnRight)

        setupGridFromXml()
        setupButtons()

        val initialState = gameManager.resetGame()
        applyStateToUi(initialState)
    }

    override fun onStart() {
        super.onStart()
        handler.post(gameLoop)
    }

    override fun onStop() {
        super.onStop()
        handler.removeCallbacks(gameLoop)
    }


    private fun setupGridFromXml() {


        val row0 = arrayOf(
            findViewById<ImageView>(R.id.main_cat_1),
            findViewById<ImageView>(R.id.main_cat_2),
            findViewById<ImageView>(R.id.main_cat_3)
        )

        val row1 = arrayOf(
            findViewById<ImageView>(R.id.main_cat_4),
            findViewById<ImageView>(R.id.main_cat_5),
            findViewById<ImageView>(R.id.main_cat_6)
        )

        val row2 = arrayOf(
            findViewById<ImageView>(R.id.main_cat_7),
            findViewById<ImageView>(R.id.main_cat_8),
            findViewById<ImageView>(R.id.main_cat_9)
        )

        val row3 = arrayOf(
            findViewById<ImageView>(R.id.main_cat_10),
            findViewById<ImageView>(R.id.main_cat_11),
            findViewById<ImageView>(R.id.main_cat_12)
        )

        val row4 = arrayOf(
            findViewById<ImageView>(R.id.main_cat_13),
            findViewById<ImageView>(R.id.main_cat_14),
            findViewById<ImageView>(R.id.main_cat_15)
        )

        val row5 = arrayOf(
            findViewById<ImageView>(R.id.main_bottom_left),
            findViewById<ImageView>(R.id.main_bottom_center),
            findViewById<ImageView>(R.id.main_bottom_right)
        )

        cellViews = arrayOf(row0, row1, row2, row3, row4, row5)
    }



    private fun setupButtons() {
        btnLeft.setOnClickListener {
            val state = gameManager.movePlayerLeft()
            applyStateToUi(state)
        }

        btnRight.setOnClickListener {
            val state = gameManager.movePlayerRight()
            applyStateToUi(state)
        }
    }



    private fun applyStateToUi(state: GameState) {

        for (r in 0 until GameManager.ROWS) {
            for (c in 0 until GameManager.COLS) {
                val cell = cellViews[r][c]
                cell.setImageDrawable(null)
                cell.visibility = View.INVISIBLE
            }
        }


        val playerCell = cellViews[GameManager.ROWS - 1][state.playerCol]
        playerCell.setImageResource(R.drawable.mouse)
        playerCell.visibility = View.VISIBLE


        state.obstacles.forEach { obstacle ->
            if (obstacle.row in 0 until GameManager.ROWS &&
                obstacle.col in 0 until GameManager.COLS
            ) {
                val cell = cellViews[obstacle.row][obstacle.col]
                cell.setImageResource(R.drawable.cat)
                cell.visibility = View.VISIBLE
            }
        }

        updateHearts(state.lives)
    }

    private fun updateHearts(lives: Int) {
        heart1.isVisible = lives >= 1
        heart2.isVisible = lives >= 2
        heart3.isVisible = lives >= 3
    }



    private fun handleGameEvent(state: GameState) {
        when (state.event) {
            GameEvent.NONE -> Unit
            GameEvent.CRASH -> {
                vibrate()
                Toast.makeText(this, "Crash!", Toast.LENGTH_SHORT).show()
            }
            GameEvent.GAME_OVER -> {
                vibrate()
                Toast.makeText(this, "Game over – restarting", Toast.LENGTH_SHORT).show()


                val newState = gameManager.resetGame()
                applyStateToUi(newState)
            }
        }
    }



    private fun vibrate() {
        val vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(
                    200,
                    VibrationEffect.DEFAULT_AMPLITUDE
                )
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(200)
        }
    }
}
