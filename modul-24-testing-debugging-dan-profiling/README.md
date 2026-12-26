# TestingTaskTracker

Source code for "Testing, Debugging, and Profiling" (Pengembangan Aplikasi Bergerak). The code follows the deck and the modul.

## Open and run

1. Android Studio: **File > Open**, choose this folder, wait for Gradle Sync.
2. Run on an emulator. Type a title, tap **Add**, and tick the task.

## Run the tests

| Tests | Folder | How to run |
|---|---|---|
| `TaskRulesTest`, `TaskViewModelTest` | `test/` | Green triangle next to the class, or `./gradlew test`. No emulator needed |
| `TaskScreenTest` | `androidTest/` | Start an emulator first, then the green triangle, or `./gradlew connectedAndroidTest` |

## Structure

```
app/src/main/java/com/example/tasktracker/
  MainActivity.kt         Scaffold + TaskRoute()
  TaskRules.kt            Task, titleError(), remainingCount()
  TaskViewModel.kt        TaskUiState, onTitleChange(), addTask(), toggleTask()
  TaskScreen.kt           TaskScreen (stateless), TaskList, TaskRoute
  ui/theme/Theme.kt       TaskTrackerTheme
app/src/test/java/com/example/tasktracker/
  TaskRulesTest.kt        4 unit tests, including the 30 and 31 character limits
  TaskViewModelTest.kt    3 unit tests
app/src/androidTest/java/com/example/tasktracker/
  TaskScreenTest.kt       2 Compose UI tests
```

The project holds the correct version of the code. The log messages, the crash, and the slow `heavyCalculation()` from the debugging and profiling sections are added by the students while they follow the modul.

## Versions

Same toolchain as the earlier modules (AGP 9.3.2 with built-in Kotlin, Kotlin 2.4.10, Compose BOM 2026.08.00), plus JUnit 4.13.2.

The applicationId is `com.example.testingtasktracker`, so installing this app does not replace the earlier Task Tracker apps.
