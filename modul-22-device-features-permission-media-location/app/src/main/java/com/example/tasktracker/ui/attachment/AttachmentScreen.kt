package com.example.tasktracker.ui.attachment

import android.Manifest
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage

// AttachmentRoute menyimpan state (launcher, Context, Activity).
// AttachmentScreen hanya menerima uiState dan lambda, sehingga bisa dipreview.
@Composable
fun AttachmentRoute(
    viewModel: AttachmentViewModel = viewModel(factory = AttachmentViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val activity = LocalActivity.current

    // Dibuat lebih dulu agar callback izin dapat langsung membuka kamera
    val takePhotoLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap -> viewModel.onPhotoTaken(bitmap) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        viewModel.onCameraPermissionResult(
            granted, activity.shouldExplain(Manifest.permission.CAMERA)
        )
        if (granted) takePhotoLauncher.launch(null)
    }

    val pickImageLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> viewModel.onImagePicked(uri) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        // approximate ATAU precise sudah cukup
        val granted = results.values.any { it }
        viewModel.onLocationPermissionResult(
            granted,
            activity.shouldExplain(Manifest.permission.ACCESS_COARSE_LOCATION)
        )
    }

    // Pengguna bisa mengubah izin di Settings saat aplikasi di latar belakang
    LifecycleResumeEffect(Unit) {
        viewModel.onResumeCheck(
            cameraGranted = context.hasPermission(Manifest.permission.CAMERA),
            locationGranted = context.hasLocationPermission()
        )
        onPauseOrDispose { }
    }

    AttachmentScreen(
        uiState = uiState,
        onTakePhoto = {
            if (context.hasPermission(Manifest.permission.CAMERA)) {
                takePhotoLauncher.launch(null)
            } else {
                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        },
        onPickImage = {
            pickImageLauncher.launch(
                PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageOnly
                )
            )
        },
        onAddLocation = {
            if (context.hasLocationPermission()) {
                viewModel.fetchLocation()
            } else {
                locationPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        },
        onOpenSettings = { context.openAppSettings() }
    )
}

const val CAMERA_REASON = "A photo shows your finished work. " +
    "You can still pick a photo from the gallery."
const val LOCATION_REASON = "Location shows where the task was done. " +
    "You can still type the place yourself."

@Composable
fun AttachmentScreen(
    uiState: AttachmentUiState,
    onTakePhoto: () -> Unit,
    onPickImage: () -> Unit,
    onAddLocation: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Task Attachments", style = MaterialTheme.typography.headlineSmall)

        PhotoPreview(uiState.photo)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onTakePhoto) { Text("Take Photo") }
            OutlinedButton(onClick = onPickImage) { Text("Gallery") }
        }
        PermissionMessage(uiState.cameraStatus, CAMERA_REASON, onOpenSettings)

        HorizontalDivider()
        Button(
            onClick = onAddLocation,
            enabled = !uiState.isLoadingLocation
        ) { Text("Add Current Location") }

        if (uiState.isLoadingLocation) CircularProgressIndicator()
        uiState.locationText?.let { Text("Location: $it") }

        PermissionMessage(uiState.locationStatus, LOCATION_REASON, onOpenSettings)
        uiState.message?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}

// when pada TaskPhoto memaksa setiap kemungkinan ditangani
@Composable
fun PhotoPreview(photo: TaskPhoto?) {
    val imageModifier = Modifier.fillMaxWidth().height(200.dp)
    when (photo) {
        null -> Box(
            modifier = imageModifier
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) { Text("No photo yet") }

        is TaskPhoto.FromCamera -> Image(
            bitmap = photo.bitmap.asImageBitmap(),
            contentDescription = "Task photo",
            modifier = imageModifier,
            contentScale = ContentScale.Crop
        )

        is TaskPhoto.FromGallery -> AsyncImage(
            model = photo.uri,
            contentDescription = "Task photo",
            modifier = imageModifier,
            contentScale = ContentScale.Crop
        )
    }
}

// Satu composable untuk kamera dan lokasi; hanya teks alasannya yang berbeda
@Composable
fun PermissionMessage(
    status: PermissionStatus,
    reason: String,
    onOpenSettings: () -> Unit
) {
    when (status) {
        PermissionStatus.Denied -> Text(reason)
        PermissionStatus.PermanentlyDenied -> Column {
            Text("$reason Permission is off. Allow it in Settings.")
            TextButton(onClick = onOpenSettings) { Text("Open Settings") }
        }
        else -> Unit
    }
}

@Preview(showBackground = true)
@Composable
fun AttachmentScreenPreview() {
    AttachmentScreen(
        uiState = AttachmentUiState(
            cameraStatus = PermissionStatus.Denied,
            locationText = "-7.68791, 110.41276"
        ),
        onTakePhoto = {},
        onPickImage = {},
        onAddLocation = {},
        onOpenSettings = {}
    )
}

@Preview(showBackground = true)
@Composable
fun AttachmentScreenPermanentlyDeniedPreview() {
    AttachmentScreen(
        uiState = AttachmentUiState(cameraStatus = PermissionStatus.PermanentlyDenied),
        onTakePhoto = {},
        onPickImage = {},
        onAddLocation = {},
        onOpenSettings = {}
    )
}
