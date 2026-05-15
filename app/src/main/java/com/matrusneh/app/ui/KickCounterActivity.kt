package com.matrusneh.app.ui

import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.matrusneh.app.database.AppDatabase
import com.matrusneh.app.databinding.ActivityKickCounterBinding
import com.matrusneh.app.model.KickEvent
import com.matrusneh.app.util.DateUtils
import kotlinx.coroutines.launch
import java.util.*

class KickCounterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityKickCounterBinding
    private lateinit var db: AppDatabase

    private var lastKickTimestamp = 0L
    private val DEBOUNCE_MS = 1000L  // prevent double taps within 1 second

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKickCounterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "ಒದೆತ ಎಣಿಕೆ / Kick Counter"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        db = AppDatabase.getInstance(this)

        setupKickButton()
        loadKickData()
        loadWeeklyTable()
    }

    private fun setupKickButton() {
        binding.btnKick.setOnClickListener {
            val now = System.currentTimeMillis()

            // Debounce: prevent double taps
            if (now - lastKickTimestamp < DEBOUNCE_MS) {
                Toast.makeText(this, "ನಿಧಾನವಾಗಿ ಒತ್ತಿರಿ! (Slow down - tap once per kick)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lastKickTimestamp = now
            recordKick(now)
        }
    }

    private fun recordKick(timestamp: Long) {
        val cal = Calendar.getInstance().apply { timeInMillis = timestamp }
        val kickEvent = KickEvent(
            timestamp = timestamp,
            date = DateUtils.today(),
            hour = cal.get(Calendar.HOUR_OF_DAY)
        )

        lifecycleScope.launch {
            db.kickEventDao().insert(kickEvent)
            runOnUiThread {
                // Vibrate feedback
                val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    vibrator.vibrate(VibrationEffect.createOneShot(100, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator.vibrate(100)
                }
                loadKickData()
                loadWeeklyTable()
            }
        }
    }

    private fun loadKickData() {
        lifecycleScope.launch {
            val count = db.kickEventDao().getKickCountForDate(DateUtils.today())
            runOnUiThread {
                binding.tvKickCount.text = count.toString()
                binding.tvKickLabel.text = "ಒದೆತಗಳು ಇಂದು\nKicks Today"

                // Color feedback
                binding.tvKickCount.setTextColor(
                    when {
                        count >= 10 -> getColor(android.R.color.holo_green_dark)
                        count >= 5 -> getColor(android.R.color.holo_orange_dark)
                        else -> getColor(android.R.color.holo_red_dark)
                    }
                )

                binding.tvKickStatus.text = when {
                    count >= 10 -> "✅ ಒಳ್ಳೆಯದು! ಮಗು ಚಲಿಸುತ್ತಿದೆ (Great! Baby is active)"
                    count >= 5 -> "⚡ ಸಾಧಾರಣ ಚಲನೆ (Moderate movement)"
                    count > 0 -> "⚠️ ಕಡಿಮೆ ಒದೆತ - ಗಮನಿಸಿ (Low kicks - watch closely)"
                    else -> "ಪ್ರತಿ ಒದೆತಕ್ಕೆ ಬಟನ್ ಒತ್ತಿರಿ\nTap button each time baby kicks"
                }
            }
        }
    }

    private fun loadWeeklyTable() {
        lifecycleScope.launch {
            val weekData = db.kickEventDao().getKicksPerHourLastWeek(DateUtils.weekAgoDate())
            runOnUiThread {
                binding.tableKicks.removeAllViews()

                if (weekData.isEmpty()) {
                    binding.tvNoData.visibility = View.VISIBLE
                    binding.tableKicks.visibility = View.GONE
                } else {
                    binding.tvNoData.visibility = View.GONE
                    binding.tableKicks.visibility = View.VISIBLE

                    // Build simple table rows in the TextView
                    val sb = StringBuilder()
                    sb.appendLine("ಸಮಯ (Hour) | ಒದೆತಗಳು (Kicks)")
                    sb.appendLine("─────────────────────")
                    weekData.forEach { kph ->
                        sb.appendLine("${kph.hour}:00 - ${kph.hour + 1}:00  |  ${kph.count}")
                    }
                    binding.tvWeeklyData.text = sb.toString()
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
