# BackupTaskTracker

Source code for "Background Tasks, WorkManager, and Notifications" (Pengembangan Aplikasi Bergerak). The code follows the deck and the modul.

## Open and run

1. Android Studio: **File > Open**, choose this folder, wait for Gradle Sync.
2. Run on an emulator with Android 13 or above.
3. Tap **Back Up Now** and tap **Allow** in the notification dialog.
4. Press Home. After about 5 seconds the notification **Backup finished** appears.

## Situations to test

| Try this | Expected result |
|---|---|
| Tap with internet on | "Backing up...", then a notification |
| Turn on airplane mode, then tap | "Waiting to start". Turn it off and the backup begins |
| Tap, then swipe the app away | The notification still arrives |
| Tap, then choose **Don't allow** | "Backup finished" on the screen, but no notification |

See the queue in **App Inspection > Background Task Inspector**. To reset the permission: Settings > Apps > Backup Task Tracker > Permissions, or uninstall and install again.

## Structure

```
app/src/main/java/com/example/tasktracker/
  MainActivity.kt                   Scaffold + BackupRoute()
  data/Notifications.kt             showNotification(): channel, build, notify
  data/BackupWorker.kt              CoroutineWorker, the upload is simulated with delay()
  data/BackupRepository.kt          constraint, WorkRequest, unique work, backupState
  ui/backup/BackupUiState.kt        BackupUiState + toUiState()
  ui/backup/BackupViewModel.kt      AndroidViewModel, uiState, startBackup()
  ui/backup/BackupScreen.kt         BackupScreen (stateless) + BackupRoute (permission)
  ui/theme/Theme.kt                 TaskTrackerTheme
```

Flow: Screen > ViewModel > Repository > WorkManager > Worker > Notification.

## Versions

Same toolchain as the earlier modules (AGP 9.3.2 with built-in Kotlin, Kotlin 2.4.10, Compose BOM 2026.08.00), plus WorkManager 2.12.0. `minSdk` is 26 because notification channels start from API 26.

The applicationId is `com.example.backuptasktracker`, so installing this app does not replace the earlier Task Tracker apps.
