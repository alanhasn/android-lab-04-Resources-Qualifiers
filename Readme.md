# Resources & Qualifiers Lab - Android Basics

This project demonstrates the fundamentals of **Android Resources** and **Qualifiers**, showing how to create an adaptive UI that responds to language changes, theme settings (Dark/Light mode), and different screen sizes.

## 1. Understanding Resources in Android

Android resources (`res/` folder) allow you to separate your app's static content from its logic. This makes it easier to maintain and provides a seamless way to support multiple device configurations.

### Common Resource Types:
*   **Strings (`res/values/strings.xml`)**: Centralizes all user-facing text for easy translation.
*   **Colors (`res/values/colors.xml`)**: Defines a color palette to ensure consistency.
*   **Dimensions (`res/values/dimens.xml`)**: Stores sizes (dp) and text sizes (sp) to keep the layout uniform.
*   **Drawables (`res/drawable/`)**: Contains images, icons, and Vector Drawables (`.xml`).

## 2. Resource Qualifiers

Qualifiers are folders appended with a dash (e.g., `-ar`, `-night`, `-sw600dp`) that tell the Android system to use specific resources when certain conditions are met.

### Qualifiers implemented in this project:
1.  **Locale (`-ar`)**: Provides Arabic translations and region-specific colors.
2.  **Night Mode (`-night`)**: Switches the color palette when the system is in Dark Mode.
3.  **Smallest Width (`-sw600dp`)**: Optimizes the UI for tablets or devices with a width greater than 600dp.

---

## 3. Practical Example: Project Implementation

In this lab, we built a `ResourcesScreen` that dynamically updates based on the device state.

### Codebase Highlights:

#### Accessing Resources in Jetpack Compose:
We use specialized functions to retrieve values from the `res` folder:
```kotlin
// Retrieve a string
stringResource(R.string.welcome_message)

// Retrieve a color
colorResource(R.color.screen_background)

// Retrieve a dimension
dimensionResource(R.dimen.logo_size)

// Retrieve an image/icon
painterResource(R.drawable.android_logo)
```

#### Multi-Configuration Support:
*   **Adaptive Dimensions**: On a standard phone, the logo is `150dp`. On a tablet (`sw600dp`), the system automatically swaps to `300dp` without changing a single line of Kotlin code.
*   **Theming**: In Light Mode, the background is off-white (`#FDFCF4`). In Dark Mode (`-night`), it automatically flips to charcoal (`#1B1C17`).
*   **Localization**: When the language is set to Arabic, the app displays translated text from `values-ar/strings.xml` and adjusts the color scheme.

## How to Test
1.  **Toggle Dark Mode**: Go to System Settings -> Display -> Dark Theme.
2.  **Change Language**: Go to System Settings -> Languages & Input -> Add "Arabic".
3.  **Screen Size**: Run the app on a Tablet emulator to see the layout scale up.
