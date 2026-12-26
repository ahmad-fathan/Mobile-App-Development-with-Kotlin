package com.example.tasktracker

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TaskUiState(
    val title: String = "",
    val tasks: List<Task> = emptyList(),
    val errorMessage: String? = null
)

class TaskViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()
    private var nextId = 1

    fun onTitleChange(newTitle: String) {
        // Simpan teks baru dan hapus pesan error lama
        _uiState.update { it.copy(title = newTitle, errorMessage = null) }
    }

    fun addTask() {
        val title = _uiState.value.title.trim()
        val error = TaskRules.titleError(title)
        if (error != null) {
            _uiState.update { it.copy(errorMessage = error) }
            return
        }
        val task = Task(id = nextId++, title = title)
        _uiState.update {
            it.copy(title = "", tasks = it.tasks + task)
        }
    }

    fun toggleTask(id: Int) {
        // Membalik status isDone hanya untuk tugas dengan id tersebut
        _uiState.update { state ->
            state.copy(tasks = state.tasks.map {
                if (it.id == id) it.copy(isDone = !it.isDone) else it
            })
        }
    }
}
