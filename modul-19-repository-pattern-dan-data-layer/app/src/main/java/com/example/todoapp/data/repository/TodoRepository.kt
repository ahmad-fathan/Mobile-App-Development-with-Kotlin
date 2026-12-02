package com.example.todoapp.data.repository

import com.example.todoapp.data.model.Todo

interface TodoRepository {
    suspend fun getTodos(): List<Todo>
}
