# AWB to MP3 Converter - Android Application

[![Build APK](https://github.com/bluesnoway/AWBtoMP3Converter/actions/workflows/build.yml/badge.svg)](https://github.com/bluesnoway/AWBtoMP3Converter/actions/workflows/build.yml)

A simple Android application that converts AWB (Adaptive Multi-Rate Wideband) audio files to MP3 format using FFmpeg.

## 📱 Features

- Select AWB audio files from device storage
- Convert AWB to MP3 format
- View conversion progress
- Share converted MP3 files
- Simple and intuitive user interface

## 📥 Download APK

### Latest Build
Download the latest APK from [GitHub Actions](https://github.com/bluesnoway/AWBtoMP3Converter/actions).

1. Go to the "Actions" tab
2. Click on the latest workflow run
3. Download the `awb-to-mp3-converter` artifact
4. Extract the APK file

### Direct Download
[Download APK](https://nightly.link/bluesnoway/AWBtoMP3Converter/workflows/build/main/awb-to-mp3-converter.zip)

## 🚀 Quick Start

### Installation
1. Download the APK file
2. Enable "Install from unknown sources" in Android settings
3. Install the APK
4. Grant necessary permissions

### Usage
1. Open the app
2. Click "Select AWB File"
3. Choose an AWB audio file
4. Click "Convert to MP3"
5. Wait for conversion to complete
6. Share the MP3 file if needed

## 🛠️ Build from Source

### Prerequisites
- Android Studio
- Android SDK
- Java JDK 11+

### Build Steps
```bash
# Clone the repository
git clone https://github.com/bluesnoway/AWBtoMP3Converter.git
cd AWBtoMP3Converter

# Build the APK
./gradlew assembleDebug

# The APK will be at:
# app/build/outputs/apk/debug/app-debug.apk
```

## 📋 Requirements

- Android 5.0 (API level 21) or higher
- Storage permissions (read/write)
- Audio recording permission

## 🔧 Technical Details

### Libraries Used
- FFmpeg (`com.arthenica:mobile-ffmpeg-full:4.4.LTS`)
- Kotlin Coroutines
- PermissionX
- AndroidX libraries

### Conversion Settings
The app uses FFmpeg with the following parameters:
```
-i [input.awb] -acodec libmp3lame -ab 192k -ar 44100 -ac 2 [output.mp3]
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For issues or questions:
1. Check the [Issues](https://github.com/bluesnoway/AWBtoMP3Converter/issues) page
2. Create a new issue if needed

## 🙏 Acknowledgments

- FFmpeg team for the powerful multimedia framework
- Android developer community
- Open source contributors