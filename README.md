# Indian Recipes App - Setup Guide

## Overview
This is a complete Android application for browsing Indian recipes with user authentication and favorites management.

### Features
- 🔐 Firebase Authentication (Email/Password, Google, Facebook)
- 🍛 Browse Indian recipes from TheMealDB API
- 🔍 Search and filter recipes by category
- ⭐ Add recipes to favorites (stored in Realm database)
- 👤 User profile management
- 📱 Modern UI with Jetpack Compose and Material 3

### Tech Stack
- **Architecture**: MVVM with Clean Architecture
- **UI**: Jetpack Compose + Material 3
- **Networking**: Retrofit + OkHttp
- **Local Database**: Realm Kotlin SDK
- **Authentication**: Firebase Auth
- **Dependency Injection**: Hilt
- **Navigation**: Navigation Compose
- **Image Loading**: Coil
- **Async**: Kotlin Coroutines + Flow

---

## Setup Instructions

### 1. Firebase Setup

#### Create Firebase Project
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Add project" and follow the wizard
3. Enter project name (e.g., "Indian Recipes")
4. Enable Google Analytics (optional)

#### Register Android App
1. In Firebase Console, click "Add app" → Android
2. Enter package name: `com.gautam.recipes`
3. Get your app's SHA-1 certificate:
   ```powershell
   # For debug build
   cd $env:USERPROFILE\.android
   keytool -list -v -keystore debug.keystore -alias androiddebugkey -storepass android -keypass android
   ```
4. Copy the SHA-1 and SHA-256 fingerprints
5. Paste them in Firebase Console
6. Download `google-services.json`
7. Replace the placeholder file in `app/google-services.json` with your downloaded file

#### Enable Authentication Methods
1. In Firebase Console → Authentication → Sign-in method
2. Enable:
   - **Email/Password**: Just click Enable
   - **Google**: 
     - Enable and select support email
     - Copy the Web client ID for later use
   - **Facebook** (optional):
     - Create Facebook App at [developers.facebook.com](https://developers.facebook.com/)
     - Get App ID and App Secret
     - Add to Firebase Console
     - Configure Facebook app with package name and hash

### 2. Google Sign-In Configuration

Update `LoginScreen.kt` line with your Web Client ID:
```kotlin
.requestIdToken("YOUR_WEB_CLIENT_ID_HERE.apps.googleusercontent.com")
```

Replace `context.getString(android.R.string.cancel)` with your actual Web Client ID from Firebase Console.

Alternatively, add to `strings.xml`:
```xml
<string name="default_web_client_id">YOUR_WEB_CLIENT_ID</string>
```

### 3. Facebook Login Setup (Optional)

#### Create Facebook App
1. Go to [developers.facebook.com](https://developers.facebook.com/)
2. Create new app → Select "Consumer"
3. Add Facebook Login product
4. Get App ID and App Secret

#### Configure in Firebase
1. Firebase Console → Authentication → Sign-in method → Facebook
2. Enable and enter App ID and Secret
3. Copy OAuth redirect URI from Firebase

#### Add to Facebook App
1. Facebook App → Settings → Basic
2. Add Android platform
3. Enter:
   - Package Name: `com.gautam.recipes`
   - Class Name: `com.gautam.recipes.MainActivity`
   - Key Hash:
     ```powershell
     keytool -exportcert -alias androiddebugkey -keystore $env:USERPROFILE\.android\debug.keystore | openssl sha1 -binary | openssl base64
     ```

#### Update AndroidManifest.xml
Add inside `<application>` tag:
```xml
<meta-data
    android:name="com.facebook.sdk.ApplicationId"
    android:value="@string/facebook_app_id"/>
<meta-data
    android:name="com.facebook.sdk.ClientToken"
    android:value="@string/facebook_client_token"/>
```

Add to `strings.xml`:
```xml
<string name="facebook_app_id">YOUR_FACEBOOK_APP_ID</string>
<string name="facebook_client_token">YOUR_FACEBOOK_CLIENT_TOKEN</string>
```

### 4. Build and Run

#### Sync Project
```powershell
cd C:\Users\gauta\AndroidStudioProjects\Recipes
.\gradlew build
```

#### Run on Device/Emulator
1. Connect Android device or start emulator
2. In Android Studio: Run → Run 'app'
3. Or via command line:
   ```powershell
   .\gradlew installDebug
   ```

---

## Project Structure

```
app/src/main/java/com/gautam/recipes/
├── data/
│   ├── local/
│   │   └── entity/           # Realm entities
│   ├── mapper/               # Data mappers
│   ├── remote/
│   │   └── dto/              # API response models
│   └── repository/           # Repository implementations
├── di/                       # Hilt dependency injection modules
├── domain/
│   ├── model/                # Domain models
│   └── repository/           # Repository interfaces
├── presentation/
│   ├── auth/                 # Login & SignUp screens
│   ├── favorites/            # Favorites screen
│   ├── navigation/           # Navigation setup
│   ├── profile/              # Profile screen
│   └── recipes/              # Recipe list & detail screens
├── ui/theme/                 # Theme configuration
├── util/                     # Utility classes
├── MainActivity.kt
└── RecipesApplication.kt     # Application class
```

---

## API Information

Using **TheMealDB API** (Free tier with key '1'):
- Base URL: `https://www.themealdb.com/api/json/v1/1/`
- Filter by Indian area: `/filter.php?a=Indian`
- Search by name: `/search.php?s={query}`
- Get meal details: `/lookup.php?i={id}`

---

## Features to Add (Future Enhancements)

- [ ] Twitter/X authentication
- [ ] Recipe sharing
- [ ] Offline mode for all recipes
- [ ] Recipe ratings and reviews
- [ ] Shopping list from ingredients
- [ ] Dark/Light theme toggle
- [ ] Recipe collections/folders
- [ ] Cooking timer
- [ ] Ingredient substitution suggestions

---

## Troubleshooting

### Build Errors
1. **Sync issues**: File → Invalidate Caches → Restart
2. **Dependency errors**: Check `libs.versions.toml` formatting
3. **Firebase errors**: Verify `google-services.json` is correctly placed

### Runtime Errors
1. **Network errors**: Check internet permission in manifest
2. **Auth errors**: Verify Firebase configuration and SHA certificates
3. **Database errors**: Clear app data or uninstall/reinstall

### Common Issues
- **Google Sign-In fails**: Wrong Web Client ID or missing SHA-1
- **Facebook login fails**: Incorrect key hash or app configuration
- **No recipes shown**: API might be down or network issue

---

## License
This project is for educational purposes.

## Credits
- Recipe API: [TheMealDB](https://www.themealdb.com/)
- Firebase: Google
- UI: Material Design 3

