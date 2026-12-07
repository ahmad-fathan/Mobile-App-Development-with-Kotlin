package com.example.tasktracker.ui

import com.example.tasktracker.data.local.Task

data class TaskUiState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = true,
    val offlineMessage: String? = null
)
