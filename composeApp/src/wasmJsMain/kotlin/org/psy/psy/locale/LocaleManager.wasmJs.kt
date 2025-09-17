package org.psy.psy.locale

/**
 * Store language preference in localStorage
 */
@OptIn(ExperimentalWasmJsInterop::class)
private fun setLanguageInStorage(languageCode: String): Unit = js("localStorage.setItem('app_language', languageCode)")

/**
 * Get language preference from localStorage
 */
@OptIn(ExperimentalWasmJsInterop::class)
private fun getLanguageFromStorage(): String? = js("localStorage.getItem('app_language')")

/**
 * Reload the current page
 */
@OptIn(ExperimentalWasmJsInterop::class)
private fun reloadPage(): Unit = js("window.location.reload()")

/**
 * Log message to console
 */
@OptIn(ExperimentalWasmJsInterop::class)
private fun logMessage(message: String): Unit = js("console.log(message)")

/**
 * WASM-specific implementation for locale updates
 * In web environment, we'll store the preference in localStorage
 * and trigger a page reload to apply the new locale
 */
actual fun updateSystemLocale(languageCode: String) {
    // Store language preference in browser's localStorage
    try {
        setLanguageInStorage(languageCode)
        
        // For web applications, we typically need to reload the page
        // to properly apply the new locale to all string resources
        // This is a limitation of how Compose Multiplatform handles
        // locale changes in web environment
        
        // Note: In a production app, you might want to show a dialog
        // asking user to reload the page, rather than forcing it
        reloadPage()
    } catch (e: Exception) {
        logMessage("Failed to update locale: ${e.message}")
    }
}

/**
 * Helper function to get stored language preference
 */
fun getStoredLanguagePreference(): String? {
    return try {
        getLanguageFromStorage()
    } catch (e: Exception) {
        null
    }
}