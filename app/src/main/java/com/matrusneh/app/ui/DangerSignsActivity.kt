package com.matrusneh.app.ui

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.matrusneh.app.R
import com.matrusneh.app.databinding.ActivityDangerSignsBinding

class DangerSignsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDangerSignsBinding

    data class DangerSign(
        val kannada: String,
        val english: String,
        val severity: String   // "HIGH" or "MEDIUM"
    )

    private val dangerSigns = listOf(
        DangerSign("ತೀವ್ರ ತಲೆನೋವು", "Severe headache", "HIGH"),
        DangerSign("ಮುಖ/ಕೈ ಊತ", "High swelling (face/hands)", "HIGH"),
        DangerSign("ದೃಷ್ಟಿ ಮಸುಕಾಗುವಿಕೆ", "Blurred vision", "HIGH"),
        DangerSign("ತೀವ್ರ ಹೊಟ್ಟೆ ನೋವು", "Severe abdominal pain", "HIGH"),
        DangerSign("ಯೋನಿಯಿಂದ ರಕ್ತಸ್ರಾವ", "Vaginal bleeding", "HIGH"),
        DangerSign("ಮಗು ಒದೆಯುವುದಿಲ್ಲ", "Baby not kicking (less than 10/day)", "HIGH"),
        DangerSign("ತೀವ್ರ ಜ್ವರ", "High fever (>38°C)", "MEDIUM"),
        DangerSign("ಉಸಿರಾಟ ತೊಂದರೆ", "Difficulty breathing", "MEDIUM"),
        DangerSign("ಮೂರ್ಛೆ / ತಲೆ ತಿರುಗುವಿಕೆ", "Fainting or dizziness", "MEDIUM"),
        DangerSign("ಮೂತ್ರ ಸುಡುವಿಕೆ", "Burning urination", "MEDIUM")
    )

    private val checkedSigns = mutableSetOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDangerSignsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "⚠️ ಅಪಾಯ ಚಿಹ್ನೆಗಳು / Danger Signs"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        buildDangerSignsList()

        binding.btnCheckDangerSigns.setOnClickListener {
            evaluateDangerSigns()
        }
    }

    private fun buildDangerSignsList() {
        binding.llDangerSigns.removeAllViews()

        dangerSigns.forEachIndexed { index, sign ->
            val checkBox = CheckBox(this).apply {
                text = "${sign.kannada}\n${sign.english}"
                textSize = 15f
                setPadding(8, 16, 8, 16)
                setTextColor(if (sign.severity == "HIGH") Color.parseColor("#B71C1C") else Color.parseColor("#E65100"))
                setOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) checkedSigns.add(index) else checkedSigns.remove(index)
                }
            }
            binding.llDangerSigns.addView(checkBox)

            // Divider
            val divider = View(this).apply {
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 1
                ).apply { setMargins(0, 4, 0, 4) }
                setBackgroundColor(Color.parseColor("#FFCDD2"))
            }
            binding.llDangerSigns.addView(divider)
        }
    }

    private fun evaluateDangerSigns() {
        if (checkedSigns.isEmpty()) {
            binding.cardAlert.visibility = View.GONE
            AlertDialog.Builder(this)
                .setTitle("✅ ಯಾವುದೇ ಅಪಾಯ ಚಿಹ್ನೆ ಇಲ್ಲ")
                .setMessage("No danger signs selected. You seem to be doing well! Keep tracking your health daily.")
                .setPositiveButton("OK", null)
                .show()
            return
        }

        val highSeverityCount = checkedSigns.count { dangerSigns[it].severity == "HIGH" }
        binding.cardAlert.visibility = View.VISIBLE

        if (highSeverityCount > 0) {
            binding.cardAlert.setCardBackgroundColor(Color.parseColor("#FFCDD2"))
            binding.tvAlertTitle.text = "🚨 ತಕ್ಷಣ ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ!\nSEEK EMERGENCY CARE NOW!"
            binding.tvAlertTitle.setTextColor(Color.parseColor("#B71C1C"))
            binding.tvAlertMessage.text = """
                ನೀವು $highSeverityCount ಗಂಭೀರ ಅಪಾಯ ಚಿಹ್ನೆಗಳನ್ನು ಆಯ್ಕೆ ಮಾಡಿದ್ದೀರಿ.
                You have $highSeverityCount HIGH severity danger signs.
                
                📞 ತಕ್ಷಣ ಕರೆ ಮಾಡಿ: Call immediately:
                • ಆಶಾ ಕಾರ್ಯಕರ್ತೆ (ASHA Worker)
                • ಸರಕಾರಿ ಆಸ್ಪತ್ರೆ (Govt. Hospital)
                • ತುರ್ತು ಸಹಾಯ: 108
                
                ⚠️ ಕಾಯಬೇಡಿ! Do NOT wait!
            """.trimIndent()
        } else {
            binding.cardAlert.setCardBackgroundColor(Color.parseColor("#FFF3E0"))
            binding.tvAlertTitle.text = "⚠️ ವೈದ್ಯರನ್ನು ಭೇಟಿ ಮಾಡಿ\nConsult Doctor Soon"
            binding.tvAlertTitle.setTextColor(Color.parseColor("#E65100"))
            binding.tvAlertMessage.text = """
                ನೀವು ${checkedSigns.size} ಎಚ್ಚರಿಕೆ ಚಿಹ್ನೆಗಳನ್ನು ಗಮನಿಸಿದ್ದೀರಿ.
                You have ${checkedSigns.size} warning signs.
                
                📅 ಇಂದೇ ಆಶಾ ಕಾರ್ಯಕರ್ತೆಗೆ ತಿಳಿಸಿ
                Inform your ASHA worker today.
                
                📞 ಸಹಾಯ ರೇಖೆ: Helpline: 104
            """.trimIndent()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
