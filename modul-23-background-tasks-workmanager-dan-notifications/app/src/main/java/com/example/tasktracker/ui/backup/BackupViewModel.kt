package com.example.tasktracker.ui.backup

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tasktracker.data.BackupRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class BackupViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = BackupRepository(app)

    val uiState: StateFlow<BackupUiState> =
        repository.backupState
            .map { state -> toUiState(state) }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                BackupUiState()
            )

    fun startBackup() {
        repository.startBackup()
    }
}
