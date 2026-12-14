package com.example.tasktracker.ui.attachment

import android.graphics.Bitmap
import android.net.Uri

// Empat keadaan izin: belum diminta, diberikan, ditolak, dan ditolak permanen
// (Android berhenti menampilkan dialog setelah dua kali ditolak)
enum class PermissionStatus { NotRequested, Granted, Denied, PermanentlyDenied }

// Sumber foto bisa dua: Bitmap dari kamera atau Uri dari galeri
sealed interface TaskPhoto {
    data class FromCamera(val bitmap: Bitmap) : TaskPhoto
    data class FromGallery(val uri: Uri) : TaskPhoto
}

data class AttachmentUiState(
    val photo: TaskPhoto? = null,
    val cameraStatus: PermissionStatus = PermissionStatus.NotRequested,
    val locationText: String? = null,
    val locationStatus: PermissionStatus = PermissionStatus.NotRequested,
    val isLoadingLocation: Boolean = false,
    val message: String? = null
)
