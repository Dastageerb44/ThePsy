package org.psy.psy.utils

import kotlinx.browser.localStorage

actual object LanguagePreferences {
    private const val LANGUAGE_KEY = "selected_language"
    
    actual fun saveLanguage(languageCode: String) {
        localStorage.setItem(LANGUAGE_KEY, languageCode)
    }
    
    actual fun getLanguage(): String? {
        return localStorage.getItem(LANGUAGE_KEY)
    }
    
    actual fun clearLanguage() {
        localStorage.removeItem(LANGUAGE_KEY)
    }
}