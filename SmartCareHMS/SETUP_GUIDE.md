# SmartCare HMS - Complete Setup Guide

This guide will walk you through setting up the SmartCare Hospital Management System from scratch.

## Prerequisites Checklist

Before you begin, ensure you have:

- [ ] **Android Studio** Hedgehog (2023.1.1) or later
- [ ] **JDK 17** installed and configured
- [ ] **Git** installed
- [ ] **Firebase account** (free tier is sufficient)
- [ ] **Android device or emulator** (API 24+)
- [ ] **Stable internet connection**

## Step-by-Step Setup

### 1. Environment Setup

#### Install Android Studio
1. Download from [developer.android.com](https://developer.android.com/studio)
2. Install with all default components
3. Launch Android Studio and complete first-run wizard

#### Install JDK 17
Android Studio includes JDK, but verify:
```bash
java -version
# Should show version 17.x.x
```

### 2. Project Setup

#### Clone Repository
```bash
# Clone the repository
git clone https://github.com/yourusername/smartcare-hms.git

# Navigate to project directory
cd smartcare-hms
```

#### Open in Android Studio
1. Open Android Studio
2. Select **File > Open**
3. Navigate to `smartcare-hms` folder
4. Click **OK**
5. Wait for Gradle sync to complete

### 3. Firebase Configuration

#### Create Firebase Project
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click **Add project**
3. Enter project name: `SmartCare HMS`
4. Enable Google Analytics (recommended)
5. Click **Create project**

#### Add Android App to Firebase
1. In Firebase console, click **Add app** > **Android**
2. Enter package name: `com.example.smartcare`
3. Enter app nickname: `SmartCare HMS`
4. (Optional) Enter debug signing certificate SHA-1
5. Click **Register app**

#### Download Configuration File
1. Download `google-services.json`
2. Copy it to `app/` directory in your project
3. File structure should be:
   ```
   smartcare-hms/
   └── app/
       ├── google-services.json  ← Here
       ├── build.gradle.kts
       └── src/
   ```

#### Enable Firebase Services

**Authentication:**
1. Go to **Authentication** in Firebase console
2. Click **Get started**
3. Enable **Email/Password** sign-in
4. Enable **Google** sign-in (optional)

**Cloud Firestore:**
1. Go to **Firestore Database**
2. Click **Create database**
3. Start in **Test mode** (change to production rules later)
4. Choose location closest to your users
5. Click **Enable**

**Cloud Storage:**
1. Go to **Storage**
2. Click **Get started**
3. Start in **Test mode**
4. Click **Done**

**Cloud Messaging (FCM):**
- Automatically enabled when you add the Android app

**Analytics:**
- Automatically enabled if you chose it during project creation

### 4. Backend Configuration

#### Option A: Using Firebase (Recommended for MVP)
Firebase is already configured. No additional backend needed!

#### Option B: Custom Backend
If you have a custom backend:

1. Open `app/src/main/java/com/example/smartcare/utils/Constants.kt`
2. Update `BASE_URL`:
   ```kotlin
   const val BASE_URL = "https://your-api-url.com/v1/"
   ```

3. Add SSL certificate pinning (optional but recommended):
   ```kotlin
   // In NetworkModule.kt
   val certificatePinner = CertificatePinner.Builder()
       .add("your-api-url.com", "sha256/AAAAAAA...")
       .build()
   ```

### 5. API Keys & Secrets

#### Create local.properties
Create `local.properties` in project root (if it doesn't exist):

```properties
# SDK location
sdk.dir=/Users/YourName/Library/Android/sdk

# API Configuration (add these)
BASE_URL=https://api.smartcare.com/v1/
API_KEY=your_api_key_here
MAPS_API_KEY=your_google_maps_key_here
```

**Note:** `local.properties` is in `.gitignore` and won't be committed.

#### Google Maps API Key (for location features)
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create new project or select existing
3. Enable **Maps SDK for Android**
4. Create credentials > API Key
5. Restrict key to Android apps
6. Add your package name and SHA-1
7. Copy key to `local.properties`

### 6. Gradle Configuration

#### Sync Project
1. Click **File > Sync Project with Gradle Files**
2. Wait for sync to complete (may take 5-10 minutes first time)
3. Resolve any errors shown in Build Output

#### Common Gradle Issues

**Issue: SDK not found**
```
Solution: Update local.properties with correct SDK path
```

**Issue: Dependency resolution failed**
```
Solution: Check internet connection and try again
File > Invalidate Caches > Invalidate and Restart
```

**Issue: Build tools version**
```
Solution: Update build.gradle.kts with latest version:
compileSdk = 34
```

### 7. Database Setup

#### Room Database
Database is created automatically on first run. Schema is exported to:
```
app/schemas/com.example.smartcare.data.local.database.SmartCareDatabase/1.json
```

#### Initialize Sample Data (Optional)
For testing, you can add sample data:

1. Create `DatabaseSeeder.kt` in `data/local/`
2. Call it from `SmartCareApplication.onCreate()`

### 8. Build & Run

#### Build the Project
```bash
# Command line
./gradlew build

# Or in Android Studio: Build > Make Project
```

#### Run on Emulator
1. Click **AVD Manager** (phone icon in toolbar)
2. Create new virtual device or use existing
3. Recommended: Pixel 6 with API 34
4. Click **Run** (green play button)

#### Run on Physical Device
1. Enable **Developer Options** on your device
2. Enable **USB Debugging**
3. Connect device via USB
4. Select device from device dropdown
5. Click **Run**

### 9. Verify Installation

After successful build and run, verify:

- [ ] App launches without crashes
- [ ] Splash screen displays correctly
- [ ] Welcome screen shows "SmartCare HMS"
- [ ] No error logs in Logcat
- [ ] Firebase connection established (check Logcat for Firebase logs)

### 10. Development Setup

#### Enable Debug Features
In `SmartCareApplication.kt`, Timber is already configured for debug builds.

Check Logcat for:
```
D/SmartCare: SmartCare Application initialized
D/SmartCare: Notification channels created
D/SmartCare: MainActivity created
```

#### Enable Network Logging
Network requests are logged in debug builds via OkHttp interceptor.

#### Firebase Emulator (Optional)
For offline development:

1. Install Firebase CLI:
   ```bash
   npm install -g firebase-tools
   ```

2. Initialize emulators:
   ```bash
   firebase init emulators
   ```

3. Start emulators:
   ```bash
   firebase emulators:start
   ```

4. Update `Constants.kt` to use emulator URLs

### 11. Testing Setup

#### Unit Tests
```bash
./gradlew test
```

#### Instrumentation Tests
```bash
./gradlew connectedAndroidTest
```

#### Code Coverage
```bash
./gradlew createDebugCoverageReport
# Report: app/build/reports/coverage/debug/index.html
```

### 12. Code Quality Tools

#### Detekt (Static Analysis)
```bash
./gradlew detekt
```

#### ktlint (Code Formatting)
```bash
# Check formatting
./gradlew ktlintCheck

# Auto-format
./gradlew ktlintFormat
```

## Troubleshooting

### Common Issues & Solutions

#### 1. Build Fails with "SDK not found"
**Solution:**
```
File > Project Structure > SDK Location
Update Android SDK location
```

#### 2. "google-services.json missing"
**Solution:**
```
Download from Firebase Console
Place in app/ directory
Sync Gradle
```

#### 3. Firebase initialization fails
**Solution:**
```
Verify google-services.json is in correct location
Check applicationId matches Firebase project
Clean and rebuild project
```

#### 4. Compilation errors in Compose
**Solution:**
```
Update Compose compiler version in app/build.gradle.kts
Invalidate caches and restart
```

#### 5. Room schema export errors
**Solution:**
```
Create schemas/ directory in app/
Add to .gitignore if not tracking schemas
```

#### 6. Hilt dependency injection errors
**Solution:**
```
Ensure @HiltAndroidApp on Application class
Ensure @AndroidEntryPoint on Activities
Clean and rebuild
```

## Next Steps

After successful setup:

1. **Explore the codebase**: Start with `PROJECT_STRUCTURE.md`
2. **Read architecture docs**: Understand Clean Architecture implementation
3. **Run existing tests**: Verify everything works
4. **Create a feature branch**: Start implementing features
5. **Set up CI/CD**: Configure GitHub Actions or similar

## Additional Resources

- [Android Developer Documentation](https://developer.android.com)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Firebase Documentation](https://firebase.google.com/docs)
- [Material Design 3](https://m3.material.io)
- [Clean Architecture](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)

## Getting Help

If you encounter issues:

1. Check this guide's Troubleshooting section
2. Search existing GitHub issues
3. Ask in project Slack channel
4. Create new GitHub issue with:
   - Error message
   - Steps to reproduce
   - Environment details (OS, Android Studio version, etc.)

## Security Checklist

Before deploying to production:

- [ ] Update Firebase security rules
- [ ] Enable ProGuard/R8 in release builds
- [ ] Remove all debug logs
- [ ] Add certificate pinning
- [ ] Implement rate limiting
- [ ] Set up Crashlytics
- [ ] Configure proper backup rules
- [ ] Review permissions

---

**Setup complete! Happy coding! 🚀**
