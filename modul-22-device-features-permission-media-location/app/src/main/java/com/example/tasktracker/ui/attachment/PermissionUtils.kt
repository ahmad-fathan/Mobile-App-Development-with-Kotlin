package com.example.tasktracker.ui.attachment

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

fun Context.hasPermission(permission: String): Boolean =
    ContextCompat.checkSelfPermission(this, permission) ==
        PackageManager.PERMISSION_GRANTED

// Lokasi perkiraan (coarse) sudah cukup untuk mencatat tempat tugas dikerjakan
fun Context.hasLocationPermission(): Boolean =
    hasPermission(Manifest.permission.ACCESS_COARSE_LOCATION) ||
        hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)

// true = masih boleh menjelaskan lalu meminta lagi; false = ditolak permanen
fun Activity?.shouldExplain(permission: String): Boolean =
    this != null &&
        ActivityCompat.shouldShowRequestPermissionRationale(this, permission)

fun Context.openAppSettings() {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", packageName, null)
    )
    startActivity(intent)
}
