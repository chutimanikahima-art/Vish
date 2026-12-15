# HIMA Ecosystem v1.0 — Foundation

This repository contains two Android apps:

- `:app` — existing HIMA Board keyboard app (based on the supplied v4.0 source).
- `:admin` — HIMA Admin Editor foundation with a visual keyboard preview, basic advanced controls, and local draft saving.

## Current Admin Editor features
- Live QWERTY preview
- Key/background/text color palettes
- Key corner radius and height controls
- Key label size control
- Local draft save and restore
- Publish placeholder that clearly explains cloud setup is still required

## Build
The GitHub Actions workflow builds both debug APKs:
- `app/build/outputs/apk/debug/app-debug.apk`
- `admin/build/outputs/apk/debug/admin-debug.apk`

## Next milestone: secure cloud publishing
Firebase setup is intentionally not faked or hardcoded. To enable team publishing:
1. Create a Firebase project.
2. Register both Android application IDs:
   - `com.vish.keyboard`
   - `com.hima.admin`
3. Add Firebase configuration files for each app.
4. Enable Firebase Authentication (approved team accounts only).
5. Add Firestore and Storage rules so only users with an admin/team role can publish.
6. Store immutable design versions and a `publishedVersion` pointer.
7. Add keyboard-side sync with local cache and WorkManager / foreground refresh.

## Important
This milestone changes the project structure and adds the Admin Editor foundation. It does not yet provide real cloud publishing, team authentication, or remote keyboard auto-sync. The existing keyboard app is included as its own module and its keyboard service source is retained.
