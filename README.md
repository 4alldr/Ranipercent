# Percentage Split Calculator (Android)

A simple Android app that splits a total amount among multiple people based on
a percentage assigned to each person.

## How it works
1. Enter the **Total Amount**.
2. Tap **+ Add Person** to add rows (starts with 2 by default).
3. For each person, enter a **Name** and their **% share**.
4. Tap **Calculate** — each row's amount = `total * percentage / 100`.
5. A live "Remaining %" label shows how far you are from 100% as you type.
   If the percentages don't add up to 100%, you still get results, but a
   warning toast lets you know.
6. Tap the ✕ icon on any row to remove that person.

## Project structure
```
PercentageSplitApp/
├── build.gradle                 (project-level)
├── settings.gradle
├── gradle.properties
└── app/
    ├── build.gradle              (app-level, dependencies)
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/example/percentagesplit/
        │   └── MainActivity.kt    (all app logic)
        └── res/
            ├── layout/
            │   ├── activity_main.xml
            │   └── item_person.xml
            └── values/
                ├── strings.xml
                └── themes.xml
```

## Option A — Get a ready-made APK with zero installs (recommended)

This repo includes a GitHub Actions workflow (`.github/workflows/build-apk.yml`)
that builds the APK in the cloud for you. You just need a free GitHub account.

1. Go to [github.com](https://github.com) and sign up if you don't have an account.
2. Click the **+** icon (top right) → **New repository**. Name it anything
   (e.g. `percentage-split-app`), keep it **Public** or **Private**, click **Create repository**.
3. On the new repo's page, click **uploading an existing file** (or use "Add file" → "Upload files").
4. Unzip `PercentageSplitApp.zip` on your computer, then drag the **entire contents**
   of the `PercentageSplitApp` folder into the upload box (make sure `.github` folder
   comes along — some file explorers hide dot-folders, so if it doesn't appear, unhide
   hidden files first).
5. Click **Commit changes**.
6. Click the **Actions** tab at the top of the repo. You'll see a workflow run
   start automatically (or click **Run workflow** if it doesn't).
7. Wait ~2–4 minutes for it to finish (green checkmark).
8. Click into the finished run → scroll to **Artifacts** → download
   **PercentageSplit-debug-apk**. It downloads as a `.zip` — unzip it to get
   `app-debug.apk`.
9. Send that APK file to your phone (email it to yourself, upload to Google
   Drive, or use a USB cable) and open it there — see "Installing on your phone" below.

## Option B — Build it yourself in Android Studio
1. Open **Android Studio** (Hedgehog/Iguana or newer recommended).
2. `File > Open` and select the `PercentageSplitApp` folder.
3. Let Gradle sync (it will download dependencies automatically).
4. Click **Run ▶** on an emulator, or go to **Build > Build Bundle(s)/APK(s) > Build APK(s)**
   to get a `.apk` file directly in `app/build/outputs/apk/debug/`.

No extra setup needed — it's a self-contained Kotlin + ViewBinding project,
no third-party backend or API keys required.

## Installing the APK on your phone
Android blocks installs from outside the Play Store by default, so:
1. Transfer `app-debug.apk` to your phone (email, Google Drive, USB, etc.) and open it from your Files app.
2. Android will show a prompt like "For your security, your phone is not allowed to install unknown apps from this source." Tap **Settings**, then enable **Allow from this source** for the app you're installing from (e.g. Files, Chrome, Gmail).
3. Go back and tap **Install**.
4. Open the app — it's called **Percentage Split**.

This debug APK is unsigned/self-signed for testing — that's why Android shows
the "unknown source" warning; it's expected and safe for an app you built yourself.

## Customizing
- Change starting row count in `MainActivity.onCreate()` (currently adds 2 rows).
- Currency formatting uses the device's locale (`NumberFormat.getCurrencyInstance`).
- Colors/theme live in `res/values/themes.xml`.
