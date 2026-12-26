package com.example.tasktracker.data

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat

const val CHANNEL_ID = "task_channel"

fun showNotification(
    context: Context, title: String, text: String
) {
    val manager = context.getSystemService(NotificationManager::class.java)

    // 1. Buat channel
    val channel = NotificationChannel(
        CHANNEL_ID, "Task updates", NotificationManager.IMPORTANCE_DEFAULT
    )
    manager.createNotificationChannel(channel)

    // 2. Susun notification
    val notification = NotificationCompat
        .Builder(context, CHANNEL_ID)
        .setSmallIcon(android.R.drawable.ic_dialog_info)
        .setContentTitle(title)
        .setContentText(text)
        .build()

    // 3. Tampilkan
    manager.notify(1, notification)
}
