package org.psy.psy.data.local

import com.russhwolf.settings.Settings
import com.russhwolf.settings.get
import com.russhwolf.settings.set
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.psy.psy.domain.model.User

/**
 * Local storage service for managing user authentication data
 * Uses multiplatform-settings for cross-platform storage
 */
class LocalStorageService(private val settings: Settings) {
    
    companion object {
        private const val KEY_USER_TOKEN = "user_token"
        private const val KEY_REFRESH_TOKEN = "refresh_token"
        private const val KEY_USER_DATA = "user_data"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_UID = "user_uid"
        private const val KEY_LANGUAGE_PREFERENCE = "language_preference"
    }
    
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = false
    }
    
    // Token management
    fun saveUserToken(token: String) {
        settings.putString(KEY_USER_TOKEN, token)
    }
    
    fun getUserToken(): String? {
        return settings.getStringOrNull(KEY_USER_TOKEN)
    }
    
    fun saveRefreshToken(refreshToken: String) {
        settings.putString(KEY_REFRESH_TOKEN, refreshToken)
    }
    
    fun getRefreshToken(): String? {
        return settings.getStringOrNull(KEY_REFRESH_TOKEN)
    }
    
    // User data management
    fun saveUserData(user: User) {
        try {
            val userJson = json.encodeToString(user)
            settings.putString(KEY_USER_DATA, userJson)
            settings.putString(KEY_USER_EMAIL, user.email)
            settings.putString(KEY_USER_UID, user.uid)
            settings.putBoolean(KEY_IS_LOGGED_IN, true)
        } catch (e: Exception) {
            println("Error saving user data: ${e.message}")
        }
    }
    
    fun getUserData(): User? {
        return try {
            val userJson: String? = settings.getStringOrNull(KEY_USER_DATA)
            if (userJson != null) {
                json.decodeFromString<User>(userJson)
            } else {
                null
            }
        } catch (e: Exception) {
            println("Error retrieving user data: ${e.message}")
            null
        }
    }
    
    fun getUserEmail(): String? {
        return settings.getStringOrNull(KEY_USER_EMAIL)
    }
    
    fun getUserUid(): String? {
        return settings.getStringOrNull(KEY_USER_UID)
    }
    
    fun isLoggedIn(): Boolean {
        return settings.getBooleanOrNull(KEY_IS_LOGGED_IN) ?: false
    }
    
    // Session management
    fun setLoggedIn(isLoggedIn: Boolean) {
        settings.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)
    }
    
    // Language preference management
    fun saveLanguagePreference(languageCode: String) {
        settings.putString(KEY_LANGUAGE_PREFERENCE, languageCode)
    }
    
    fun getLanguagePreference(): String? {
        return settings.getStringOrNull(KEY_LANGUAGE_PREFERENCE)
    }
    
    // Clear all data (logout)
    fun clearAllData() {
        settings.remove(KEY_USER_TOKEN)
        settings.remove(KEY_REFRESH_TOKEN)
        settings.remove(KEY_USER_DATA)
        settings.remove(KEY_IS_LOGGED_IN)
        settings.remove(KEY_USER_EMAIL)
        settings.remove(KEY_USER_UID)
        // Note: We keep language preference even after logout
        // settings.remove(KEY_LANGUAGE_PREFERENCE)
    }
    
    // Check if user session is valid
    fun hasValidSession(): Boolean {
        return isLoggedIn() && getUserToken() != null && getUserData() != null
    }
    
    // Get all stored keys for debugging (not available on all platforms)
    fun getAllKeys(): Set<String> {
        return try {
            settings.keys
        } catch (e: Exception) {
            // Fallback for platforms that don't support keys property
            emptySet()
        }
    }
}