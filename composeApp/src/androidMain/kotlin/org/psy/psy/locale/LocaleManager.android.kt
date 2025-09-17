package org.psy.psy.locale

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

/**
 * Android-specific implementation for locale updates
 */
actual fun updateSystemLocale(languageCode: String) {
    // On Android, locale changes are typically handled at the Activity level
    // This is a simplified implementation that would need to be integrated
    // with the Android Activity lifecycle
    
    try {
        val locale = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Locale.Builder().setLanguage(languageCode).build()
        } else {
            @Suppress("DEPRECATION")
            Locale(languageCode)
        }
        Locale.setDefault(locale)
        
        // Note: In a real Android app, you would need to:
        // 1. Update the app's configuration
        // 2. Recreate the activity to apply changes
        // 3. Store the preference in SharedPreferences
        
        // This is a placeholder implementation
        // The actual implementation would require access to Activity context
        
    } catch (e: Exception) {
        println("Failed to update locale on Android: ${e.message}")
    }
}

/**
 * Helper function to update Android app configuration with new locale
 * This would be called from the Activity
 */
fun updateAndroidConfiguration(context: Context, languageCode: String): Configuration {
    val locale = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        Locale.Builder().setLanguage(languageCode).build()
    } else {
        @Suppress("DEPRECATION")
        Locale(languageCode)
    }
    Locale.setDefault(locale)
    
    val config = Configuration(context.resources.configuration)
    
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        config.setLocale(locale)
    } else {
        @Suppress("DEPRECATION")
        config.locale = locale
    }
    
    return config
}