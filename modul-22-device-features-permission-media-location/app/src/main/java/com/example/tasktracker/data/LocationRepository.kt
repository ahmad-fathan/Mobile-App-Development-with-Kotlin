package com.example.tasktracker.data

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.tasks.await

class LocationRepository(context: Context) {

    private val client = LocationServices.getFusedLocationProviderClient(context)

    // Lapisan UI memeriksa izin sebelum memanggil fungsi ini. Jika izin dicabut
    // di tengah jalan, SecurityException ditangkap dan hasilnya null.
    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): Location? =
        try {
            client.getCurrentLocation(
                Priority.PRIORITY_BALANCED_POWER_ACCURACY, null
            ).await()
        } catch (e: SecurityException) {
            null
        }
}
