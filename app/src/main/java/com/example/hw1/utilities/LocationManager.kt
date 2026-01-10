package com.example.hw1.utilities

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices

class LocationManager(private val context: Context) {

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    // Callback interface to return the location to the Activity
    interface LocationCallback {
        fun onLocationFound(lat: Double, lon: Double)
    }

    fun findLocation(callback: com.example.hw1.utilities.LocationManager.LocationCallback) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED) {

            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    callback.onLocationFound(location.latitude, location.longitude)
                } else {
                    // Default if GPS is on but no signal
                    callback.onLocationFound(0.0, 0.0)
                }
            }.addOnFailureListener {
                callback.onLocationFound(0.0, 0.0)
            }
        } else {
            // Permission not granted, return default
            callback.onLocationFound(0.0, 0.0)
        }
    }

    // Helper to check permission so Activity knows whether to ask
    fun isPermissionGranted(): Boolean {
        return ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
    }

    // Helper to ask for permission
    fun requestPermission(activity: AppCompatActivity, requestCode: Int) {
        ActivityCompat.requestPermissions(
            activity,
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
            requestCode
        )
    }
}