# Hima Keyboard v4.0

A Kotlin-native Android keyboard with Sinhala + English typing, cute/default/developer keyboard styles, theme customization, clipboard and emoji tools, and a modern companion app UI.

## v4.0 update
- Renamed the app and project to **Hima Keyboard**.
- Added Home feature cards and a side menu for Home, Smart Tools, Settings, and Developer Info.
- Added a Smart Tools page with current battery charge, Android-reported battery health status, storage information, and clock/date.
- Added local reminder notifications with a time picker and custom reminder title.
- Added a three-item bottom navigation bar: Home, Tools, Settings.
- Kept the existing keyboard service, keyboard layouts, themes, wallpaper slideshow, clipboard, emoji and customization code.

## Notes
- Reminders are local to this phone. Notification permission is requested on Android 13 and newer.
- Android does not expose full battery health or full-device storage details consistently on every device. The app reports the information available to it and labels unavailable values accordingly.
- Reminder timing uses Android's inexact idle-friendly alarm API, so delivery can be delayed by battery-saving rules.

## Build with GitHub Actions
Push the project to the existing GitHub repository and open **Actions**. Download the `Hima-Keyboard-debug` artifact after the workflow completes.

## Update from Termux
1. Extract this ZIP and copy the project files into your existing `~/Vish` repository. Keep the existing `.git` directory.
2. In Termux run:

```sh
cd ~/Vish
git add .
git commit -m "Hima Keyboard v4.0 smart tools and modern UI"
git push origin main
```

3. Open GitHub → **Actions** and wait for the build to finish.


## Hima Keyboard 4.1 update
- Added a compact keyboard Quick Tools popup for battery charge, app-volume storage information, calculator, clipboard, emoji, snippets and clock.
- Replaced the keyboard-wide RGB border trail with a small floating heart animation on key taps.
- Updated the HIMA brand animation to floating text and hearts without a colored card background.
- Added smooth fade/slide transitions between app pages.
- Increased Android versionCode to 20 and versionName to 4.1.
