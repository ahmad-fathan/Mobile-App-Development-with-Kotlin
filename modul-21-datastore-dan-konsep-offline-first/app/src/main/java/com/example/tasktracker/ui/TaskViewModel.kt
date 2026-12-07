package com.example.tasktracker.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tasktracker.data.local.TaskDatabase
import com.example.tasktracker.data.remote.RetrofitClient
import com.example.tasktracker.data.repository.TaskRepository
import com.example.tasktracker.data.repository.TaskRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    private val isRefreshing = MutableStateFlow(true)
    private val offlineMessage = MutableStateFlow<String?>(null)

    val uiState: StateFlow<TaskUiState> = combine(
        repository.getAllTasks(), isRefreshing, offlineMessage
    ) { tasks, refreshing, message ->
        TaskUiState(
            tasks = tasks,
            isLoading = refreshing && tasks.isEmpty(),
            offlineMessage = message
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        TaskUiState()
    )

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            isRefreshing.value = true
            try {
                repository.refreshTasks()
                offlineMessage.value = null
            } catch (e: IOException) {
                offlineMessage.value = "You are offline. Showing saved tasks."
            } catch (e: HttpException) {
                offlineMessage.value = "Server error. Showing saved tasks."
            } finally {
                isRefreshing.value = false
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as Application
                val dao = TaskDatabase.getDatabase(app).taskDao()
                TaskViewModel(TaskRepositoryImpl(dao, RetrofitClient.api))
            }
        }
    }
}
