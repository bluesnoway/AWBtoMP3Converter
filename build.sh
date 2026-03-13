#!/bin/bash

# AWB to MP3 Converter Build Script
# This script builds the Android APK

echo "Building AWB to MP3 Converter..."

# Clean previous builds
echo "Cleaning previous builds..."
./gradlew clean

# Build debug APK
echo "Building debug APK..."
./gradlew assembleDebug

if [ $? -eq 0 ]; then
    echo "Build successful!"
    echo "Debug APK location: app/build/outputs/apk/debug/app-debug.apk"
    
    # List APK file
    ls -la app/build/outputs/apk/debug/app-debug.apk
    
    # Optional: Build release APK
    read -p "Do you want to build release APK? (y/n): " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        echo "Building release APK..."
        ./gradlew assembleRelease
        
        if [ $? -eq 0 ]; then
            echo "Release APK location: app/build/outputs/apk/release/app-release.apk"
            ls -la app/build/outputs/apk/release/app-release.apk
        fi
    fi
else
    echo "Build failed!"
    exit 1
fi

echo "Build process completed."