# Faarsaa Cuuphaa

![Version](https://img.shields.io/badge/version-1.2.4-blue.svg)
![Target SDK](https://img.shields.io/badge/Target_SDK-37-green.svg)
![Min SDK](https://img.shields.io/badge/Min_SDK-24-orange.svg)
![Platform](https://img.shields.io/badge/platform-Android-lightgrey.svg)


Faarsaa Cuuphaa is an Android application designed to provide religious lyrics and hymns (Faarsaa). The app features a modern user interface built with View Binding, Material Components, and Jetpack Navigation.

## Features

- **Hymn Collection**: Access a wide range of religious lyrics categorized for easy navigation.
- **Modern UI**: Clean and intuitive interface with Edge-to-Edge support.
- **Theme Support**: Customizable themes managed via `ThemeManager`.
- **Navigation**: seamless transitions between Home, Others, and More sections using Jetpack Navigation.
- **Dual Ad Integration**: Optimized revenue through AdMob and Unity Ads fallback.
- **App Open Ads**: Professional splash experience with AdMob App Open ads.

## Project Structure

- `app/src/main/java`: Contains the core logic, including Activities, Fragments, and Utility classes.
- `app/src/main/res`: Contains layouts, strings, and other resources.
- `utils/`: Includes `AdManager`, `AppOpenManager`, and `ThemeManager` for handling specialized app functions.

## Technical Details

- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 37 (Android 15)
- **Language**: Java / Kotlin (Build scripts)
- **Build System**: Gradle 9.3.1
- **Architecture**: MVVM / Fragment-based Navigation

## How to Build

1. Clone the repository.
2. Open the project in Android Studio (Ladybug or newer recommended).
3. Ensure you have the Android SDK 37 installed.
4. Build the project using `./gradlew assembleDebug`.

## Advertising Integration

The app uses a hybrid approach for advertisements:
- **Primary**: Google AdMob (Banner, Interstitial, Rewarded, Native, App Open).
- **Secondary/Fallback**: Unity Ads.

## Version History

- **Current Version**: 1.2.4 (Build 7)
- See [CHANGELOG.md](file:///D:/AndroidStudioProjects/FaarsaaCuuphaa/CHANGELOG.md) for full details.


---
Developed by BeckyTech.
