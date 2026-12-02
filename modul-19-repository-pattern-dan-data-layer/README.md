# TodoAppRepository

Source code for "Repository Pattern and Data Layer" (Pengembangan Aplikasi Bergerak). The code is identical to the deck, the modul, and the videos.

This project continues the TodoApp from "REST APIs, JSON, and Retrofit". The ViewModel no longer calls `RetrofitClient.api`; it gets its data from a `TodoRepository`.

## Open and run

1. Android Studio: **File > Open**, choose this folder (`modul-19-repository-pattern-dan-data-layer`), wait for Gradle Sync.
2. Run on an emulator. The app loads 200 tasks from JSONPlaceholder.
3. Turn on airplane mode and tap **Retry**: "No internet connection" appears.

## Structure

```
app/src/main/java/com/example/todoapp/
  MainActivity.kt                       calls TodoScreen()
  data/model/Todo.kt
  data/remote/TodoApiService.kt         @GET("todos")
  data/remote/RetrofitClient.kt         creates Retrofit once
  data/remote/TodoRemoteDataSource.kt   talks to the API only
  data/repository/TodoRepository.kt     interface (the promise)
  data/repository/TodoRepositoryImpl.kt real repository, uses the remote data source
  data/repository/FakeTodoRepository.kt three fixed tasks, no internet needed
  ui/TodoUiState.kt                     Loading, Success, Error
  ui/TodoViewModel.kt                   takes a TodoRepository; companion Factory
  ui/TodoScreen.kt                      viewModel(factory = TodoViewModel.Factory)
  ui/theme/
```

## Try the fake repository

In `TodoViewModel.Factory`, replace the three lines inside `initializer { }` with:

```kotlin
TodoViewModel(FakeTodoRepository())
```

Run with airplane mode on: the three fake tasks still appear. Switch it back to `TodoRepositoryImpl` afterwards.

## Test scenarios

| Scenario | Repository in the Factory | Expected result |
| --- | --- | --- |
| 1. Normal run | `TodoRepositoryImpl` | 200 tasks from the server |
| 2. Airplane mode | `TodoRepositoryImpl` | "No internet connection" and Retry |
| 3. Airplane mode | `FakeTodoRepository` | 3 fake tasks, no error |

## Versions

Same toolchain as the TodoApp project (AGP 9.3.2, Kotlin 2.4.10, Compose BOM 2026.08.00, Retrofit 3.0.0 + converter-gson). No new dependency. The application id is `com.example.todoapp.repository`, so it installs next to the Retrofit TodoApp instead of replacing it.
