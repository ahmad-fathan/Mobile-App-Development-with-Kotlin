package com.example.tasktracker

data class Task(
    val id: Int,
    val title: String,
    val note: String,
    val isDone: Boolean,
    val imageUrl: String
)

// Data contoh: 30 tugas dengan gambar dari internet
val sampleTasks = List(30) { index ->
    val number = index + 1
    Task(
        id = number,
        title = "Task $number",
        note = "This is the note for task $number.",
        isDone = false,
        imageUrl = "https://picsum.photos/seed/$number/200"
    )
}
