package com.example.hw1.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView // ✅ Import this
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.hw1.R
import com.example.hw1.com.example.hw1.MenuActivity
import com.example.hw1.interfaces.Callback_HighScoreClicked
import com.example.hw1.models.HighScore
import com.example.hw1.ui.fragments.HighscoresMapFragment
import com.example.hw1.ui.fragments.HighscoresTableFragment
import com.example.hw1.utilities.LoadImages // ✅ Import this

class HighscoresActivity : AppCompatActivity(), Callback_HighScoreClicked {

    companion object {
        private const val LOCATION_PERMISSION_REQUEST_CODE = 101
    }

    private lateinit var mapFragment: HighscoresMapFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_highscores)


        val background: AppCompatImageView = findViewById(R.id.highscores_IMG_background)

        LoadImages.getInstance(this).loadImage(
            "https://64.media.tumblr.com/1ee10ca64d05ea29592b63c153e5e968/795bab8c5363fda8-42/s500x750/8561dfcc1629985f29e869f5348d3fa6443a6d86.png",
            background
        )

        val backToMenuButton: Button = findViewById(R.id.highscores_BTN_menu)

        backToMenuButton.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.highscores_FRAME_table, HighscoresTableFragment())
                .commit()

            mapFragment = HighscoresMapFragment()
            supportFragmentManager.beginTransaction()
                .replace(R.id.highscores_FRAME_map, mapFragment)
                .commit()
        } else {
            mapFragment = supportFragmentManager.findFragmentById(R.id.highscores_FRAME_map)
                    as HighscoresMapFragment
        }

        requestLocationPermissionIfNeeded()
    }

    private fun requestLocationPermissionIfNeeded() {
        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (granted) {
            mapFragment.enableMyLocationAndCenter()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST_CODE
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            val granted = grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED
            if (granted) {
                mapFragment.enableMyLocationAndCenter()
            }
        }
    }

    override fun highScoreClicked(highScore: HighScore) {
        mapFragment.focusOnHighScore(highScore)
    }
}