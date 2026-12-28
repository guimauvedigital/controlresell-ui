# controlresell-ui

Compose Multiplatform component library of ControlResell (Android, iOS, desktop, JS, Wasm). Components and usage: [ui.controlresell.com](https://ui.controlresell.com).

```kotlin
implementation("com.controlresell:ui:0.3.0") // then wrap your app in ControlResellTheme { }
```

The targets above are those of `main`: the published 0.3.0 has no Wasm target and still ships `iosX64`.

```
./gradlew build             # build and test every target
./gradlew desktopStoriesRun # the stories (also jsBrowserStoriesDevelopmentRun, wasmJsBrowserStoriesDevelopmentRun)
```
