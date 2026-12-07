package com.example.tasktracker.data.repository

import com.example.tasktracker.data.local.Task
import com.example.tasktracker.data.local.TaskDao
import com.example.tasktracker.data.remote.TodoApiService
import kotlinx.coroutines.flow.Flow

class TaskRepositoryImpl(
    private val taskDao: TaskDao,          // lokal
    private val api: TodoApiService        // remote
) : TaskRepository {

    // Membaca: selalu dari database lokal
    override fun getAllTasks(): Flow<List<Task>> = taskDao.getAllTasks()

    // Menyegarkan: unduh dari server, simpan ke database
    override suspend fun refreshTasks() {
        val todos = api.getTodos()
        val tasks = todos.map { todo ->
            Task(id = todo.id, title = todo.title, isDone = todo.completed)
        }
        taskDao.insertAll(tasks)
    }

    override suspend fun addTask(title: String) =
        taskDao.insert(Task(title = title))

    override suspend fun toggleDone(task: Task) =
        taskDao.update(task.copy(isDone = !task.isDone))

    override suspend fun deleteTask(task: Task) =
        taskDao.delete(task)
}
