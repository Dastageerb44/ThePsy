package org.psy.psy.locale

import platform.Foundation.NSLocale
import platform.Foundation.NSUserDefaults

/**
 * iOS-specific implementation for locale updates
 */
actual fun updateSystemLocale(languageCode: String) {
    try {
        // Store language preference in UserDefaults
        val userDefaults = NSUserDefaults.standardUserDefaults
        userDefaults.setObject(languageCode, "app_language")
        userDefaults.synchronize()
        
        // Note: On iOS, changing the app's locale at runtime is complex
        // and typically requires app restart or specific handling
        // This is a simplified implementation
        
        // In a production iOS app, you would typically:
        // 1. Store the preference in UserDefaults
        // 2. Show a dialog asking user to restart the app
        // 3. Or implement a more complex locale switching mechanism
        
        println("Language preference saved: $languageCode")
        
    } catch (e: Exception) {
        println("Failed to update locale on iOS: ${e.message}")
    }
}

/**
 * Helper function to get stored language preference on iOS
 */
fun getStoredLanguagePreference(): String? {
    return try {
        val userDefaults = NSUserDefaults.standardUserDefaults
        userDefaults.stringForKey("app_language")
    } catch (e: Exception) {
        null
    }
}