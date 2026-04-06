# Priya Bakery

A simple Java-based online bakery e-commerce demo app for Android Studio.

## Screens

- Interactive bakery landing page with a fresh menu button, bakery categories, featured products, add-to-cart demo buttons, and a login button.
- Login page with frontend-only username and password validation.

## Demo Login

Use this demo account on the login page:

- Username: `priya`
- Password: `bakery123`

Any other username or password will show an invalid login message. This is handled in the Android Java frontend only, because there is no backend yet.

## How To Run In Android Studio

1. Open Android Studio.
2. Select **Open**.
3. Choose this project folder: `c:\projects\priya_proj`.
4. Wait for Android Studio to finish **Gradle Sync**.
5. If Android Studio asks to install a missing Android SDK or Gradle component, click **Install** and let it finish.
6. Select the `app` run configuration from the top toolbar.
7. Choose an Android emulator or connect a physical Android phone with USB debugging enabled.
8. Click the green **Run** button.
9. The app should open with the bakery landing page. Tap **Login to checkout** to view the login page.

## If You Need An Emulator

1. In Android Studio, open **Tools > Device Manager**.
2. Click **Create device**.
3. Pick a phone model, such as Pixel 6.
4. Select a recommended Android system image.
5. Finish the setup and start the emulator.
6. Run the `app` configuration again.

## Common First Run Fixes

- If Gradle sync fails, make sure Android Studio is connected to the internet and retry **File > Sync Project with Gradle Files**.
- If no device appears, start an emulator from **Device Manager** or reconnect your Android phone.
- If Android Studio says the SDK is missing, install the suggested SDK package from the prompt.

## Android Studio Terminal Commands

Open the built-in terminal from **View > Tool Windows > Terminal**. Make sure it is opened at the project folder:

```powershell
cd C:\projects\priya_proj
```

If Android Studio creates a Gradle wrapper for the project, use these commands:

```powershell
.\gradlew.bat tasks
.\gradlew.bat clean
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug
```

What the commands do:

- `.\gradlew.bat tasks` shows available Gradle tasks.
- `.\gradlew.bat clean` removes generated build files.
- `.\gradlew.bat assembleDebug` builds the debug APK.
- `.\gradlew.bat installDebug` installs the app on the selected emulator or connected Android phone.

If the Gradle wrapper file is not available, use Android Studio first:

1. Open the project in Android Studio.
2. Let **Gradle Sync** finish.
3. Try the terminal commands again.

If you already have Gradle installed on your computer, you can also run:

```powershell
gradle tasks
gradle clean
gradle assembleDebug
```
