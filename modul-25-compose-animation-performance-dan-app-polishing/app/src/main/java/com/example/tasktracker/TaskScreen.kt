package com.example.tasktracker

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

// Menghubungkan ViewModel dengan layar
@Composable
fun TaskRoute(
    modifier: Modifier = Modifier,
    viewModel: TaskViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TaskScreen(
        uiState = uiState,
        onToggle = { id -> viewModel.toggleTask(id) },
        onRetry = { viewModel.loadTasks() },
        modifier = modifier
    )
}

// Memudarkan loading menjadi isi layar
@Composable
fun TaskScreen(
    uiState: TaskUiState,
    onToggle: (Int) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Crossfade(
        targetState = uiState.isLoading,
        modifier = modifier.fillMaxSize(),
        label = "loading"
    ) { loading ->
        if (loading) {
            LoadingState()
        } else {
            TaskContent(uiState, onToggle, onRetry)
        }
    }
}

// Memilih tampilan: error, kosong, atau daftar tugas
@Composable
fun TaskContent(
    uiState: TaskUiState,
    onToggle: (Int) -> Unit,
    onRetry: () -> Unit
) {
    when {
        uiState.errorMessage != null ->
            ErrorState(uiState.errorMessage, onRetry)
        uiState.tasks.isEmpty() -> EmptyState()
        else -> TaskList(uiState.tasks, onToggle)
    }
}

@Composable
fun LoadingState() {
    CenteredColumn {
        CircularProgressIndicator()
        Text("Loading tasks...")
    }
}

@Composable
fun EmptyState() {
    CenteredColumn {
        Text("No tasks yet", style = MaterialTheme.typography.titleMedium)
        Text("Add your first task to get started")
    }
}

@Composable
fun ErrorState(message: String, onRetry: () -> Unit) {
    CenteredColumn {
        Text(message, style = MaterialTheme.typography.titleMedium)
        Button(onClick = onRetry) {
            Text("Try again")
        }
    }
}

// Kolom di tengah layar, dipakai oleh tiga tampilan di atas
@Composable
fun CenteredColumn(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        content()
    }
}
