package com.matrusneh.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.matrusneh.app.database.AppDatabase
import com.matrusneh.app.databinding.ActivityMainBinding
import com.matrusneh.app.util.DateUtils
import com.matrusneh.app.worker.VaccinationReminderWorker
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)

        // Schedule WorkManager reminder
        VaccinationReminderWorker.schedule(this)

        setupClickListeners()
        loadDashboardData()
    }

    override fun onResume() {
        super.onResume()
        loadDashboardData()
    }

    private fun setupClickListeners() {
        binding.cardKickCounter.setOnClickListener {
            startActivity(Intent(this, KickCounterActivity::class.java))
        }
        binding.cardNutrition.setOnClickListener {
            startActivity(Intent(this, NutritionActivity::class.java))
        }
        binding.cardDangerSigns.setOnClickListener {
            startActivity(Intent(this, DangerSignsActivity::class.java))
        }
        binding.cardCheckup.setOnClickListener {
            startActivity(Intent(this, CheckupActivity::class.java))
        }
    }

    private fun loadDashboardData() {
        lifecycleScope.launch {
            // Load today's kick count
            val todayKicks = db.kickEventDao().getKickCountForDate(DateUtils.today())
            binding.tvTodayKicks.text = "ಇಂದಿನ ಒದೆತಗಳು: $todayKicks  |  Today's Kicks: $todayKicks"

            // Load next checkup
            val nextDate = db.checkupDao().getNextCheckupDate(System.currentTimeMillis())
            if (nextDate != null) {
                val days = DateUtils.daysUntil(nextDate)
                binding.tvNextCheckup.text = when {
                    days == 0 -> "⚠️ ಇಂದು ತಪಾಸಣೆ ಇದೆ! (Checkup TODAY!)"
                    days == 1 -> "📅 ನಾಳೆ ತಪಾಸಣೆ (Checkup Tomorrow)"
                    days > 0 -> "📅 ಮುಂದಿನ ತಪಾಸಣೆ $days ದಿನಗಳಲ್ಲಿ (Next checkup in $days days)"
                    else -> "✅ ಯಾವುದೇ ತಪಾಸಣೆ ಇಲ್ಲ (No upcoming checkups)"
                }
            } else {
                binding.tvNextCheckup.text = "📅 ಯಾವುದೇ ಮುಂದಿನ ತಪಾಸಣೆ ಇಲ್ಲ (No upcoming checkups)"
            }

            // Today's nutrition status
            val nutrition = db.nutritionLogDao().getLogForDate(DateUtils.today())
            val nutritionItems = listOf(
                nutrition?.ragiEaten ?: false,
                nutrition?.greensEaten ?: false,
                nutrition?.pulsesEaten ?: false,
                nutrition?.milkEaten ?: false,
                nutrition?.fruitsEaten ?: false
            )
            val completed = nutritionItems.count { it }
            binding.tvNutritionStatus.text = "🥗 ಆಹಾರ: $completed/5 ತಿಂದಿದ್ದೀರಿ (Nutrition: $completed/5 eaten)"
        }
    }
}
