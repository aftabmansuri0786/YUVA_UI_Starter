# YUVA UI — Android starter project

YUVA UI is a no-root Android customization app starter. This first build contains a bilingual (Hindi/English) Liquid Glass-inspired dashboard and feature entry cards.

## Requirements
- Android Studio Ladybug or newer
- JDK 17
- Android SDK Platform 35
- Gradle 8.9 (GitHub Actions workflow installs it)

## Open and build
1. Extract this ZIP.
2. Open the `YUVA_UI_Starter` folder in Android Studio.
3. Allow Gradle sync and install missing SDK components if prompted.
4. Run the `app` configuration on an Android device.
5. Build APK: Build > Build Bundle(s) / APK(s) > Build APK(s).

## GitHub build
Create a GitHub repository, upload these files, and push to `main`. The workflow at `.github/workflows/android.yml` builds a debug APK. Download it from the Actions run's Artifacts section.

## Planned modules
- Launcher / Home Screen
- Control Center
- Lock Screen customization
- Widgets
- Icon Studio
- Wallpaper Studio
- Theme engine and theme import/export

## Important platform limits
A normal, non-root Android app cannot replace every OEM system screen. Launcher, widgets, wallpaper, and app-owned overlay panels are feasible with appropriate user-granted permissions. Notification shade, Settings app, and secure lock-screen internals remain controlled by Android/OEM software. Feature availability can vary by manufacturer and Android version.

## Project identity
- App: YUVA UI
- Application ID: `com.yuvaui.customizer`
- Version: `1.0.0`
- Minimum Android: 8.0 (API 26)
- Compile/Target SDK: 35
