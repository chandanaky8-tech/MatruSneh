package com.matrusneh.app.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.matrusneh.app.database.AppDatabase
import com.matrusneh.app.databinding.ActivityCheckupBinding
import com.matrusneh.app.model.Checkup
import com.matrusneh.app.util.DateUtils
import kotlinx.coroutines.launch
import java.util.*

class CheckupActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckupBinding
    private lateinit var db: AppDatabase
    private lateinit var adapter: CheckupAdapter
    private var selectedDateMillis: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "ತಪಾಸಣೆ / Checkups & Vaccines"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        db = AppDatabase.getInstance(this)
        setupRecyclerView()
        observeCheckups()
        setupDatePicker()

        binding.btnAddCheckup.setOnClickListener {
            addCheckup()
        }
    }

    private fun setupRecyclerView() {
        adapter = CheckupAdapter(
            onComplete = { checkup ->
                lifecycleScope.launch {
                    db.checkupDao().update(checkup.copy(isCompleted = true))
                    Toast.makeText(this@CheckupActivity, "✅ ಪೂರ್ಣಗೊಂಡಿದೆ! (Marked complete)", Toast.LENGTH_SHORT).show()
                }
            },
            onDelete = { checkup ->
                lifecycleScope.launch {
                    db.checkupDao().delete(checkup)
                }
            }
        )
        binding.rvCheckups.layoutManager = LinearLayoutManager(this)
        binding.rvCheckups.adapter = adapter
    }

    private fun observeCheckups() {
        db.checkupDao().getAllCheckups().observe(this) { checkups ->
            adapter.submitList(checkups)
            binding.tvNoCheckups.visibility = if (checkups.isEmpty()) View.VISIBLE else View.GONE

            // Show next checkup info
            val next = checkups.filter { !it.isCompleted && it.scheduledDate > System.currentTimeMillis() }
                .minByOrNull { it.scheduledDate }
            if (next != null) {
                val days = DateUtils.daysUntil(next.scheduledDate)
                binding.tvNextInfo.text = "📅 ${next.title}: $days ದಿನಗಳಲ್ಲಿ ($days days away)"
            } else {
                binding.tvNextInfo.text = "✅ ಯಾವುದೇ ಮುಂದಿನ ತಪಾಸಣೆ ಇಲ್ಲ (No upcoming checkups)"
            }
        }
    }

    private fun setupDatePicker() {
        binding.btnPickDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val selected = Calendar.getInstance().apply {
                        set(year, month, day, 9, 0, 0)
                        set(Calendar.MILLISECOND, 0)
                    }
                    selectedDateMillis = selected.timeInMillis
                    binding.tvSelectedDate.text = "📅 ${DateUtils.toDisplayDate(selectedDateMillis)}"
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun addCheckup() {
        val title = binding.etCheckupTitle.text.toString().trim()
        if (title.isEmpty()) {
            binding.etCheckupTitle.error = "ಹೆಸರು ನಮೂದಿಸಿ (Enter title)"
            return
        }
        if (selectedDateMillis == 0L) {
            Toast.makeText(this, "ದಿನಾಂಕ ಆಯ್ಕೆ ಮಾಡಿ (Select a date)", Toast.LENGTH_SHORT).show()
            return
        }

        val checkup = Checkup(
            title = title,
            scheduledDate = selectedDateMillis,
            notes = binding.etCheckupNotes.text.toString().trim()
        )

        lifecycleScope.launch {
            db.checkupDao().insert(checkup)
            runOnUiThread {
                binding.etCheckupTitle.text?.clear()
                binding.etCheckupNotes.text?.clear()
                binding.tvSelectedDate.text = "📅 ದಿನಾಂಕ ಆಯ್ಕೆ ಮಾಡಿ (Select date)"
                selectedDateMillis = 0L
                Toast.makeText(this@CheckupActivity, "✅ ಸೇರಿಸಲಾಗಿದೆ! (Added!)", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
