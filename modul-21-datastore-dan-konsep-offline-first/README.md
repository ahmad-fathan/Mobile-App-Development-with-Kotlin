# DataStoreTaskTracker

Source code for "DataStore and Offline-First Concepts" (Pengembangan Aplikasi Bergerak). The code follows the deck and the modul.

## Open and run

1. Android Studio: **File > Open**, choose the `DataStoreTaskTracker` folder, wait for Gradle Sync.
2. Run on an emulator with internet on. The **Tasks** tab downloads todos from JSONPlaceholder and saves them in Room.
3. Open the **Settings** tab, type a name, tap **Save name**, turn on **Dark mode**.
4. Swipe the app away from Recents and open it again: the theme is still dark and the greeting still uses the saved name.

## Offline-first scenarios

| Scenario | Steps | Expected result |
|---|---|---|
| Online | Run with internet on | Spinner, then the list; cache filled |
| Offline, cache filled | Airplane mode on, close and reopen the app | Saved list + "You are offline. Showing saved tasks." |
| Offline, never synced | Settings > Apps > Task Tracker > Storage > Clear storage while in airplane mode, then open the app | Banner + "No saved tasks yet" |

## Structure

```
app/src/main/java/com/example/tasktracker/
  MainActivity.kt                 theme from DataStore, bottom bar: Tasks | Settings
  data/SettingsDataStore.kt       Context.dataStore (top level, file "settings")
  data/SettingsRepository.kt      UserSettings, keys, read as Flow, write with edit()
  data/local/                     Task (Entity), TaskDao (+ insertAll REPLACE), TaskDatabase
  data/remote/                    Todo, TodoApiService, RetrofitClient
  data/repository/                TaskRepository, TaskRepositoryImpl (Room = single source of truth)
  ui/SettingsViewModel.kt         StateFlow<UserSettings> + Factory
  ui/SettingsScreen.kt            Switch, text field, Save button (+ Preview)
  ui/TaskUiState.kt               tasks, isLoading, offlineMessage
  ui/TaskViewModel.kt             combine(Room tasks, refresh state) -> StateFlow<TaskUiState>, refresh()
  ui/TaskScreen.kt                TaskRoute -> TaskScreen (stateless) -> OfflineBanner, TaskList (+ Preview)
  ui/theme/Theme.kt               TaskTrackerTheme(darkTheme)
```

The DataStore file is at `/data/data/com.example.tasktracker/files/datastore/settings.preferences_pb` (Device Explorer). The Room table can be checked with App Inspection > Database Inspector > `task_database` > `tasks`.

## Versions

Same toolchain as RoomTaskTracker (AGP 9.3.2 with built-in Kotlin, Kotlin 2.4.10, Compose BOM 2026.08.00, Room 2.8.4, KSP 2.3.13), plus Retrofit 3.0.0 (converter-gson) and DataStore Preferences 1.3.0.

Note: RoomTaskTracker and DataStoreTaskTracker share the applicationId `com.example.tasktracker`, so installing one replaces the other on the emulator.
