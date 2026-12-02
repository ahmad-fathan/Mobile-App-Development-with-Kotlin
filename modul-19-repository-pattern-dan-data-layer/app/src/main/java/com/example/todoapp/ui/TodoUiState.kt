package com.example.todoapp.ui

import com.example.todoapp.data.model.Todo

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data class Success(
        val todos: List<Todo>
    ) : TodoUiState
    data class Error(
        val message: String
    ) : TodoUiState
}
