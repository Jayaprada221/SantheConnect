package com.example.santheconnect

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.santheconnect.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. NEARBY FOOD: Sends "FOOD" mode to MapsActivity
        binding.cardFood.setOnClickListener {
            val intent = Intent(this, MapsActivity::class.java)
            intent.putExtra("MODE", "FOOD")
            startActivity(intent)
        }

        // 2. WEEKLY GUIDE: Opens the CalendarActivity
        binding.cardSanthe.setOnClickListener {
            val intent = Intent(this, CalendarActivity::class.java)
            startActivity(intent)
        }

        // 3. STALL REGISTRATION: Opens the RegisterActivity
        binding.btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // 4. NEW: AI SUGGESTION: Opens the brand new AI screen
        // Note: Make sure the ID in your XML for this card is cardAiSuggestion
        binding.cardAiSuggestion.setOnClickListener {
            val intent = Intent(this, AiSuggestionActivity::class.java)
            startActivity(intent)
        }
    }
}