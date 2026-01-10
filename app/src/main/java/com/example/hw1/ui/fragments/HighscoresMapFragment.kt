package com.example.hw1.ui.fragments

import android.annotation.SuppressLint
import android.location.Location
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.hw1.R
import com.example.hw1.models.HighScore
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions

class HighscoresMapFragment : Fragment(), OnMapReadyCallback {

    private var googleMap: GoogleMap? = null
    private var marker: Marker? = null

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var pendingEnableMyLocation: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_highscores_map, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val existing = childFragmentManager.findFragmentById(R.id.map_FRAME_container)
        val mapFragment: SupportMapFragment =
            if (existing is SupportMapFragment) {
                existing
            } else {
                val newMap = SupportMapFragment.newInstance()
                childFragmentManager.beginTransaction()
                    .replace(R.id.map_FRAME_container, newMap)
                    .commitNow()
                newMap
            }

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        // Default view (until we have permission/location)
        val defaultLatLng = LatLng(0.0, 0.0)
        marker = map.addMarker(MarkerOptions().position(defaultLatLng).title("Highscore Location"))
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLatLng, 1f))

        if (pendingEnableMyLocation) {
            pendingEnableMyLocation = false
            enableMyLocationAndCenter()
        }
    }

    fun focusOnHighScore(highScore: HighScore) {
        val map = googleMap ?: return
        val latLng = LatLng(highScore.lat, highScore.lon)

        if (marker == null) {
            marker = map.addMarker(MarkerOptions().position(latLng))
        } else {
            marker?.position = latLng
        }

        marker?.title = "Score: ${highScore.score}"
        marker?.showInfoWindow()
        map.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15f))
    }

    // Called from activity after permission is granted
    fun enableMyLocationAndCenter() {
        if (googleMap == null) {
            pendingEnableMyLocation = true
            return
        }
        enableMyLocation()
        centerOnUser()
    }

    @SuppressLint("MissingPermission")
    private fun enableMyLocation() {
        googleMap?.isMyLocationEnabled = true
        googleMap?.uiSettings?.isMyLocationButtonEnabled = true
    }

    @SuppressLint("MissingPermission")
    private fun centerOnUser() {
        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            if (location != null) {
                val latLng = LatLng(location.latitude, location.longitude)
                googleMap?.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15f))
            }
        }
    }
}