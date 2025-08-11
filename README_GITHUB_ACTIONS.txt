HOW TO BUILD THE APK WITH GITHUB ACTIONS (FREE)

1) Create a new GitHub repository
   - Go to https://github.com/new
   - Name it e.g. callblocker
   - Keep it Public (or Private if you prefer)

2) Upload this project
   - Click "Upload an existing file"
   - Drag-and-drop ALL files from this folder (including .github/workflows/android.yml)
   - Commit the changes

3) Wait for Actions to run
   - Click the "Actions" tab at the top of your repo
   - Open the latest "Build Android APK" run
   - When it finishes, scroll to the bottom "Artifacts" section
   - Click "app-debug" to download the APK zip

4) Install on your phone
   - Transfer the APK to your Android device
   - Allow "Install unknown apps" for your file manager/browser
   - Open the APK to install
   - Open the app and accept the Call Screening role
   - Add blacklist patterns (use * for any single digit)
