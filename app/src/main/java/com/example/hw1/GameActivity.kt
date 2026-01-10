package com.example.hw1

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.view.isVisible
import com.example.hw1.databinding.ActivityMainBinding
import com.example.hw1.interfaces.TiltCallback
import com.example.hw1.utilities.HighScoreManager
import com.example.hw1.utilities.LoadImages
import com.example.hw1.utilities.LocationManager
import com.example.hw1.utilities.SignalsManagers
import com.example.hw1.utilities.SoundManager
import com.example.hw1.utilities.TiltDetector

class GameActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_MODE = "MODE"
        const val EXTRA_SPEED = "SPEED"

        const val MODE_BUTTONS = "buttons"
        const val MODE_SENSOR = "sensor"

        const val SPEED_SLOW = "slow"
        const val SPEED_FAST = "fast"

        const val DELAY_SLOW: Long = 1000L
        const val DELAY_FAST: Long = 500L

        private const val LOCATION_PERMISSION_REQUEST_CODE = 200
    }


    private lateinit var binding: ActivityMainBinding

    private lateinit var soundManager: SoundManager
    private lateinit var locationManager: LocationManager

    private val gameManager = GameManager()
    private val handler = Handler(Looper.getMainLooper())

    private var tickDelay: Long = DELAY_SLOW
    private var isSensorMode: Boolean = false
    private var tiltDetector: TiltDetector? = null
    private var lastScore = 0
    private var pendingScoreToSave: Int? = null

    private lateinit var cellViews: Array<Array<AppCompatImageView>>
    private val gameLoop = object : Runnable {
        override fun run() {
            val state = gameManager.tick()
            applyStateToUi(state)
            handleGameEvent(state)
            handler.postDelayed(this, tickDelay)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        locationManager = LocationManager(this)
        soundManager = SoundManager(this)

        val mode = intent.getStringExtra(EXTRA_MODE) ?: MODE_BUTTONS
        val speed = intent.getStringExtra(EXTRA_SPEED) ?: SPEED_SLOW

        isSensorMode = mode == MODE_SENSOR
        tickDelay = if (speed == SPEED_FAST) DELAY_FAST else DELAY_SLOW


        setupGridFromXml()

        if (isSensorMode) {
            binding.buttonsContainer.visibility = View.GONE
            initTiltDetector()
        } else {
            binding.buttonsContainer.visibility = View.VISIBLE
            setupButtons()
        }

        LoadImages.getInstance(this).loadImage(
            "https://64.media.tumblr.com/b14b770ba395004166b8df765b770aca/795bab8c5363fda8-fd/s1280x1920/879892e302b575bdc3d1306bad180db46d48f5d8.png",
            binding.mainIMGBackground
        )

        val initialState = gameManager.resetGame()
        applyStateToUi(initialState)
    }

    override fun onResume() {
        super.onResume()
        if (isSensorMode) {
            tiltDetector?.start()
        }
    }

    override fun onPause() {
        if (isSensorMode) {
            tiltDetector?.stop()
        }
        super.onPause()
    }

    override fun onStart() {
        super.onStart()
        handler.post(gameLoop)
        soundManager.startBackground()
    }

    override fun onStop() {
        super.onStop()
        handler.removeCallbacks(gameLoop)
        soundManager.pauseBackground()
    }


    private fun setupGridFromXml() {
        val row0 = arrayOf(
            binding.mainCat1,
            binding.mainCat2,
            binding.mainCat3,
            binding.mainCatR1C4,
            binding.mainCatR1C5
        )
        val row1 = arrayOf(
            binding.mainCat4,
            binding.mainCat5,
            binding.mainCat6,
            binding.mainCatR2C4,
            binding.mainCatR2C5
        )
        val row2 = arrayOf(
            binding.mainCat7,
            binding.mainCat8,
            binding.mainCat9,
            binding.mainCatR3C4,
            binding.mainCatR3C5
        )
        val row3 = arrayOf(
            binding.mainCat10,
            binding.mainCat11,
            binding.mainCat12,
            binding.mainCatR4C4,
            binding.mainCatR4C5
        )
        val row4 = arrayOf(
            binding.mainCat13,
            binding.mainCat14,
            binding.mainCat15,
            binding.mainCatR5C4,
            binding.mainCatR5C5
        )
        val row5 = arrayOf(
            binding.mainBottomLeft,
            binding.mainBottomCenter,
            binding.mainBottomRight,
            binding.mainBottomC4,
            binding.mainBottomC5
        )

        cellViews = arrayOf(row0, row1, row2, row3, row4, row5)
    }

    private fun setupButtons() {
        binding.btnLeft.setOnClickListener {
            val state = gameManager.movePlayerLeft()
            applyStateToUi(state)
        }

        binding.btnRight.setOnClickListener {
            val state = gameManager.movePlayerRight()
            applyStateToUi(state)
        }
    }

    private fun initTiltDetector() {
        tiltDetector = TiltDetector(
            this,
            object : TiltCallback {
                override fun tiltX() {
                    val x = tiltDetector?.lastX ?: 0f

                    if (x > 0) {
                        // phone tilted LEFT → move player LEFT
                        val state = gameManager.movePlayerLeft()
                        applyStateToUi(state)
                    } else {
                        // phone tilted RIGHT → move player RIGHT
                        val state = gameManager.movePlayerRight()
                        applyStateToUi(state)
                    }
                }

                override fun tiltY() { }
            }
        )
    }


    private fun applyStateToUi(state: GameState) {
        // Hide all
        for (r in 0 until GameManager.ROWS) {
            for (c in 0 until GameManager.COLS) {
                if (r < cellViews.size && c < cellViews[r].size) {
                    cellViews[r][c].setImageDrawable(null)
                    cellViews[r][c].visibility = View.INVISIBLE
                }
            }
        }

        // Show Player
        if (state.playerCol < cellViews[GameManager.ROWS - 1].size) {
            val playerCell = cellViews[GameManager.ROWS - 1][state.playerCol]
            playerCell.setImageResource(R.drawable.mouse)
            playerCell.visibility = View.VISIBLE
        }

        // Show Obstacles
        state.obstacles.forEach { obstacle ->
            if (obstacle.row in 0 until GameManager.ROWS && obstacle.col in 0 until GameManager.COLS) {
                cellViews[obstacle.row][obstacle.col].setImageResource(R.drawable.cat)
                cellViews[obstacle.row][obstacle.col].visibility = View.VISIBLE
            }
        }

        // Show Cheeses
        state.cheeses.forEach { cheese ->
            if (cheese.row in 0 until GameManager.ROWS && cheese.col in 0 until GameManager.COLS) {
                cellViews[cheese.row][cheese.col].setImageResource(R.drawable.cheese)
                cellViews[cheese.row][cheese.col].visibility = View.VISIBLE
            }
        }

        if (state.score - lastScore >= 10) {
            soundManager.playCheese()
        }
        lastScore = state.score

        updateHearts(state.lives)

        binding.mainLBLScore.text = getString(R.string.score_format, state.score)
    }

    private fun updateHearts(lives: Int) {
        binding.heart1.isVisible = lives >= 1
        binding.heart2.isVisible = lives >= 2
        binding.heart3.isVisible = lives >= 3
    }

    private fun handleGameEvent(state: GameState) {
        when (state.event) {
            GameEvent.NONE -> Unit

            GameEvent.CRASH -> {
                SignalsManagers.getInstance().vibrate()
                SignalsManagers.getInstance().toast(getString(R.string.msg_crash))
                soundManager.playCrash()
            }

            GameEvent.GAME_OVER -> {
                SignalsManagers.getInstance().vibrate()
                saveHighScoreWithRealLocation(state.score)
                handler.removeCallbacks(gameLoop)

                val intent = Intent(this, GameOverActivity::class.java)
                intent.putExtra(GameOverActivity.EXTRA_SCORE, state.score)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun saveHighScoreWithRealLocation(score: Int) {
        if (locationManager.isPermissionGranted()) {
            locationManager.findLocation(object : LocationManager.LocationCallback {
                override fun onLocationFound(lat: Double, lon: Double) {
                    HighScoreManager.addHighScore(score, lat, lon)
                }
            })
        } else {
            pendingScoreToSave = score
            locationManager.requestPermission(this, LOCATION_PERMISSION_REQUEST_CODE)
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            val granted = grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED
            val score = pendingScoreToSave
            pendingScoreToSave = null

            if (score != null) {
                if (granted) {
                    locationManager.findLocation(object : LocationManager.LocationCallback {
                        override fun onLocationFound(lat: Double, lon: Double) {
                            HighScoreManager.addHighScore(score, lat, lon)
                        }
                    })
                } else {
                    HighScoreManager.addHighScore(score, 0.0, 0.0)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        soundManager.stopAndRelease()
    }
}