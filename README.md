# HIMA Board v3.8

## v3.8 updates
- First launch asks whether the keyboard user prefers the Girl/Pink or Boy/Blue color profile; the choice can be changed later in Settings.
- Live keyboard wallpaper slideshow: select multiple gallery photos and the keyboard background rotates every 10 seconds while the keyboard is open.
- Slightly larger default letter keys and expanded keyboard height/key-size controls.
- HIMA logo tap now displays a more polished animated message: “I love you / chuti manika / himasha❤️vishath”.
- Improved emoji insertion so emojis commit cleanly after pending Singlish text; fixed the favorite-emoji refresh order.
- Improved clipboard text reading and paste handling, including pending Singlish text.
- Keeps the live clock and RGB keyboard border/color picker features.

## Build with GitHub Actions
Push this project to your existing GitHub repository and open **Actions** to download the APK artifact after the workflow completes.

## Update your existing Termux project
1. Extract this ZIP and copy the project files over your existing `~/Vish` folder. Keep the `.git` folder.
2. In Termux run:
```sh
cd ~/Vish
git add .
git commit -m "HIMA Board v3.8 live wallpaper and fixes"
git push
```
3. Open GitHub → **Actions** and check the APK build.

The slideshow changes the keyboard background only; it does not replace Android's phone home-screen wallpaper.
