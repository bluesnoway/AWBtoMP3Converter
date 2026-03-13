# AWB to MP3 Converter - Android Application

A simple Android application that converts AWB (Adaptive Multi-Rate Wideband) audio files to MP3 format using FFmpeg.

## Features

- Select AWB audio files from device storage
- Convert AWB to MP3 format
- View conversion progress
- Share converted MP3 files
- Simple and intuitive user interface

## Requirements

- Android 5.0 (API level 21) or higher
- Storage permissions (read/write)
- Audio recording permission (for FFmpeg compatibility)

## Installation

### Option 1: Build from source

1. Clone or download this project
2. Open the project in Android Studio
3. Build the project (Build > Make Project)
4. Run on an emulator or physical device

### Option 2: Install APK directly

You can find the pre-built APK in the `app/build/outputs/apk/` directory after building.

## How to Use

1. **Launch the app** - Open the AWB to MP3 Converter app
2. **Select AWB file** - Click "Select AWB File" button and choose an AWB audio file
3. **Convert to MP3** - Click "Convert to MP3" button to start the conversion
4. **Share MP3 file** - After successful conversion, click "Share MP3 File" to share the converted file

## Technical Details

### Libraries Used

1. **FFmpeg** (`com.arthenica:mobile-ffmpeg-full:4.4.LTS`) - Audio conversion engine
2. **Kotlin Coroutines** - For asynchronous operations
3. **PermissionX** - Simplified permission handling
4. **AndroidX libraries** - Modern Android development

### Conversion Process

The app uses FFmpeg with the following parameters for conversion:
```
-i [input_file.awb] -acodec libmp3lame -ab 192k -ar 44100 -ac 2 [output_file.mp3]
```

### File Storage

- Input files: Selected from device storage
- Output files: Saved to `Music/AWBtoMP3/` directory
- File naming: `converted_[timestamp].mp3`

## Permissions

The app requires the following permissions:

1. **READ_EXTERNAL_STORAGE** - To read AWB files
2. **WRITE_EXTERNAL_STORAGE** - To save MP3 files
3. **RECORD_AUDIO** - Required by FFmpeg for audio processing
4. **MANAGE_EXTERNAL_STORAGE** - For Android 11+ compatibility

## Troubleshooting

### Common Issues

1. **"Cannot access file" error**
   - Ensure storage permissions are granted
   - Try selecting the file again

2. **Conversion fails**
   - Check if the input file is a valid AWB file
   - Ensure sufficient storage space
   - Check FFmpeg logs for detailed error information

3. **App crashes on startup**
   - Clear app data and restart
   - Reinstall the app

### FFmpeg Error Codes

- `0`: Success
- `1`: General error
- `255`: Cancelled by user

## Building the APK

To build a release APK:

```bash
cd AWBtoMP3Converter
./gradlew assembleRelease
```

The APK will be generated at:
`app/build/outputs/apk/release/app-release.apk`

## Testing

The app includes basic unit tests. To run tests:

```bash
./gradlew test
```

## License

This project is open source and available under the MIT License.

## Support

For issues or feature requests, please create an issue in the project repository.

## Acknowledgments

- FFmpeg team for the powerful multimedia framework
- Android developer community
- Open source contributors