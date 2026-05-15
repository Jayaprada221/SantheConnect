package com.example.santheconnect

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.example.santheconnect.databinding.ActivityMapsBinding

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private lateinit var binding: ActivityMapsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMapsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        mMap.clear()

        val mode = intent.getStringExtra("MODE")

        if (mode == "FOOD") {
            val pabbas = LatLng(12.8761, 74.8461)
            mMap.addMarker(MarkerOptions().position(pabbas).title("Pabbas Ice Cream"))

            val mitraSamaj = LatLng(13.3409, 74.7478)
            mMap.addMarker(MarkerOptions().position(mitraSamaj).title("Mitra Samaj (Udupi)"))

            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pabbas, 10f))
        } else {
            val markerName = intent.getStringExtra("MARKER_NAME") ?: "Ganesh Fruits"
            val lat = intent.getDoubleExtra("LAT", 12.9716)
            val lng = intent.getDoubleExtra("LNG", 77.5946)

            val destination = LatLng(lat, lng)
            mMap.addMarker(MarkerOptions().position(destination).title(markerName))
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(destination, 14f))
        }
    }
}