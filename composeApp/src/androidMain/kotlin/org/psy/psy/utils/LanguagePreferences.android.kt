package org.psy.psy.utils

import android.content.Context
import android.content.SharedPreferences
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

actual object LanguagePreferences : KoinComponent {
    private const val PREFS_NAME = "language_prefs"
    private const val LANGUAGE_KEY = "selected_language"
    
    private val context: Context by inject()
    
    private fun getSharedPreferences(): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
    
    actual fun saveLanguage(languageCode: String) {
        getSharedPreferences().edit().apply {
            putString(LANGUAGE_KEY, languageCode)
            apply()
        }
    }
    
    actual fun getLanguage(): String? {
        return getSharedPreferences().getString(LANGUAGE_KEY, null)
    }
    
    actual fun clearLanguage() {
        getSharedPreferences().edit().apply {
            remove(LANGUAGE_KEY)
            apply()
        }
    }
}