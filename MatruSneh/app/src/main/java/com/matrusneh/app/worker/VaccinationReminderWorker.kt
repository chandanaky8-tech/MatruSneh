package com.matrusneh.app.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.*
import com.matrusneh.app.R
import com.matrusneh.app.database.AppDatabase
import com.matrusneh.app.ui.CheckupActivity
import java.util.concurrent.TimeUnit

class VaccinationReminderWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    companion object {
        const val CHANNEL_ID = "matru_sneh_reminders"
        const val WORK_NAME = "vaccination_reminder"

        fun schedule(context: Context) {
            val request = PeriodicWorkRequestBuilder<VaccinationReminderWorker>(
                1, TimeUnit.DAYS
            ).setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
                    .build()
            ).build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                request
            )
        }
    }

    override suspend fun doWork(): Result {
        val db = AppDatabase.getInstance(applicationContext)
        val nextDate = db.checkupDao().getNextCheckupDate(System.currentTimeMillis())

        if (nextDate != null) {
            val diff = nextDate - System.currentTimeMillis()
            val daysLeft = (diff / (1000 * 60 * 60 * 24)).toInt()
            if (daysLeft in 0..3) {
                showNotification(daysLeft)
            }
        }
        return Result.success()
    }

    private fun showNotification(daysLeft: Int) {
        val notificationManager =
            applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Matru Sneh Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Health checkup and vaccination reminders"
            }
            notificationManager.createNotificationChannel(channel)
        }

        val intent = Intent(applicationContext, CheckupActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            applicationContext, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val message = when (daysLeft) {
            0 -> "ಇಂದು ನಿಮ್ಮ ತಪಾಸಣೆ ಇದೆ! (Your checkup is TODAY!)"
            1 -> "ನಾಳೆ ನಿಮ್ಮ ತಪಾಸಣೆ ಇದೆ! (Checkup TOMORROW)"
            else -> "$daysLeft ದಿನಗಳಲ್ಲಿ ತಪಾಸಣೆ ($daysLeft days until checkup)"
        }

        val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_health)
            .setContentTitle("ಮಾತೃಸ್ನೇಹ - Matru Sneh")
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1001, notification)
    }
}
