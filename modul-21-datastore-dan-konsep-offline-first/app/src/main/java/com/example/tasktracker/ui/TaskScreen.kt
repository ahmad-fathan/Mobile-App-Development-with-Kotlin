package com.example.tasktracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tasktracker.data.local.Task

@Composable
fun TaskRoute(
    viewModel: TaskViewModel = viewModel(factory = TaskViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    TaskScreen(uiState = uiState)
}

@Composable
fun TaskScreen(uiState: TaskUiState) {
    Column(Modifier.fillMaxSize()) {
        uiState.offlineMessage?.let { OfflineBanner(it) }
        when {
            uiState.isLoading -> CircularProgressIndicator(Modifier.padding(16.dp))
            uiState.tasks.isEmpty() ->
                Text("No saved tasks yet", Modifier.padding(16.dp))
            else -> TaskList(uiState.tasks)
        }
    }
}

@Composable
fun OfflineBanner(message: String) {
    Text(
        text = message,
        color = Color(0xFF4A3B00),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFE8A3))
            .padding(12.dp)
    )
}

@Composable
fun TaskList(tasks: List<Task>) {
    LazyColumn {
        items(tasks, key = { it.id }) { task ->
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = task.isDone, onCheckedChange = null)
                Text(task.title, Modifier.padding(start = 12.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskScreenOfflinePreview() {
    TaskScreen(
        uiState = TaskUiState(
            tasks = listOf(
                Task(id = 1, title = "Read chapter 5"),
                Task(id = 2, title = "Quiz prep", isDone = true)
            ),
            isLoading = false,
            offlineMessage = "You are offline. Showing saved tasks."
        )
    )
}
