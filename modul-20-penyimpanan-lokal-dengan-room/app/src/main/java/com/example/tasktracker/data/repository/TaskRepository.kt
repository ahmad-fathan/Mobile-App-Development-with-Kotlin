package com.example.tasktracker.data.repository

import com.example.tasktracker.data.local.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getAllTasks(): Flow<List<Task>>
    suspend fun addTask(title: String)
    suspend fun toggleDone(task: Task)
    suspend fun deleteTask(task: Task)
}
