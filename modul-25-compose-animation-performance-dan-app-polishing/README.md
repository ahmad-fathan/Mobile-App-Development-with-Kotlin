# PolishedTaskTracker

Source code for "Compose Animation, Performance, and App Polishing" (Pengembangan Aplikasi Bergerak). The code is the same as Section 6 of the modul.

## Open and run

1. Android Studio: **File > Open**, choose this folder, wait for Gradle Sync.
2. Run on an emulator or a phone with an internet connection (the pictures come from picsum.photos).

## What to try

| Step | Expected result |
|---|---|
| Open the app | Loading appears, then fades into the task list |
| Tick a task | The card color changes smoothly |
| Tap **Show note** | The note opens and the cards below move down |
| Scroll down, then tap **Up** | The list returns to the top and the button disappears |
| Rotate the screen | Ticked tasks stay ticked |
| Turn on dark theme | All text is still readable |
| Turn off the internet, then reopen the app | Pictures shown before still appear (disk cache) |

## Structure

```
app/src/main/java/com/example/tasktracker/
  MainActivity.kt     Scaffold + TaskRoute()
  Task.kt             Task and 30 sample tasks
  TaskViewModel.kt    TaskUiState, loadTasks, toggleTask
  TaskCard.kt         animateColorAsState, AnimatedVisibility, AsyncImage
  TaskList.kt         LazyColumn with key and animateItem, derivedStateOf for the Up button
  TaskScreen.kt       TaskRoute, Crossfade, loading / empty / error states
  ui/theme/Theme.kt   TaskTrackerTheme
```

## Versions

Same toolchain as the earlier modules (AGP 9.3.2 with built-in Kotlin, Kotlin 2.4.10, Compose BOM 2026.08.00), plus Coil 3.3.0.

The applicationId is `com.example.polishedtasktracker`, so installing this app does not replace the earlier Task Tracker apps.
