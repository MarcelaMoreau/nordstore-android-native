# Nørd Store — Android Native (Kotlin + Jetpack Compose)

A fake e-commerce app built with Kotlin and Jetpack Compose for practising and demonstrating UXCam's Android SDK. It simulates a real shopping experience so you can see how UXCam captures sessions, screens, and user behaviour.

---

## What is this app?

It's a pretend online store called "Nørd Store" with 8 products. Nothing is real — no payments are processed, no orders are placed. It just looks and behaves like a real shopping app so that UXCam has realistic user journeys to record.

The app has a purple **Kotlin** badge next to the logo so you can tell it apart from the React Native and Flutter versions.

### Screens

1. **Home** — featured products and categories
2. **Product List** — browse, filter by category, sort by price/rating
3. **Product Detail** — view product, pick quantity, add to cart
4. **Cart** — review items, adjust quantities, see total
5. **Checkout** — fake contact/shipping/payment form
6. **Order Confirmation** — success screen
7. **Search** — find products by keyword

---

## Getting started

### Prerequisites

You need **Android Studio** installed. Download it from [developer.android.com/studio](https://developer.android.com/studio).

### 1. Clone the project

Open Terminal and run:

```
git clone https://github.com/MarcelaMoreau/nordstore-android-native.git
```

Or in Android Studio: **File → New → Project from Version Control** → paste the GitHub URL.

### 2. Add your UXCam app key

Open the file called `local.properties` in the project root (Android Studio shows it in the file list on the left). Add this line at the bottom:

```
UXCAM_APP_KEY=your-app-key-here
```

Replace `your-app-key-here` with the actual key from your UXCam dashboard (Settings → App Key).

This file is private to your machine — it never gets uploaded to GitHub.

### 3. Run the app

1. Open the project in Android Studio (**File → Open** → select the folder)
2. Wait for "Gradle sync" to finish (progress bar at the bottom — can take a few minutes the first time)
3. Click the green **▶ Run** button in the toolbar
4. Choose an emulator or a connected Android phone

The app should launch and you'll see the Nørd Store home screen.

---

## Where is UXCam integrated?

UXCam is set up in just **two files**:

### File 1: `app/build.gradle.kts` (the dependency)

This is the app's list of libraries. The line that pulls in UXCam is:

```
implementation("com.uxcam:uxcam:3.8.3")
```

This same file also reads your app key from `local.properties` and makes it available to the app code:

```
buildConfigField("String", "UXCAM_APP_KEY", "\"${localProps.getProperty("UXCAM_APP_KEY", "")}\"")
```

### File 2: `NordStoreApp.kt` (the startup code)

This file runs when the app first opens. It reads your app key and starts UXCam:

```kotlin
val appKey = BuildConfig.UXCAM_APP_KEY
val config = UXConfig.Builder(appKey)
    .enableIntegrationLogging(true)
    .build()
UXCam.startWithConfiguration(config)
```

**That's the entire integration.** Once this runs, UXCam automatically records every session, every screen, and every tap. You don't need to add code to each screen individually.

### File: `local.properties` (your app key)

This is where your UXCam app key lives. It's not code — just a config file. Each person who clones the project adds their own key here.

---

## What to do once it's running

1. Tap around the app for at least 20 seconds (visit a few screens, add something to cart)
2. Background the app (press Home on the emulator or phone)
3. Go to your [UXCam dashboard](https://dashboard.uxcam.com)
4. Wait 2-5 minutes, then check under **Sessions**

---

## Troubleshooting

**"Gradle sync failed"** — Make sure you're connected to the internet. Android Studio needs to download dependencies. Try **File → Sync Project with Gradle Files**.

**App crashes on startup** — Check that you added your UXCam app key to `local.properties`. Without it, the key will be empty and UXCam won't start properly.

**No sessions in UXCam dashboard** — Make sure you tapped around for at least 20 seconds before backgrounding. Also check that your UXCam plan includes mobile session recording.

**"SDK location not found"** — Open `local.properties` and check there's a line like `sdk.dir=/Users/yourname/Library/Android/sdk`. Android Studio usually adds this automatically.

**Icon/resource errors** — The app uses a default Android icon. If you see `mipmap/ic_launcher not found`, the manifest may need updating — check the `AndroidManifest.xml` icon lines.

---

## Project structure

```
NordStore-android-native/
├── local.properties              ← Your UXCam app key + SDK path (not in git)
├── gradle.properties             ← Build settings (memory, AndroidX)
├── settings.gradle.kts           ← Project config (includes UXCam maven repo)
├── app/
│   ├── build.gradle.kts          ← Dependencies (UXCam listed here)
│   └── src/main/java/com/nordstore/app/
│       ├── NordStoreApp.kt       ← UXCam starts here on app launch
│       ├── MainActivity.kt       ← Single activity (entry point)
│       ├── model/                ← Product, CartItem
│       ├── data/                 ← ProductRepository (8 products)
│       ├── util/                 ← CartManager
│       └── ui/
│           ├── Navigation.kt     ← Screen routing
│           ├── theme/            ← Colors, typography
│           ├── components/       ← ProductCard, CartItemRow, TopBar
│           └── screens/          ← All 7 screens
```

---

## Need help?

The most useful things to share with whoever is helping you:

1. The error message (screenshot or copy-paste from the "Build" tab at the bottom of Android Studio)
2. Which step you're on
3. Whether Gradle sync completed (green checkmark at the bottom of Android Studio)