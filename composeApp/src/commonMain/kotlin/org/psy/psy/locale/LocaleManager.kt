package org.psy.psy.locale

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * Supported languages in the application
 */
enum class AppLanguage(val code: String, val displayName: String) {
    ENGLISH("en", "English"),
    GERMAN("de", "Deutsch")
}

/**
 * Locale manager for handling language switching
 */
class LocaleManager {
    private var _currentLanguage = mutableStateOf(AppLanguage.ENGLISH)
    val currentLanguage = _currentLanguage
    
    fun setLanguage(language: AppLanguage) {
        _currentLanguage.value = language
        // Platform-specific locale setting will be handled in expect/actual implementations
        updateSystemLocale(language.code)
    }
    
    fun getCurrentLanguageCode(): String = _currentLanguage.value.code
    
    fun getCurrentLanguageDisplayName(): String = _currentLanguage.value.displayName
}

/**
 * Platform-specific locale update function
 */
expect fun updateSystemLocale(languageCode: String)

/**
 * Composition local for providing locale manager throughout the app
 */
val LocalLocaleManager = compositionLocalOf<LocaleManager> {
    error("LocaleManager not provided")
}

/**
 * Composable wrapper to provide locale manager
 */
@Composable
fun LocaleProvider(
    content: @Composable () -> Unit
) {
    val localeManager = remember { LocaleManager() }
    
    CompositionLocalProvider(
        LocalLocaleManager provides localeManager,
        content = content
    )
}

/**
 * Hook to access locale manager in composables
 */
@Composable
fun useLocaleManager(): LocaleManager {
    return LocalLocaleManager.current
}