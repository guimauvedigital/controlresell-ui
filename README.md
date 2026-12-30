# controlresell-ui

Compose Multiplatform component library of ControlResell (Android, iOS, desktop, JS, Wasm). Components and usage: [ui.controlresell.com](https://ui.controlresell.com).

```kotlin
implementation("com.controlresell:ui:0.5.0") // then wrap your app in ControlResellTheme { }
```

From 0.5.0, `ControlResellTheme` follows the system's light or dark mode; pass `darkTheme = true` (or `false`) to force one. Components read color roles through `ControlResellTheme.colors`.

To adapt a screen to its width, read `ControlResellTheme.windowSize` (its `widthClass`: `Compact` below 600 dp, `Medium` below 840 dp, `Expanded` at 840 dp and above) or pick a value with `windowSizeValue(compact = …, expanded = …)`.

```
./gradlew build             # build and test every target
./gradlew desktopStoriesRun # the stories (also jsBrowserStoriesDevelopmentRun, wasmJsBrowserStoriesDevelopmentRun)
```

## Publishing

Publishing is done by hand, never from CI.

```
./gradlew publishToMavenLocal -PpkgDev                   # development on a branch or a pull request (consume with mavenLocal())
./gradlew publishAllPublicationsToPkgRepository -PpkgDev # private pkg registry, ONLY from main once everything is merged
./gradlew publishAndReleaseToMavenCentral                # Maven Central, about once a month, base version
```

With `-PpkgDev` the version is `<base>-dev.<yyyyMMddHHmm>` (UTC), for example `0.5.0-dev.202612301530`, so it never collides with a Central release.
The pkg repository is `https://pkg.guimauve.digital/maven2`, with the `pkgUsername` / `pkgPassword` Gradle properties (or `PKG_USERNAME` / `PKG_PASSWORD`).
Latest development version: read `maven-metadata.xml` under `com/controlresell/ui/` on that repository.

Publications are signed, so the signing keys must be configured on the machine. `-PpkgDev` cannot be combined with a Maven Central task, and two publications in the same minute give the same version.
