package com.example.todoapp.data.remote

import com.example.todoapp.data.model.Todo

class TodoRemoteDataSource(
    private val api: TodoApiService
) {
    suspend fun getTodos(): List<Todo> = api.getTodos()
}
