# AWB to MP3 Converter - Project Structure

## Directory Structure

```
AWBtoMP3Converter/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/awbtomp3converter/
│   │   │   │   ├── MainActivity.kt          # Main activity with UI logic
│   │   │   │   └── FFmpegExecutor.kt        # FFmpeg wrapper class
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml    # Main UI layout
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml          # String resources
│   │   │   │   │   ├── colors.xml           # Color resources
│   │   │   │   │   └── themes.xml           # Theme definitions
│   │   │   │   └── xml/
│   │   │   │       ├── file_paths.xml       # File provider paths
│   │   │   │       ├── backup_rules.xml     # Backup rules
│   │   │   │       └── data_extraction_rules.xml
│   │   │   └── AndroidManifest.xml          # App manifest
│   │   └── test/                            # Unit tests
│   ├── build.gradle                         # App module build config
│   └── proguard-rules.pro                   # ProGuard rules
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── build.gradle                             # Project build config
├── settings.gradle                          # Project settings
├── gradlew                                  # Gradle wrapper (Unix)
├── gradlew.bat                              # Gradle wrapper (Windows)
├── README.md                                # Project documentation
├── PROJECT_STRUCTURE.md                     # This file
├── build.sh                                 # Build script
└── test_awb_conversion.py                   # Test script
```

## Key Files Description

### 1. MainActivity.kt
- **Purpose**: Main entry point of the application
- **Features**:
  - File selection using Android's file picker
  - FFmpeg conversion in background thread
  - Progress display and status updates
  - MP3 file sharing functionality
- **Key Methods**:
  - `selectAudioFile()`: Opens file picker
  - `convertToMp3()`: Starts conversion process
  - `shareMp3File()`: Shares converted file

### 2. FFmpegExecutor.kt
- **Purpose**: Wrapper around FFmpeg library
- **Features**:
  - FFmpeg command execution
  - Async conversion support
  - Logging and statistics callbacks
- **Dependency**: `com.arthenica:mobile-ffmpeg-full:4.4.LTS`

### 3. activity_main.xml
- **Purpose**: User interface layout
- **Components**:
  - File selection button
  - Convert button
  - Progress bar
  - Status text views
  - Share button

### 4. AndroidManifest.xml
- **Purpose**: Application configuration
- **Key Permissions**:
  - `READ_EXTERNAL_STORAGE`
  - `WRITE_EXTERNAL_STORAGE`
  - `RECORD_AUDIO`
  - `MANAGE_EXTERNAL_STORAGE`

### 5. app/build.gradle
- **Purpose**: Dependencies and build configuration
- **Key Dependencies**:
  - FFmpeg for Android
  - Kotlin Coroutines
  - PermissionX
  - AndroidX libraries

## Build Process

### Prerequisites
1. Android Studio (recommended) or command line tools
2. Java JDK 11 or higher
3. Android SDK

### Building with Android Studio
1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Click "Run" or press Shift+F10

### Building from Command Line
```bash
# Make gradlew executable
chmod +x gradlew

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Or use the build script
./build.sh
```

## Testing

### Unit Tests
Run unit tests with:
```bash
./gradlew test
```

### Manual Testing
1. Install the APK on an Android device/emulator
2. Grant required permissions
3. Select an AWB file
4. Convert to MP3
5. Verify the output file

## Deployment

### Debug APK
Location: `app/build/outputs/apk/debug/app-debug.apk`

### Release APK
Location: `app/build/outputs/apk/release/app-release.apk`

### Signing Release APK
For production release, you need to:
1. Create a keystore
2. Configure signing in `app/build.gradle`
3. Build signed APK

## Troubleshooting

### Common Issues

1. **FFmpeg not working**
   - Check FFmpeg library is included in dependencies
   - Verify FFmpeg initialization in `FFmpegExecutor.kt`

2. **Permission errors**
   - Ensure all permissions are requested and granted
   - Check AndroidManifest.xml permissions

3. **File access issues**
   - Verify storage permissions
   - Check file path handling in `MainActivity.kt`

4. **Build errors**
   - Clean project: `./gradlew clean`
   - Rebuild: `./gradlew build`
   - Check Android Studio for specific error messages

## Customization

### Changing Conversion Settings
Modify the FFmpeg command in `MainActivity.kt`:
```kotlin
val command = arrayOf(
    "-i", inputPath,
    "-acodec", "libmp3lame",
    "-ab", "192k",      // Change bitrate here
    "-ar", "44100",     // Change sample rate here
    "-ac", "2",         // Change channels here
    outputFile.absolutePath
)
```

### Adding New Features
1. **Batch conversion**: Modify `MainActivity.kt` to handle multiple files
2. **Audio editing**: Add FFmpeg commands for trimming, normalizing, etc.
3. **Format support**: Extend to support more audio formats
4. **Cloud storage**: Add integration with Google Drive, Dropbox, etc.

## Performance Considerations

1. **Memory usage**: Conversion happens in background thread
2. **Storage**: Output files are saved to external storage
3. **Battery**: FFmpeg operations are CPU-intensive
4. **Network**: No network operations required

## Security Considerations

1. **File access**: Only accesses user-selected files
2. **Permissions**: Minimal required permissions
3. **Data**: No data collection or transmission
4. **Storage**: Files remain on device only