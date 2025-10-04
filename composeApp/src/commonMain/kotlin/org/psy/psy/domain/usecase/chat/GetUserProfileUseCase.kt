package org.psy.psy.domain.usecase.chat

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.UserProfile
import org.psy.psy.data.models.UserRole

/**
 * Use case for getting user profile data for chat functionality
 * Leverages existing FirebaseService methods to avoid code duplication
 */
class GetUserProfileUseCase(
    private val firebaseService: FirebaseService
) {
    
    /**
     * Get user profile from Firestore using existing FirebaseService method
     */
    suspend operator fun invoke(userId: String): UserProfile? {
        return try {
            val user = firebaseService.getUserFromFirestore(userId)
            user?.let { 
                UserProfile(
                    uid = it.uid?:"",
                    displayName = it.displayName?:"",
                    email = it.email?:"",
                    profileImageUrl = null, // Not available in User model
                    role = it.getRole(),
                    isOnline = false, // Default value
                    lastSeen = null, // Not available in User model
                    bio = null // Not available in User model
                )
            }
        } catch (e: Exception) {
            println("🔥 [CHAT USECASE ERROR] Failed to get user profile: ${e.message}")
            null
        }
    }
    
    /**
     * Get multiple user profiles for conversation participants
     */
    suspend fun getMultipleUserProfiles(userIds: List<String>): List<UserProfile> {
        return userIds.mapNotNull { userId ->
            invoke(userId)
        }
    }
}
