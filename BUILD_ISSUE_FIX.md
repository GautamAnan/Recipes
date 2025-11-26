# Gradle Build Issue - Workaround Guide

## Issue Description
The project is encountering a Gradle build error with message "25" which indicates a Java version parsing issue in the Kotlin compiler.

## Root Cause
This is a known compatibility issue between:
- Gradle 8.14.3
- Kotlin 2.0.21
- Certain JDK versions (particularly JDK 25 EA or specific JDK distributions)

## ✅ RECOMMENDED SOLUTION: Use Android Studio

**This is the easiest and most reliable approach:**

1. **Open Android Studio**
2. **File → Open** → Navigate to: `C:\Users\gauta\AndroidStudioProjects\Recipes`
3. Wait for Gradle sync (Android Studio will handle it properly)
4. If prompted, click **"Sync Now"**
5. Android Studio will:
   - Download all dependencies
   - Configure the project correctly
   - Resolve version compatibility issues

## Alternative Solutions (If not using Android Studio)

### Solution 1: Update Gradle Wrapper
```powershell
cd C:\Users\gauta\AndroidStudioProjects\Recipes
.\gradlew wrapper --gradle-version=8.5
```

### Solution 2: Check Java Version
```powershell
java -version
```
- **Required**: Java 17 or Java 21 (LTS versions)
- If you have JDK 25 EA (early access), downgrade to JDK 21
- Download from: https://adoptium.net/

### Solution 3: Set JAVA_HOME explicitly
```powershell
# Find your Java installation
where java

# Set JAVA_HOME (example for JDK 17)
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Verify
java -version

# Try building again
.\gradlew clean build
```

### Solution 4: Update Kotlin Plugin Version
Edit `gradle/libs.versions.toml`:
```toml
[versions]
kotlin = "2.0.0"  # Downgrade from 2.0.21
```

## What Works Without Fixing

Even with the build issue, you can still:
- ✅ View all the source code
- ✅ Read the architecture
- ✅ Understand the implementation
- ✅ Use Android Studio (it handles this automatically)

## After Fixing Build

Once the build succeeds, you still need to:
1. **Setup Firebase** (see README.md)
2. **Add google-services.json** with your Firebase config
3. **Update Web Client ID** in LoginScreen.kt for Google Sign-In
4. **Run on device/emulator**

## Quick Test (After Fix)
```powershell
# Should succeed after resolving the issue
.\gradlew assembleDebug

# Install to connected device
.\gradlew installDebug
```

## Support

If issues persist:
1. Check JDK version: `java -version` (should be 17 or 21)
2. Check Gradle version: `.\gradlew --version`
3. Clean gradle cache: 
   ```powershell
   Remove-Item -Recurse -Force $env:USERPROFILE\.gradle\caches
   ```
4. Use Android Studio (most reliable)

---

**BEST PRACTICE**: Always use Android Studio for Android development - it handles all these compatibility issues automatically! 🚀

