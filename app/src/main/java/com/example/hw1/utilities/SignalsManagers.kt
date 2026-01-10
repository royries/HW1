package com.example.hw1.utilities

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
import java.lang.ref.WeakReference

class SignalsManagers private constructor(context: Context) {

    // Use WeakReference to prevent memory leaks if context is an Activity
    private val contextRef = WeakReference(context)

    companion object Companion {
        @Volatile
        private var instance: SignalsManagers? = null

        fun init(context: Context): SignalsManagers {
            return instance ?: synchronized(this) {
                instance ?: SignalsManagers(context).also { instance = it }
            }
        }

        fun getInstance(): SignalsManagers {
            return instance ?: throw IllegalStateException("SignalManager must be initialized!")
        }
    }

    fun toast(message: String) {
        contextRef.get()?.let { context ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    fun vibrate() {
        contextRef.get()?.let { context ->
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(
                    VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE)
                )
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(500)
            }
        }
    }
}