# AttachmentTaskTracker

Source code for "Device Features: Permission, Media, and Location" (Pengembangan Aplikasi Bergerak). The code follows the deck and the modul.

## Open and run

1. Android Studio: **File > Open**, choose the `AttachmentTaskTracker` folder, wait for Gradle Sync.
2. Run on an emulator. The screen shows **Task Attachments** with **Take Photo**, **Gallery**, and **Add Current Location**.
3. Tap **Take Photo**: the system asks for camera permission. Tap **Allow**, the camera opens, take a photo, and the photo appears.
4. Tap **Gallery**: the Photo Picker opens with no permission dialog. Pick an image.
5. Tap **Add Current Location**: choose **Precise** or **Approximate**, and the coordinates appear.

Set the emulator location first: **Extended Controls** (three dots) > **Location**.

## Permission scenarios

| Scenario | Steps | Expected result |
|---|---|---|
| Denied once | Take Photo > **Don't allow** | Reason text under the buttons; Gallery still works |
| Denied permanently | Deny twice, then Take Photo again | Text + **Open Settings** button |
| Recovered | Open Settings > Permissions > Camera > Allow, then go back | Message disappears (rechecked on resume) |
| Approximate location | Add Current Location > **Approximate** | Coordinates still shown |
| Location off | Turn device location off, then Add Current Location | "Location unavailable. Turn it on and try again." |

To reset a permission: Settings > Apps > Task Tracker > Permissions, or uninstall and install again.

## Structure

```
app/src/main/java/com/example/tasktracker/
  MainActivity.kt                       Scaffold + AttachmentRoute()
  data/LocationRepository.kt            FusedLocationProviderClient, suspend getCurrentLocation()
  ui/attachment/AttachmentUiState.kt    PermissionStatus, TaskPhoto (Camera | Gallery), AttachmentUiState
  ui/attachment/PermissionUtils.kt      hasPermission, hasLocationPermission, shouldExplain, openAppSettings
  ui/attachment/AttachmentViewModel.kt  statusFrom, photo/location results, onResumeCheck, Factory
  ui/attachment/AttachmentScreen.kt     AttachmentRoute (launchers) -> AttachmentScreen -> PhotoPreview, PermissionMessage (+ Previews)
  ui/theme/Theme.kt                     TaskTrackerTheme
```

## Versions

Same toolchain as DataStoreTaskTracker (AGP 9.3.2 with built-in Kotlin, Kotlin 2.4.10, Compose BOM 2026.08.00), plus Coil 3.3.0, play-services-location 21.3.0, and kotlinx-coroutines-play-services 1.10.2.

Note: this project shares the applicationId `com.example.tasktracker` with the earlier modules, so installing it replaces them on the emulator.
