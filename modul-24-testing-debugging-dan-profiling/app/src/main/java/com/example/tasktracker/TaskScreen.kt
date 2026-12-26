package com.example.tasktracker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TaskScreen(
    uiState: TaskUiState,
    onTitleChange: (String) -> Unit,
    onAddClick: () -> Unit,
    onToggle: (Int) -> Unit
) {
    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = uiState.title,
            onValueChange = onTitleChange,
            label = { Text("Task title") },
            modifier = Modifier.testTag("titleInput")   // nama tetap untuk test
        )
        uiState.errorMessage?.let { Text(it, color = Color.Red) }
        Button(onClick = onAddClick) { Text("Add") }
        if (uiState.tasks.isEmpty()) Text("No tasks yet")
        else TaskList(uiState.tasks, onToggle)
    }
}

@Composable
fun TaskList(tasks: List<Task>, onToggle: (Int) -> Unit) {
    LazyColumn {
        items(tasks, key = { it.id }) { task ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = task.isDone, onCheckedChange = { onToggle(task.id) })
                Text(task.title)
            }
        }
    }
}

@Composable
fun TaskRoute(viewModel: TaskViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    TaskScreen(
        uiState = uiState,
        onTitleChange = viewModel::onTitleChange,
        onAddClick = viewModel::addTask,
        onToggle = viewModel::toggleTask
    )
}
