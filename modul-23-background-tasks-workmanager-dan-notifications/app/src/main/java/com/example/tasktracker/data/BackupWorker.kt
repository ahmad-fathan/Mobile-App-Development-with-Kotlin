package com.example.tasktracker.data

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

class BackupWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        delay(5_000)   // pura-pura mengunggah tugas

        showNotification(
            applicationContext,
            "Backup finished",
            "Your tasks are safe."
        )
        return Result.success()
    }
}
