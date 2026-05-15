package com.example.santheconnect

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class AiSuggestionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_suggestion)

        val tvAiTitle = findViewById<TextView>(R.id.tvAiTitle)
        val tvAiSuggestion = findViewById<TextView>(R.id.tvAiSuggestion)

        // Get current day of the week
        val calendar = Calendar.getInstance()
        val day = calendar.get(Calendar.DAY_OF_WEEK)

        // AI Rule-Based Engine
        when (day) {
            Calendar.MONDAY -> {
                tvAiTitle.text = "MONDAY: BYADGI INSIGHTS"
                tvAiSuggestion.text = "Analysis: High demand for dry chillies.\n\nAI Suggestion: Prices are expected to peak at 11:00 AM. Visit early for wholesale rates. Carry cash as network might be slow in the market area."
            }
            Calendar.TUESDAY -> {
                tvAiTitle.text = "TUESDAY: HIRIYADKA TRENDS"
                tvAiSuggestion.text = "Analysis: Fresh spice arrivals today.\n\nAI Suggestion: Great day for spice collectors. We recommend checking the north-end of the santhe for authentic turmeric and black pepper."
            }
            Calendar.WEDNESDAY -> {
                tvAiTitle.text = "WEDNESDAY: SASTHAN COASTAL"
                tvAiSuggestion.text = "Analysis: Fresh sea catch expected.\n\nAI Suggestion: Seafood prices are stable. The AI predicts high crowds after 4:00 PM. Buy dry fish in bulk today as quality is rated 9/10."
            }
            Calendar.SUNDAY -> {
                tvAiTitle.text = "SUNDAY: BANTWAL MEGA FAIR"
                tvAiSuggestion.text = "Analysis: Weekend peak traffic.\n\nAI Suggestion: Use the 'Nearby Food' feature to find lunch spots away from the main crowd. Expect high demand for local garments."
            }
            else -> {
                tvAiTitle.text = "SMART MARKET ANALYSIS"
                tvAiSuggestion.text = "Analysis: Mid-week markets are active.\n\nAI Suggestion: Focus on local organic vegetables today. Visit the nearest 'Santhe' shown in your calendar for the freshest stock."
            }
        }
    }
}