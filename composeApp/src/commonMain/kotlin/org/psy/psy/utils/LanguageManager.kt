package org.psy.psy.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class Language(val code: String, val displayName: String) {
    ENGLISH("en", "English"),
    GERMAN("de", "Deutsch")
}

object LanguageManager {
    private val _currentLanguage = MutableStateFlow(getInitialLanguage())
    val currentLanguage: StateFlow<Language> = _currentLanguage.asStateFlow()
    
    private fun getInitialLanguage(): Language {
        val savedLanguageCode = LanguagePreferences.getLanguage()
        return when (savedLanguageCode) {
            "en" -> Language.ENGLISH
            "de" -> Language.GERMAN
            else -> Language.ENGLISH // Always default to English for first-time users or invalid values
        }
    }
    
    fun setLanguage(language: Language) {
        _currentLanguage.value = language
        // Store preference for persistence
        LanguagePreferences.saveLanguage(language.code)
    }
    
    fun getCurrentLanguage(): Language = _currentLanguage.value
    
    fun initializeLanguage() {
        // This method is now deprecated since initialization happens automatically
        // Keeping it for backward compatibility but it's no longer needed
        val savedLanguageCode = LanguagePreferences.getLanguage()
        val language = when (savedLanguageCode) {
            "en" -> Language.ENGLISH
            "de" -> Language.GERMAN
            else -> Language.ENGLISH
        }
        _currentLanguage.value = language
    }
}

@Composable
fun rememberCurrentLanguage(): Language {
    val language by LanguageManager.currentLanguage.collectAsState()
    return language
}

// Platform-specific preferences implementation
expect object LanguagePreferences {
    fun saveLanguage(languageCode: String)
    fun getLanguage(): String?
    fun clearLanguage()
}