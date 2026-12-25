# Dark Mode

[![CI](https://github.com/halilozel1903/DarkMode/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/DarkMode/actions/workflows/ci.yml)

A small Android app that switches between a light theme, a dark theme and the setting of the phone, and remembers the choice. Written in Kotlin with Jetpack Compose and Material 3, in English and Turkish.

## Screenshots

| Light | Dark |
| :---: | :---: |
| <img src="docs/screenshots/light.png" width="220" alt="Light"> | <img src="docs/screenshots/dark.png" width="220" alt="Dark"> |

## How it works

1. [`ThemePreferences`](app/src/main/java/com/halil/ozel/darkmode/ThemePreferences.kt) stores the choice with DataStore and reports it as a `Flow`.
2. [`MainViewModel`](app/src/main/java/com/halil/ozel/darkmode/MainViewModel.kt) turns the flow into state. The state is `null` until the choice is read, so the app never flashes in the wrong theme.
3. [`MainActivity`](app/src/main/java/com/halil/ozel/darkmode/MainActivity.kt) picks the colors, and passes the same decision to `enableEdgeToEdge` for the icons of the status bar.

Android 12 and newer take the colors from the wallpaper. Older versions use the color schemes in [`Theme.kt`](app/src/main/java/com/halil/ozel/darkmode/Theme.kt).

To add a theme, add an entry to [`ThemeMode`](app/src/main/java/com/halil/ozel/darkmode/ThemeMode.kt). The screen shows it by itself.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/DarkMode.git
cd DarkMode
./gradlew installDebug
```

## License

MIT, see [LICENSE](LICENSE).
