package com.example.tasktracker.ui.backup

import androidx.work.WorkInfo.State

data class BackupUiState(
    val message: String = "No backup yet"
)

fun toUiState(state: State?) = when (state) {
    null -> BackupUiState("No backup yet")
    State.ENQUEUED -> BackupUiState("Waiting to start")
    State.RUNNING -> BackupUiState("Backing up...")
    State.SUCCEEDED -> BackupUiState("Backup finished")
    else -> BackupUiState("Backup did not finish")
}
