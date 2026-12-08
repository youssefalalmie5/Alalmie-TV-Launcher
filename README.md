# Alalmie TV Launcher

Android Studio starter project for a landscape Android TV-style home launcher.

## Features in this first build
- Registers as an Android HOME launcher (user chooses it as the default Home app).
- Also appears in the normal app drawer / launcher list.
- Dark black-and-gold starter interface.
- Discovers launchable apps and opens them by remote/keyboard OK or click.
- Touchscreen is optional; intended for D-pad navigation.

## Build
1. Open this folder in Android Studio (Giraffe or newer).
2. Allow Gradle sync and install the Android SDK Platform 35 if prompted.
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Install the generated APK, then press Home and choose **Alalmie TV Launcher**.

## Important compatibility notes
- Some Android TV/box firmware restricts app discovery or prevents third-party HOME apps.
- Android 11+ package visibility rules and vendor firmware can affect which apps appear.
- The app does not change the device's system settings or force itself as default.
- Test on the target TV before distributing. The current project is a starter version, not a certified Android TV product.
