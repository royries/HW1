package com.example.hw1.utilities

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import com.example.hw1.R

class SoundManager(context: Context) {

    private val soundPool: SoundPool
    private val crashSoundId: Int
    private val cheeseSoundId: Int

    private var mediaPlayer: MediaPlayer? = null

    init {
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(2)
            .setAudioAttributes(audioAttributes)
            .build()

        crashSoundId = soundPool.load(context, R.raw.cat_sound, 1)
        cheeseSoundId = soundPool.load(context, R.raw.mouse_sound, 1)

        mediaPlayer = MediaPlayer.create(context, R.raw.background_sound)
        mediaPlayer?.isLooping = true
    }

    fun playCrash() {
        soundPool.play(crashSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun playCheese() {
        soundPool.play(cheeseSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun startBackground() {
        mediaPlayer?.start()
    }

    fun pauseBackground() {
        mediaPlayer?.pause()
    }

    fun stopAndRelease() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        soundPool.release()
    }
}
