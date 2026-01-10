package com.example.hw1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.hw1.com.example.hw1.MenuActivity
import com.example.hw1.databinding.ActivityGameOverBinding
import com.example.hw1.utilities.LoadImages

class GameOverActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SCORE = "EXTRA_SCORE"
    }

    private lateinit var binding: ActivityGameOverBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityGameOverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initViews()
    }

    private fun initViews() {
        val score = intent.getIntExtra(EXTRA_SCORE, 0)
        binding.gameoverLBLScore.text = "Score: $score"

        binding.gameoverBTNMenu.setOnClickListener {
            openMenu()
        }

        LoadImages.getInstance(this).loadImage(
            "https://64.media.tumblr.com/b14b770ba395004166b8df765b770aca/795bab8c5363fda8-fd/s1280x1920/879892e302b575bdc3d1306bad180db46d48f5d8.png",
            binding.gameoverIMGBackground
        )
    }

    private fun openMenu() {
        val intent = Intent(this, MenuActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
        finish()
    }
}
