package com.example.simplenotes

import android.app.Application
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.simplenotes.presentation.worker.NotificationWorker
import dagger.hilt.android.HiltAndroidApp
import java.util.Calendar
import java.util.concurrent.TimeUnit

@HiltAndroidApp
class NoteApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        setupDailyReminder()
    }

    private fun setupDailyReminder() {
        // Tính toán độ trễ (delay) từ lúc mở app cho đến đúng 7h00 sáng ngày hôm sau
        val currentDate = Calendar.getInstance()
        val dueDate = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 7) // Đặt lại thành 7 giờ sáng theo yêu cầu
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
        }
        
        if (dueDate.before(currentDate)) {
            dueDate.add(Calendar.HOUR_OF_DAY, 24)
        }
        
        val timeDiff = dueDate.timeInMillis - currentDate.timeInMillis

        // Lên lịch Worker chạy lặp lại mỗi 24 tiếng (hằng ngày)
        val dailyWorkRequest = PeriodicWorkRequestBuilder<NotificationWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(timeDiff, TimeUnit.MILLISECONDS)
            .build()

        // Giao việc cho hệ thống WorkManager của Android
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "DailyReminderWork",
            androidx.work.ExistingPeriodicWorkPolicy.UPDATE,
            dailyWorkRequest
        )
    }
}
