package com.example.tasktracker.data.repository

import com.example.tasktracker.data.local.Task
import com.example.tasktracker.data.local.TaskDao

class TaskRepositoryImpl(
    private val dao: TaskDao
) : TaskRepository {
    override fun getAllTasks() = dao.getAllTasks()
    override suspend fun addTask(title: String) =
        dao.insert(Task(title = title))
    override suspend fun toggleDone(task: Task) =
        dao.update(task.copy(isDone = !task.isDone))
    override suspend fun deleteTask(task: Task) =
        dao.delete(task)
}
