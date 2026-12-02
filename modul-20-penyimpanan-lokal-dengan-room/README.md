# RoomTaskTracker

Source code for "Local Storage with Room" (Pengembangan Aplikasi Bergerak). The code is identical to the deck and the modul.

## Open and run

1. Android Studio: **File > Open**, choose the `RoomTaskTracker` folder, wait for Gradle Sync.
2. Run on an emulator. The first screen shows "No tasks yet".
3. Add three tasks, tick one, swipe the app away from Recents, open it again: the tasks are still there.
4. Optional: View > Tool Windows > App Inspection > Database Inspector, open `task_database` > `tasks`.

## Structure

```
app/src/main/java/com/example/tasktracker/
  MainActivity.kt                 calls TaskRoute()
  data/local/                     Task (Entity), TaskDao, TaskDatabase
  data/repository/                TaskRepository, TaskRepositoryImpl
  ui/                             TaskUiState, TaskViewModel, TaskScreen (Route, Screen, List, Preview)
```

## Versions

Same toolchain as the TodoApp project (AGP 9.3.2 with built-in Kotlin, Kotlin 2.4.10, Compose BOM 2026.08.00), plus Room 2.8.4 and KSP 2.3.13. If Sync asks for a newer KSP or Room patch version, accepting it is fine.
