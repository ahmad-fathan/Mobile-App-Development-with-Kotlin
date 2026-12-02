package com.example.tasktracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tasktracker.data.local.Task

@Composable
fun TaskRoute(
    viewModel: TaskViewModel =
        viewModel(factory = TaskViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TaskScreen(
        uiState = uiState,
        onAdd = viewModel::addTask,
        onToggle = viewModel::toggleDone,
        onDelete = viewModel::deleteTask
    )
}

@Composable
fun TaskScreen(
    uiState: TaskUiState,
    onAdd: (String) -> Unit,
    onToggle: (Task) -> Unit,
    onDelete: (Task) -> Unit
) {
    var input by rememberSaveable { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("New task") },
                modifier = Modifier.weight(1f)
            )
            Button(onClick = { onAdd(input); input = "" }) { Text("Add") }
        }
        when {
            uiState.isLoading -> CircularProgressIndicator()
            uiState.tasks.isEmpty() -> Text("No tasks yet")
            else -> TaskList(uiState.tasks, onToggle, onDelete)
        }
    }
}

@Composable
fun TaskList(
    tasks: List<Task>,
    onToggle: (Task) -> Unit,
    onDelete: (Task) -> Unit
) {
    LazyColumn {
        items(tasks, key = { it.id }) { task ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = task.isDone,
                    onCheckedChange = { onToggle(task) }
                )
                Text(task.title, Modifier.weight(1f))
                IconButton(onClick = { onDelete(task) }) {
                    Icon(Icons.Default.Delete, "Delete")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskScreenPreview() {
    TaskScreen(
        uiState = TaskUiState(
            tasks = listOf(
                Task(id = 1, title = "Read chapter 5"),
                Task(id = 2, title = "Quiz prep", isDone = true)
            ),
            isLoading = false
        ),
        onAdd = {}, onToggle = {}, onDelete = {}
    )
}
