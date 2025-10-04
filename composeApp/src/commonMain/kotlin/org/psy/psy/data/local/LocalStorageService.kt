package org.psy.psy.data.local

import com.russhwolf.settings.Settings
import com.russhwolf.settings.get
import com.russhwolf.settings.set
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.MatchedTherapist

/**
 * Local storage service for managing user authentication data
 * Uses multiplatform-settings for cross-platform storage
 */
class LocalStorageService(private val settings: Settings) {
    
    companion object {
        private const val KEY_USER_DATA = "user_data"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_UID = "user_uid"
        private const val KEY_LANGUAGE_PREFERENCE = "language_preference"
        private const val KEY_MATCHED_THERAPIST = "matched_therapist"
    }
    
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = false
    }
    
    
    // User data management
    fun saveUserData(user: User) {
        try {
            val userJson = json.encodeToString(user)
            settings.putString(KEY_USER_DATA, userJson)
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

    
    // Therapist info management
    fun saveMatchedTherapist(therapist: MatchedTherapist) {
        try {
            val therapistJson = json.encodeToString(therapist)
            settings.putString(KEY_MATCHED_THERAPIST, therapistJson)
        } catch (e: Exception) {
            println("❌ Error saving matched therapist: ${e.message}")
        }
    }
    
    fun getMatchedTherapist(): MatchedTherapist? {
        return try {
            val therapistJson: String? = settings.getStringOrNull(KEY_MATCHED_THERAPIST)
            if (therapistJson != null) {
                json.decodeFromString<MatchedTherapist>(therapistJson)
            } else {
                null
            }
        } catch (e: Exception) {
            println("❌ Error retrieving matched therapist: ${e.message}")
            null
        }
    }
    
    // Session management
    
    // Language preference management
    fun saveLanguagePreference(languageCode: String) {
        settings.putString(KEY_LANGUAGE_PREFERENCE, languageCode)
    }
    
    fun getLanguagePreference(): String? {
        return settings.getStringOrNull(KEY_LANGUAGE_PREFERENCE)
    }
    
    // Clear all data (logout)
    fun clearAllData() {
        settings.remove(KEY_USER_DATA)
        settings.remove(KEY_USER_EMAIL)
        settings.remove(KEY_USER_UID)
        settings.remove(KEY_MATCHED_THERAPIST)
    }

}