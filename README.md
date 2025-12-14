# LiveData Example

A simple Android application demonstrating the usage of LiveData with Jetpack Compose.

## Overview

This project showcases how to integrate `MutableLiveData` with Jetpack Compose UI. The app displays a greeting message that updates when a button is clicked, demonstrating reactive data flow using LiveData observers.

## Features

- **LiveData Integration**: Demonstrates `MutableLiveData` usage in Android
- **Jetpack Compose UI**: Modern declarative UI using Compose
- **Reactive Updates**: UI automatically updates when LiveData values change
- **Material Design 3**: Uses Material3 components for a modern look

## Project Structure

```
app/src/main/java/demo/amjadkhan/livedata/
├── MainActivity.kt          # Main activity with LiveData implementation
└── ui/theme/               # Compose theme configuration
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

## How It Works

1. **LiveData Declaration**: A `MutableLiveData<String>` is declared in `MainActivity`
2. **Observer Setup**: The LiveData is observed using `observe()` method within a `LaunchedEffect`
3. **State Management**: Compose state is updated when LiveData values change
4. **User Interaction**: Clicking the button updates the LiveData value, triggering the observer

### Key Code Snippet

```kotlin
var _data = MutableLiveData<String>()

_data.observe(this@MainActivity, Observer { newValue ->
    currentData = newValue ?: "NA"
    println("New Value: $newValue")
})

Button(onClick = {
    _data.value = "Click me pressed"
}) {
    Text("Click Me")
}
```

## Requirements

- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Compile SDK**: 36
- **Kotlin**: 2.0.21
- **Java**: 11

## Dependencies

- AndroidX Core KTX
- Lifecycle Runtime KTX
- Jetpack Compose (BOM 2024.09.00)
- Material Design 3
- Activity Compose

## Building the Project

1. Clone or download this repository
2. Open the project in Android Studio
3. Sync Gradle files
4. Run the app on an emulator or physical device

## Usage

1. Launch the app
2. You'll see a greeting message: "Hello Android NA!"
3. Click the "Click Me" button
4. The message updates to: "Hello Android Click me pressed!"

## Architecture

This is a simple example demonstrating LiveData concepts. For production apps, consider:
- Using ViewModel to hold LiveData
- Implementing proper lifecycle-aware components
- Using StateFlow/Flow for more modern reactive patterns
- Following MVVM or MVI architecture patterns

## License

This is a simple example project for educational purposes.

