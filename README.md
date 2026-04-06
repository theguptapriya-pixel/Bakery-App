# Priya Shop

A simple Java-based Android e-commerce demo app for Android Studio.

## Screens

- Landing page with store intro, offer card, categories, and a login button.
- Login page with email and password inputs plus basic empty-field validation.

## How To Run In Android Studio

1. Open Android Studio.
2. Select **Open**.
3. Choose this project folder: `c:\projects\priya_proj`.
4. Wait for Android Studio to finish **Gradle Sync**.
5. If Android Studio asks to install a missing Android SDK or Gradle component, click **Install** and let it finish.
6. Select the `app` run configuration from the top toolbar.
7. Choose an Android emulator or connect a physical Android phone with USB debugging enabled.
8. Click the green **Run** button.
9. The app should open with the landing page. Tap **Login to start shopping** to view the login page.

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
