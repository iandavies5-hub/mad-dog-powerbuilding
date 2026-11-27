# Mad Dog Powerbuilding — Android app

A native Android app around the Mad Dog Powerbuilding tracker. The whole program
(the page in `app/src/main/assets/index.html`) runs offline, and the training log
is stored on the phone.

## Build the APK with GitHub (no Android Studio needed)

1. Create a new **private** repository on GitHub.
2. Upload the contents of this folder, including the hidden `.github` folder and
   `app/maddog.keystore`. With git:
   ```
   git init && git add . && git commit -m "Mad Dog Powerbuilding"
   git branch -M main
   git remote add origin https://github.com/<you>/<repo>.git
   git push -u origin main
   ```
3. In the repo open **Actions → Build Android app**. A build starts on every push
   (or press **Run workflow**). It takes about 3–5 minutes.
4. Open the finished run and download **mad-dog-powerbuilding-apk** under Artifacts.
   It is a zip that holds `app-release.apk`.

## Build with Android Studio instead

Open this folder in Android Studio, let it sync, then
**Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
Studio offers to create a Gradle wrapper if it asks.

## Install on the phone

1. Copy `app-release.apk` to the phone (or download the artifact zip on the phone and unzip it).
2. Tap it. Android asks to allow installs from that app (Files / Chrome) — allow it.
3. Tap **Install**. Play Protect may warn about an unknown developer; choose
   **More details → Install anyway**.

## Updating

Change `app/src/main/assets/index.html`, bump `versionCode` in `app/build.gradle.kts`,
push, and install the new APK over the old one. Your log is kept because every build
is signed with the same key, `app/maddog.keystore`. **Don't lose or replace that file**
— an APK signed with a different key can't update the app, and uninstalling it erases the log.

## Backups

Setup → Your data → **Back up to file** opens Android's save screen; choose **Drive**
in the side menu to save straight to Google Drive. **Restore from file** opens the
picker, where Drive is listed too.

## Notes

- Keep the repository private: the signing key password is in `app/build.gradle.kts`.
- Fonts load from Google Fonts when online; offline, the app falls back to the
  phone's own font.
- Account sync from the Claude version isn't available in the app; use backups.
