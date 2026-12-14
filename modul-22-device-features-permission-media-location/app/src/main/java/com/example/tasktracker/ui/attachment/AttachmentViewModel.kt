package com.example.tasktracker.ui.attachment

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tasktracker.data.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

// ViewModel tidak mengenal launcher, Activity, maupun Context: hanya Boolean,
// Bitmap, Uri, dan lokasi
class AttachmentViewModel(
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AttachmentUiState())
    val uiState: StateFlow<AttachmentUiState> = _uiState.asStateFlow()

    fun onCameraPermissionResult(granted: Boolean, canExplain: Boolean) {
        _uiState.update {
            it.copy(cameraStatus = statusFrom(granted, canExplain))
        }
    }

    fun onPhotoTaken(bitmap: Bitmap?) {
        if (bitmap == null) {
            _uiState.update { it.copy(message = "No photo was taken.") }
        } else {
            _uiState.update {
                it.copy(photo = TaskPhoto.FromCamera(bitmap), message = null)
            }
        }
    }

    fun onImagePicked(uri: Uri?) {
        if (uri != null) {
            _uiState.update {
                it.copy(photo = TaskPhoto.FromGallery(uri), message = null)
            }
        }
    }

    fun onLocationPermissionResult(granted: Boolean, canExplain: Boolean) {
        val status = statusFrom(granted, canExplain)
        _uiState.update { it.copy(locationStatus = status) }
        if (status == PermissionStatus.Granted) fetchLocation()
    }

    fun fetchLocation() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingLocation = true) }
            val location = locationRepository.getCurrentLocation()
            _uiState.update {
                it.copy(
                    isLoadingLocation = false,
                    locationText = location?.let { loc ->
                        // Locale.US: koordinat selalu memakai titik desimal
                        "%.5f, %.5f".format(Locale.US, loc.latitude, loc.longitude)
                    },
                    message = if (location == null) {
                        "Location unavailable. Turn it on and try again."
                    } else null
                )
            }
        }
    }

    fun onResumeCheck(cameraGranted: Boolean, locationGranted: Boolean) {
        _uiState.update {
            it.copy(
                cameraStatus = recheck(it.cameraStatus, cameraGranted),
                locationStatus = recheck(it.locationStatus, locationGranted)
            )
        }
    }

    private fun recheck(old: PermissionStatus, grantedNow: Boolean) = when {
        grantedNow -> PermissionStatus.Granted
        // izin dicabut di Settings
        old == PermissionStatus.Granted -> PermissionStatus.NotRequested
        else -> old
    }

    private fun statusFrom(granted: Boolean, canExplain: Boolean) = when {
        granted -> PermissionStatus.Granted
        canExplain -> PermissionStatus.Denied
        else -> PermissionStatus.PermanentlyDenied
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as Application
                AttachmentViewModel(LocationRepository(app))
            }
        }
    }
}
