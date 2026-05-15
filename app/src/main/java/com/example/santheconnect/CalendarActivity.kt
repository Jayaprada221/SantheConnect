package com.example.santheconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
// This line below is the fix for the "Unresolved reference" error!
import com.example.santheconnect.MapsActivity

class CalendarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)

        // Setting up click listeners for the entire week
        findViewById<Button>(R.id.btnMonday).setOnClickListener { openMap("Byadgi Market", 14.6841, 75.4834) }
        findViewById<Button>(R.id.btnTuesday).setOnClickListener { openMap("Hiriyadka Santhe", 13.3514, 74.8437) }
        findViewById<Button>(R.id.btnWednesday).setOnClickListener { openMap("Sasthan Santhe", 13.5042, 74.7475) }
        findViewById<Button>(R.id.btnThursday).setOnClickListener { openMap("Shirva Santhe", 13.2319, 74.8211) }
        findViewById<Button>(R.id.btnFriday).setOnClickListener { openMap("Belthangady Market", 13.0044, 75.2917) }
        findViewById<Button>(R.id.btnSaturday).setOnClickListener { openMap("Kundapura Santhe", 13.6264, 74.6908) }
        findViewById<Button>(R.id.btnSunday).setOnClickListener { openMap("Bantwal Santhe", 12.8913, 75.0319) }
    }

    private fun openMap(name: String, lat: Double, lng: Double) {
        val intent = Intent(this, MapsActivity::class.java)
        intent.putExtra("MARKER_NAME", name)
        intent.putExtra("LAT", lat)
        intent.putExtra("LNG", lng)
        startActivity(intent)
    }
}