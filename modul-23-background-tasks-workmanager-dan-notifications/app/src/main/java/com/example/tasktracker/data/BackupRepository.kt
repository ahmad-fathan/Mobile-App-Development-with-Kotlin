package com.example.tasktracker.data

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BackupRepository(context: Context) {
    private val workManager = WorkManager.getInstance(context)

    val backupState: Flow<WorkInfo.State?> =
        workManager.getWorkInfosForUniqueWorkFlow("backup")
            .map { list -> list.firstOrNull()?.state }

    fun startBackup() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val request = OneTimeWorkRequestBuilder<BackupWorker>()
            .setConstraints(constraints)
            .build()

        workManager.enqueueUniqueWork(
            "backup", ExistingWorkPolicy.KEEP, request
        )
    }
}
