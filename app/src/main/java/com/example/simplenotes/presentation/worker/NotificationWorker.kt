package com.example.simplenotes.presentation.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.simplenotes.data.database.NoteDatabase
import com.example.simplenotes.presentation.MainActivity
import kotlinx.coroutines.flow.first
import java.util.Calendar

import com.example.simplenotes.data.database.NoteEntity
import kotlinx.serialization.json.Json
import com.example.simplenotes.domain.model.Reminder

// Sử dụng CoroutineWorker để có thể truy cập Database (suspend function) chạy nền
class NotificationWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val database = NoteDatabase.getInstance(applicationContext)
        Log.d("NotificationWorker", "WorkManager started running!")
        // Dùng Dispatchers.IO để an toàn khi truy cập Database
        val notes: List<NoteEntity> = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            database.noteDao().getAllNotes().first() // Lấy dữ liệu 1 lần
        }
        
        // Lấy thời gian bắt đầu và kết thúc của ngày hôm nay
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        val startOfDay = calendar.timeInMillis
        
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        val endOfDay = calendar.timeInMillis

        // Đếm xem hôm nay có bao nhiêu ghi chú có báo thức
        var tasksToday = 0
        notes.forEach { note ->
            if (!note.isDeleted) {
                // Parse chuỗi JSON thành List<Reminder>
                val reminders = try {
                    Json.decodeFromString<List<Reminder>>(note.remindersJson)
                } catch (e: Exception) {
                    emptyList<Reminder>()
                }

                val hasTaskToday = reminders.any { reminder ->
                    reminder.time in startOfDay..endOfDay
                }
                if (hasTaskToday) tasksToday++
            }
        }

        // Nếu có việc cần làm hôm nay, bắn thông báo nhắc nhở hằng ngày
        Log.d("NotificationWorker", "Tasks found for today: $tasksToday")
        if (tasksToday > 0) { // Đã trả lại logic chuẩn: Có task mới thông báo
            showDailySummaryNotification(tasksToday)
        }

        return Result.success()
    }

    private fun showDailySummaryNotification(taskCount: Int) {
        val notificationManager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channelId = "daily_reminder_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Nhắc nhở hằng ngày (Tổng hợp)",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Thông báo tổng hợp các việc cần làm trong ngày"
            }
            notificationManager.createNotificationChannel(channel)
        }

        val intent = Intent(applicationContext, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(
            applicationContext,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(android.R.drawable.ic_menu_today)
            .setContentTitle("Chào buổi sáng! ☕")
            .setContentText("Hôm nay bạn có $taskCount ghi chú cần thực hiện.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT) // Đưa ưu tiên về mặc định, đỡ làm phiền
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setColor(0xFF4361EE.toInt())
            .build()

        notificationManager.notify(9999, notification) // ID cố định cho thông báo hằng ngày
    }
}