package com.matrusneh.app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.matrusneh.app.database.AppDatabase
import com.matrusneh.app.databinding.ActivityNutritionBinding
import com.matrusneh.app.model.NutritionLog
import com.matrusneh.app.util.DateUtils
import kotlinx.coroutines.launch

class NutritionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNutritionBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNutritionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "ಆಹಾರ ಪ್ರಮಾಣ / Nutrition Tracker"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        db = AppDatabase.getInstance(this)
        loadTodayLog()

        binding.btnSaveNutrition.setOnClickListener {
            saveLog()
        }
    }

    private fun loadTodayLog() {
        lifecycleScope.launch {
            val log = db.nutritionLogDao().getLogForDate(DateUtils.today())
            log?.let {
                binding.cbRagi.isChecked = it.ragiEaten
                binding.cbGreens.isChecked = it.greensEaten
                binding.cbPulses.isChecked = it.pulsesEaten
                binding.cbMilk.isChecked = it.milkEaten
                binding.cbFruits.isChecked = it.fruitsEaten
                binding.sliderWater.value = it.waterGlasses.toFloat().coerceIn(0f, 10f)
                updateWaterLabel(it.waterGlasses)
            }
        }
    }

    private fun saveLog() {
        val waterGlasses = binding.sliderWater.value.toInt()
        val log = NutritionLog(
            date = DateUtils.today(),
            ragiEaten = binding.cbRagi.isChecked,
            greensEaten = binding.cbGreens.isChecked,
            pulsesEaten = binding.cbPulses.isChecked,
            milkEaten = binding.cbMilk.isChecked,
            fruitsEaten = binding.cbFruits.isChecked,
            waterGlasses = waterGlasses
        )
        lifecycleScope.launch {
            db.nutritionLogDao().insertOrUpdate(log)
            runOnUiThread {
                val count = listOf(log.ragiEaten, log.greensEaten, log.pulsesEaten, log.milkEaten, log.fruitsEaten).count { it }
                binding.tvNutritionSummary.text = when {
                    count == 5 -> "✅ ಅದ್ಭುತ! ಎಲ್ಲಾ ಆಹಾರ ತಿಂದಿದ್ದೀರಿ! (Excellent! All foods eaten!)"
                    count >= 3 -> "👍 ಒಳ್ಳೆಯದು! $count/5 ಆಹಾರ ತಿಂದಿದ್ದೀರಿ (Good! $count/5 foods eaten)"
                    else -> "⚠️ ಇನ್ನಷ್ಟು ತಿನ್ನಿ! Only $count/5 foods eaten today"
                }
                Toast.makeText(this@NutritionActivity, "ಸೇವ್ ಆಗಿದೆ! (Saved!)", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateWaterLabel(glasses: Int) {
        binding.tvWaterLabel.text = "💧 ನೀರು: $glasses ಗ್ಲಾಸ್ (Water: $glasses glasses)"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
