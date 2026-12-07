package com.example.tasktracker.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

// Top level file, di luar class apa pun: satu instance untuk seluruh aplikasi
val Context.dataStore: DataStore<Preferences>
    by preferencesDataStore(name = "settings")
