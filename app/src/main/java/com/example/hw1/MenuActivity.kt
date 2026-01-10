package com.example.hw1.com.example.hw1 // Make sure this matches your real package structure!

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.hw1.GameActivity
import com.example.hw1.databinding.ActivityMenuBinding // Make sure this import is correct
import com.example.hw1.ui.HighscoresActivity
import com.example.hw1.utilities.LoadImages

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        LoadImages.getInstance(this).loadImage(
            "https://64.media.tumblr.com/b14b770ba395004166b8df765b770aca/795bab8c5363fda8-fd/s1280x1920/879892e302b575bdc3d1306bad180db46d48f5d8.png",
            binding.menuIMGBackground
        )

        initViews()
    }

    private fun initViews() {
        binding.menuBTNButtonsSlow.setOnClickListener {
            openGame(GameActivity.MODE_BUTTONS, GameActivity.SPEED_SLOW)
        }

        binding.menuBTNButtonsFast.setOnClickListener {
            openGame(GameActivity.MODE_BUTTONS, GameActivity.SPEED_FAST)
        }

        binding.menuBTNSensor.setOnClickListener {
            openGame(GameActivity.MODE_SENSOR, GameActivity.SPEED_SLOW)
        }

        binding.menuBTNHighscores.setOnClickListener {
            val intent = Intent(this, HighscoresActivity::class.java)
            startActivity(intent)
        }
    }

    private fun openGame(mode: String, speed: String) {
        val intent = Intent(this, GameActivity::class.java)
        intent.putExtra(GameActivity.EXTRA_MODE, mode)
        intent.putExtra(GameActivity.EXTRA_SPEED, speed)
        startActivity(intent)
    }
}