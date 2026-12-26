package com.example.tasktracker

data class Task(
    val id: Int,
    val title: String,
    val isDone: Boolean = false
)

object TaskRules {
    // Mengembalikan pesan error, atau null jika judul valid
    fun titleError(title: String): String? = when {
        title.isBlank() -> "Title cannot be empty"
        title.length > 30 -> "Title is too long"
        else -> null
    }

    // Menghitung tugas yang belum selesai
    fun remainingCount(tasks: List<Task>): Int =
        tasks.count { !it.isDone }
}
