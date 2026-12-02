package com.example.todoapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.todoapp.data.remote.RetrofitClient
import com.example.todoapp.data.remote.TodoRemoteDataSource
import com.example.todoapp.data.repository.TodoRepository
import com.example.todoapp.data.repository.TodoRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class TodoViewModel(
    private val repository: TodoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        loadTodos()
    }

    fun loadTodos() {
        _uiState.value = TodoUiState.Loading
        viewModelScope.launch {
            try {
                val todos = repository.getTodos()
                _uiState.value = TodoUiState.Success(todos)
            } catch (e: IOException) {
                _uiState.value = TodoUiState.Error("No internet connection")
            } catch (e: HttpException) {
                _uiState.value = TodoUiState.Error("Server error: ${e.code()}")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val remoteDataSource = TodoRemoteDataSource(RetrofitClient.api)
                val repository = TodoRepositoryImpl(remoteDataSource)
                TodoViewModel(repository)
            }
        }
    }
}
