# Dockerfile for building Android APK
FROM openjdk:11-jdk

# Install Android SDK
RUN apt-get update && apt-get install -y \
    wget \
    unzip \
    git \
    curl \
    && rm -rf /var/lib/apt/lists/*

# Set environment variables
ENV ANDROID_SDK_ROOT /opt/android-sdk
ENV ANDROID_HOME /opt/android-sdk
ENV PATH ${PATH}:${ANDROID_HOME}/tools:${ANDROID_HOME}/tools/bin:${ANDROID_HOME}/platform-tools

# Download and install Android SDK
RUN mkdir -p ${ANDROID_HOME} && cd ${ANDROID_HOME} && \
    wget -q https://dl.google.com/android/repository/commandlinetools-linux-9477386_latest.zip -O cmdline-tools.zip && \
    unzip -q cmdline-tools.zip && \
    rm cmdline-tools.zip && \
    mv cmdline-tools tools

# Accept licenses
RUN yes | ${ANDROID_HOME}/tools/bin/sdkmanager --licenses

# Install Android SDK components
RUN ${ANDROID_HOME}/tools/bin/sdkmanager \
    "platforms;android-34" \
    "build-tools;34.0.0" \
    "platform-tools" \
    "extras;android;m2repository" \
    "extras;google;m2repository"

# Install Gradle
RUN wget -q https://services.gradle.org/distributions/gradle-8.1.0-bin.zip -O gradle.zip && \
    unzip -q gradle.zip -d /opt && \
    rm gradle.zip && \
    ln -s /opt/gradle-8.1.0/bin/gradle /usr/bin/gradle

WORKDIR /app

# Copy project files
COPY . .

# Build APK
RUN ./gradlew assembleDebug

# The built APK will be at /app/app/build/outputs/apk/debug/app-debug.apk