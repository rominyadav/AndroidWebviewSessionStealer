# Build Android App in VS Code

## Setup (One-time)

### 1. Set Android SDK Path
Since you have Android Studio installed, find your SDK path:
```
Default location: C:\Users\[USERNAME]\AppData\Local\Android\Sdk
```

### 2. Set Environment Variables
Add to your system PATH:
```
ANDROID_HOME=C:\Users\[USERNAME]\AppData\Local\Android\Sdk
PATH=%PATH%;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools
```

### 3. Install VS Code Extensions
- Android iOS Emulator
- Gradle for Java

## Build Commands

### Open Terminal in VS Code (Ctrl+`)

### 1. Build APK
```bash
cd "VulnerableApp"
gradlew.bat assembleDebug
```

### 2. Install on Device/Emulator
```bash
gradlew.bat installDebug
```

### 3. Build and Install (One Command)
```bash
gradlew.bat build installDebug
```

## Quick Alternative

### Use Android Studio for Building Only:
1. Open Android Studio
2. Open the VulnerableApp folder
3. Build > Generate Signed Bundle/APK
4. Choose APK > Debug
5. APK will be in: `app/build/outputs/apk/debug/`

### Then use VS Code for editing code files

## Troubleshooting
- **gradlew not recognized**: Run `chmod +x gradlew` (if on Linux/Mac)
- **SDK not found**: Check ANDROID_HOME path
- **Build fails**: Open project in Android Studio first to download dependencies