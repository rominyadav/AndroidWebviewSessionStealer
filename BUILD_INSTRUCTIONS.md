# How to Build and Run the Vulnerable App

## Prerequisites
1. **Android Studio** - Download from https://developer.android.com/studio
2. **Android SDK** - Install via Android Studio
3. **Android Emulator** or physical device

## Quick Setup Steps

### 1. Open Project in Android Studio
```
1. Open Android Studio
2. Click "Open an existing project"
3. Navigate to: VulnerableApp folder
4. Click OK
```

### 2. Build the App
```
1. Wait for Gradle sync to complete
2. Click Build > Make Project
3. Or use: Ctrl+F9
```

### 3. Run the App
```
1. Create Android Virtual Device (AVD):
   - Tools > AVD Manager
   - Create Virtual Device
   - Choose Pixel 4 (API 30+)

2. Run the app:
   - Click Run button (green triangle)
   - Or use: Shift+F10
   - Select your emulator/device
```

## Alternative: Command Line Build

### If you have Android SDK installed:
```bash
cd "VulnerableApp"
./gradlew assembleDebug
./gradlew installDebug
```

## Demo Flow
1. App opens showing "Banking Portal"
2. Type username/password
3. Watch real-time data theft in the display
4. Toast notification shows "Session stolen!"
5. Check Android logs for stolen data

## Troubleshooting
- **Gradle sync fails**: Update Android Gradle Plugin
- **App crashes**: Check Android version (min API 21)
- **WebView blank**: Enable JavaScript in emulator settings

## For Presentation
- Use large screen/projector
- Enable "Show taps" in Developer Options
- Keep Android Studio open to show logs
- Have backup APK file ready