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
        prettyPrint = true
        explicitNulls = false
    }
    
    
    // User data management
    fun saveUserData(user: User) {
        try {
            val localUser = user.toLocalUser()
            val userJson = json.encodeToString(localUser)
            settings.putString(KEY_USER_DATA, userJson)
        } catch (e: Exception) {
            println("Error saving user data: ${e.message}")
        }
    }

    fun getUserData(): User? {
        return try {
            val userJson: String? = settings.getStringOrNull(KEY_USER_DATA)
            if (userJson != null) {
                json.decodeFromString<LocalUser>(userJson).toUser()
            } else {
                null
            }
        } catch (e: Exception) {
            println("Error retrieving user data: ${e.message}")
            null
        }
    }


    // Therapist info management
    fun saveMatchedTherapist(therapist: User) {
        try {
            val localTherapist = therapist.toLocalUser()
            val therapistJson = json.encodeToString(localTherapist)
            settings.putString(KEY_MATCHED_THERAPIST, therapistJson)
        } catch (e: Exception) {
            println("❌ Error saving matched therapist: ${e.message}")
        }
    }

    fun getMatchedTherapist(): User? {
        return try {
            val therapistJson: String? = settings.getStringOrNull(KEY_MATCHED_THERAPIST)
            if (therapistJson != null) {
                json.decodeFromString<LocalUser>(therapistJson).toUser()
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