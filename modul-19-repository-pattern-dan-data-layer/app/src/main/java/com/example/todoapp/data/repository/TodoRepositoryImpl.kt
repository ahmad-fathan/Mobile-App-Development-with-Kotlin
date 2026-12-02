package com.example.todoapp.data.repository

import com.example.todoapp.data.model.Todo
import com.example.todoapp.data.remote.TodoRemoteDataSource

class TodoRepositoryImpl(
    private val remoteDataSource: TodoRemoteDataSource
) : TodoRepository {
    override suspend fun getTodos(): List<Todo> =
        remoteDataSource.getTodos()
}
