package org.psy.psy.utils

import platform.Foundation.NSUserDefaults

actual object LanguagePreferences {
    private const val LANGUAGE_KEY = "selected_language"
    
    actual fun saveLanguage(languageCode: String) {
        NSUserDefaults.standardUserDefaults.setObject(languageCode, LANGUAGE_KEY)
        NSUserDefaults.standardUserDefaults.synchronize()
    }
    
    actual fun getLanguage(): String? {
        return NSUserDefaults.standardUserDefaults.stringForKey(LANGUAGE_KEY)
    }
    
    actual fun clearLanguage() {
        NSUserDefaults.standardUserDefaults.removeObjectForKey(LANGUAGE_KEY)
        NSUserDefaults.standardUserDefaults.synchronize()
    }
}