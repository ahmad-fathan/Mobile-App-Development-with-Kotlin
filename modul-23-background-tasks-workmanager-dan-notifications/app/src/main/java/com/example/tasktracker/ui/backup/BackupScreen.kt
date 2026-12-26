package com.example.tasktracker.ui.backup

import android.Manifest.permission.POST_NOTIFICATIONS
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun BackupScreen(uiState: BackupUiState, onBackupClick: () -> Unit) {
    Column(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Backup Tasks", fontSize = 28.sp)
        Text(uiState.message)
        Button(onClick = onBackupClick) {
            Text("Back Up Now")
        }
    }
}

@Composable
fun BackupRoute(viewModel: BackupViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        viewModel.startBackup()   // untuk kedua jawaban
    }

    BackupScreen(
        uiState = uiState,
        onBackupClick = { launcher.launch(POST_NOTIFICATIONS) }
    )
}
