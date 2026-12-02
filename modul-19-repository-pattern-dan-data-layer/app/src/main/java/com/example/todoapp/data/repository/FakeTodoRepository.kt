package com.example.todoapp.data.repository

import com.example.todoapp.data.model.Todo

class FakeTodoRepository : TodoRepository {
    override suspend fun getTodos(): List<Todo> = listOf(
        Todo(1, 1, "Read chapter 3", false),
        Todo(1, 2, "Submit lab report", true),
        Todo(1, 3, "Prepare for the quiz", false)
    )
}
