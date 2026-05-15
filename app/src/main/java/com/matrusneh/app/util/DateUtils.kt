package com.matrusneh.app.util

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    private val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val displaySdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    fun today(): String = sdf.format(Date())

    fun toDisplayDate(epochMillis: Long): String = displaySdf.format(Date(epochMillis))

    fun daysUntil(epochMillis: Long): Int {
        val diff = epochMillis - System.currentTimeMillis()
        return (diff / (1000 * 60 * 60 * 24)).toInt()
    }

    fun weekAgoDate(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -7)
        return sdf.format(cal.time)
    }

    fun parseDate(dateStr: String): Long {
        return try { sdf.parse(dateStr)?.time ?: 0L } catch (e: Exception) { 0L }
    }
}
