package com.example.hw1.utilities

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
import com.example.hw1.interfaces.TiltCallback
import kotlin.math.abs

class TiltDetector(context: Context, private val tiltCallback: TiltCallback) {

    private val sensorManager = context.getSystemService(
        Context.SENSOR_SERVICE
    ) as SensorManager

    private val sensor = sensorManager.getDefaultSensor(
        Sensor.TYPE_ACCELEROMETER
    )

    var tiltCounterX: Int = 0
        private set

    var tiltCounterY: Int = 0
        private set

    // ✅ Keep last values so the Activity can decide left/right
    var lastX: Float = 0f
        private set

    var lastY: Float = 0f
        private set

    private var timestamp: Long = 0L

    private lateinit var sensorEventListener: SensorEventListener

    init {
        initEventListener()
    }

    private fun initEventListener() {
        sensorEventListener = object : SensorEventListener {
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
                // Pass
            }

            override fun onSensorChanged(event: SensorEvent) {
                lastX = event.values[0]
                lastY = event.values[1]
                calculateTilt(lastX, lastY)
            }
        }
    }

    private fun calculateTilt(x: Float, y: Float) {
        // like the lecturer – limit calls so it doesn’t spam movement
        if (System.currentTimeMillis() - timestamp >= 500) {
            timestamp = System.currentTimeMillis()

            if (abs(x) >= 3.0f) {
                tiltCounterX++
                Log.d("TiltDetector", "tiltCounterX=$tiltCounterX x=$x")
                tiltCallback.tiltX()
            }

            if (abs(y) >= 3.0f) {
                tiltCounterY++
                Log.d("TiltDetector", "tiltCounterY=$tiltCounterY y=$y")
                tiltCallback.tiltY()
            }
        }
    }

    fun start() {
        sensorManager.registerListener(
            sensorEventListener,
            sensor,
            SensorManager.SENSOR_DELAY_NORMAL
        )
    }

    fun stop() {
        sensorManager.unregisterListener(
            sensorEventListener,
            sensor
        )
    }
}