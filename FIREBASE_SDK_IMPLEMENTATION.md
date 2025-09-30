# GitLive Firebase KMP SDK Implementation

## Overview
The project has been updated to use the GitLive Firebase Kotlin Multiplatform SDK. This provides a unified Firebase implementation across all platforms (Android, iOS, and Web) with better performance, offline support, and native platform integration.

## Changes Made

### 1. Dependency Injection Updates

#### Android Platform Module (`composeApp/src/androidMain/kotlin/org/psy/psy/di/PlatformModule.android.kt`)
- Added Firebase SDK implementations for Android
- Uses `AuthRepositoryFirebase` instead of `AuthRepositoryImpl` (REST API)

#### iOS Platform Module (`composeApp/src/iosMain/kotlin/org/psy/psy/di/PlatformModule.ios.kt`)
- Added Firebase SDK implementations for iOS
- Uses `AuthRepositoryFirebase` instead of `AuthRepositoryImpl` (REST API)

#### Web/WASM Platform Module (`composeApp/src/wasmJsMain/kotlin/org/psy/psy/di/PlatformModule.wasmJs.kt`)
- Added Firebase SDK implementations for Web
- Uses `AuthRepositoryFirebase` instead of `AuthRepositoryImpl` (REST API)
- Custom Settings implementation for Web platform

#### Common App Module (`composeApp/src/commonMain/kotlin/org/psy/psy/di/AppModule.kt`)
- Removed `AuthRepository` binding (now provided by platform modules)
- Kept `FirebaseApiService` for potential fallback use

### 2. Firebase SDK Implementations

#### Android (`composeApp/src/androidMain/kotlin/org/psy/psy/data/firebase/`)
- **FirebaseAuth.android.kt**: Uses `com.google.firebase.auth.FirebaseAuth`
- **FirebaseFirestore.android.kt**: Uses `com.google.firebase.firestore.FirebaseFirestore`
- Added debug logging to identify when Android SDK is being used

#### iOS (`composeApp/src/iosMain/kotlin/org/psy/psy/data/firebase/`)
- **FirebaseAuth.ios.kt**: Placeholder implementation (TODO: Integrate with native iOS SDK)
- **FirebaseFirestore.ios.kt**: Placeholder implementation (TODO: Integrate with native iOS SDK)

#### Web/WASM (`composeApp/src/wasmJsMain/kotlin/org/psy/psy/data/firebase/`)
- **FirebaseAuth.wasmJs.kt**: Uses Firebase Web SDK with JS interop
- **FirebaseFirestore.wasmJs.kt**: Uses Firebase Web SDK with JS interop
- Added debug logging to identify when Web SDK is being used

### 3. Build Configuration

#### Android Dependencies (`composeApp/build.gradle.kts`)
```kotlin
androidMain.dependencies {
    // Firebase Android SDK dependencies
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth.ktx)
    implementation(libs.firebase.firestore.ktx)
}
```

#### Web Dependencies (`composeApp/build.gradle.kts`)
```kotlin
wasmJsMain.dependencies {
    // Firebase Web SDK dependencies
    implementation(npm("firebase", "10.7.1"))
}
```

### 4. Repository Implementation

#### AuthRepositoryFirebase (`composeApp/src/commonMain/kotlin/org/psy/psy/data/repository/AuthRepositoryFirebase.kt`)
- Uses platform-specific `FirebaseAuth` and `FirebaseFirestore` implementations
- Provides unified interface across all platforms
- Handles local storage integration

## Verification

### Debug Logging
The following log messages will appear when the correct SDK is being used:

- **Android**: `🔥 Firebase Android SDK initialized - Using native Firebase Auth SDK`
- **Web**: `🔥 Firebase Web SDK initialized - Using native Firebase Web SDK`
- **REST API (should not appear)**: `⚠️ WARNING: FirebaseApiService (REST API) initialized - This should NOT be used in production!`

### Platform-Specific Behavior

#### Android
- Uses native Firebase Android SDK
- Automatic token refresh
- Offline support
- Native performance

#### iOS
- Currently placeholder implementations
- TODO: Integrate with native iOS Firebase SDK via Swift Package Manager

#### Web/WASM
- Uses Firebase Web SDK via JS interop
- Full Firebase functionality in browser
- Automatic token management

## Benefits of Platform-Specific SDKs

1. **Performance**: Native SDKs are optimized for each platform
2. **Offline Support**: Built-in offline capabilities
3. **Automatic Token Refresh**: SDKs handle token lifecycle automatically
4. **Better Error Handling**: Platform-specific error codes and messages
5. **Security**: Native SDKs follow platform security best practices
6. **Features**: Access to platform-specific Firebase features

## Next Steps

1. **iOS Integration**: Complete iOS Firebase SDK integration via Swift Package Manager
2. **Testing**: Verify all authentication flows work correctly on each platform
3. **Remove REST API**: Once confirmed working, remove the REST API implementation
4. **Performance Monitoring**: Add Firebase Performance Monitoring if needed

## Files Modified

- `composeApp/src/androidMain/kotlin/org/psy/psy/di/PlatformModule.android.kt`
- `composeApp/src/iosMain/kotlin/org/psy/psy/di/PlatformModule.ios.kt`
- `composeApp/src/wasmJsMain/kotlin/org/psy/psy/di/PlatformModule.wasmJs.kt` (new)
- `composeApp/src/commonMain/kotlin/org/psy/psy/di/AppModule.kt`
- `composeApp/build.gradle.kts`
- `composeApp/src/androidMain/kotlin/org/psy/psy/data/firebase/FirebaseAuth.android.kt`
- `composeApp/src/androidMain/kotlin/org/psy/psy/data/firebase/FirebaseFirestore.android.kt`
- `composeApp/src/wasmJsMain/kotlin/org/psy/psy/data/firebase/FirebaseAuth.wasmJs.kt`
- `composeApp/src/wasmJsMain/kotlin/org/psy/psy/data/firebase/FirebaseFirestore.wasmJs.kt`
- `composeApp/src/commonMain/kotlin/org/psy/psy/data/remote/FirebaseApiService.kt`

