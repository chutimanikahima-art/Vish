# HIMA Board v4.0 — Premium App Redesign

## v4.0 updates
- Redesigned the HIMA Board app home experience with animated hero entrance and quick navigation shortcuts.
- Added a dedicated Developer Info page and a third bottom navigation destination.
- Added animated app logo interaction and polished app information cards.
- Preserved the existing keyboard layout and typing features.
- Reworked the keyboard HIMA logo tap animation: floating heart particles and animated text, with no colored popup card or background panel.
- Improved emoji favorite refresh by reopening the emoji library after the rebuilt keyboard view is attached.
- Hardened clipboard text retrieval and unified clipboard paste handling, including pending Singlish text.
- Existing live wallpaper, RGB border, color selectors, keyboard sizing, clock, calculator, and theme features remain in the project.

## Build with GitHub Actions
Push this project to your existing GitHub repository and open **Actions** to download the APK artifact after the workflow completes.

## Update your existing Termux project
1. Extract this ZIP and copy the project files over your existing `~/Vish` folder. Keep the `.git` folder.
2. In Termux run:
```sh
cd ~/Vish
git add .
git commit -m "HIMA Board v4.0 app redesign"
git push
```
3. Open GitHub → **Actions** and check the APK build.

## Notes
- The on-keyboard layout has intentionally not been redesigned.
- Clipboard history is limited by Android's system clipboard access; the app supports the current copied text plus locally pinned clips.
