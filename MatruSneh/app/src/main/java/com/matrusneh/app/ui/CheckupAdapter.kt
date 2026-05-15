package com.matrusneh.app.ui

import android.graphics.Color
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.matrusneh.app.R
import com.matrusneh.app.model.Checkup
import com.matrusneh.app.util.DateUtils

class CheckupAdapter(
    private val onComplete: (Checkup) -> Unit,
    private val onDelete: (Checkup) -> Unit
) : ListAdapter<Checkup, CheckupAdapter.CheckupViewHolder>(DiffCallback()) {

    inner class CheckupViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvCheckupTitle)
        val tvDate: TextView = itemView.findViewById(R.id.tvCheckupDate)
        val tvDays: TextView = itemView.findViewById(R.id.tvDaysLeft)
        val tvNotes: TextView = itemView.findViewById(R.id.tvCheckupNotes)
        val btnComplete: Button = itemView.findViewById(R.id.btnComplete)
        val btnDelete: Button = itemView.findViewById(R.id.btnDeleteCheckup)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CheckupViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_checkup, parent, false)
        return CheckupViewHolder(view)
    }

    override fun onBindViewHolder(holder: CheckupViewHolder, position: Int) {
        val checkup = getItem(position)

        holder.tvTitle.text = checkup.title
        holder.tvDate.text = "📅 ${DateUtils.toDisplayDate(checkup.scheduledDate)}"

        val days = DateUtils.daysUntil(checkup.scheduledDate)
        holder.tvDays.text = when {
            checkup.isCompleted -> "✅ ಪೂರ್ಣ (Completed)"
            days < 0 -> "⚠️ ದಾಟಿದೆ (Overdue by ${-days} days)"
            days == 0 -> "🚨 ಇಂದೇ! (Today!)"
            days == 1 -> "⚡ ನಾಳೆ! (Tomorrow!)"
            else -> "🗓 $days ದಿನಗಳಲ್ಲಿ ($days days)"
        }
        holder.tvDays.setTextColor(
            when {
                checkup.isCompleted -> Color.parseColor("#388E3C")
                days <= 0 -> Color.parseColor("#B71C1C")
                days <= 3 -> Color.parseColor("#E65100")
                else -> Color.parseColor("#1565C0")
            }
        )

        if (checkup.notes.isNotEmpty()) {
            holder.tvNotes.visibility = View.VISIBLE
            holder.tvNotes.text = "📝 ${checkup.notes}"
        } else {
            holder.tvNotes.visibility = View.GONE
        }

        if (checkup.isCompleted) {
            holder.tvTitle.paintFlags = holder.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.btnComplete.isEnabled = false
            holder.btnComplete.text = "✅ Done"
        } else {
            holder.tvTitle.paintFlags = holder.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.btnComplete.isEnabled = true
            holder.btnComplete.text = "✓ ಪೂರ್ಣ"
            holder.btnComplete.setOnClickListener { onComplete(checkup) }
        }

        holder.btnDelete.setOnClickListener { onDelete(checkup) }
    }

    class DiffCallback : DiffUtil.ItemCallback<Checkup>() {
        override fun areItemsTheSame(oldItem: Checkup, newItem: Checkup) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Checkup, newItem: Checkup) = oldItem == newItem
    }
}
