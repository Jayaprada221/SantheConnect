package com.example.santheconnect

import android.content.Intent // Added this import
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.santheconnect.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize View Binding
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Matches your XML ID: btnSubmitRegistration
        binding.btnSubmitRegistration.setOnClickListener {
            val stallName = binding.etStallName.text.toString().trim()
            val ownerName = binding.etOwner.text.toString().trim()
            val phoneNumber = binding.etPhone.text.toString().trim()

            if (stallName.isEmpty() || ownerName.isEmpty() || phoneNumber.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Welcome, $ownerName! $stallName is registered.", Toast.LENGTH_LONG).show()

                // Logic to move from Registration to Maps screen
                val intent = Intent(this, MapsActivity::class.java)
                startActivity(intent)

                // This closes the registration screen so the user stays on the Map
                finish()
            }
        }
    }
}