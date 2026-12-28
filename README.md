# controlresell-ui

Shared components library for Compose Multiplatform, used for ControlResell apps.

## Installation

To use this component library, add the following to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.controlresell:ui:0.3.0")
}
```

Supported targets: Android, iOS (`iosArm64`, `iosSimulatorArm64`), desktop (JVM), JS and Wasm (browser).

## Usage

First, wrap your application in a `ControlResellTheme`:

```kotlin
@Composable
fun App() {
    ControlResellTheme {
        // Your app content here
    }
}
```

Then, you can use the provided components.

## Storytale

- [View Storytale Web](https://ui.controlresell.com)

- Run the desktop app locally:

```
./gradlew desktopStoriesRun
```

- Run the web stories locally:

```
./gradlew jsBrowserStoriesDevelopmentRun
./gradlew wasmJsBrowserStoriesDevelopmentRun
```

The stories live in `ui/src/commonStories` and use [a maintained fork of Storytale](https://github.com/aryapreetam/storytale)
that supports Kotlin 2.4, until an official Storytale release does.

## Build

The project uses Kotlin 2.4, Compose Multiplatform 1.12 and Gradle 9, with every version in `gradle/libs.versions.toml`.

```
./gradlew build
```
