# FluencySpark Pro — Offline Android APK Project

This repository automatically compiles **FluencySpark Pro** (`com.fluencyspark.pro`) into a 100% offline Android `.apk` using **Capacitor 6** and **GitHub Actions**.

## Project Structure

```text
fluencyspark-pro/
├── .github/
│   └── workflows/
│       └── build-apk.yml          # Automated cloud APK builder
├── android-overrides/
│   ├── AndroidManifest.xml        # Portrait lock, TTS & CSV picker queries
│   └── MainActivity.java          # Native Android TTS bridge & WebView hardening
├── assets/
│   ├── icon-foreground.png        # 1024x1024 Adaptive Icon foreground (66% safe zone)
│   ├── icon-background.png        # 1024x1024 Adaptive Icon background
│   ├── icon-only.png              # 1024x1024 Combined app icon
│   ├── splash.png                 # 2732x2732 Light splash screen
│   └── splash-dark.png            # 2732x2732 Dark splash screen
├── www/
│   └── index.html                 # Patched offline-ready FluencySpark Pro app
├── capacitor.config.json          # App Name, Package ID & Splash config
└── package.json                   # Capacitor 6 & Text-to-Speech dependencies
```

## How to Build Your APK (No Coding Required)

1. Open the **Actions** tab at the top of this GitHub repository.
2. Click **Build FluencySpark Pro APK** on the left sidebar.
3. Click **Run workflow** -> **Run workflow** (green button).
4. Wait ~3 minutes until you see a green checkmark.
5. Click the completed run, scroll down to **Artifacts**, and download **FluencySpark-Pro-APK**.
6. Unzip the download to get `FluencySparkPro.apk`, transfer it to your Android phone, and install!
