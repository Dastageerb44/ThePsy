package org.psy.psy.domain.usecase.chat

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.User


/**
 * Use case for getting user profile data for chat functionality
 * Leverages existing FirebaseService methods to avoid code duplication
 */
class GetUserProfileUseCase(
    private val firebaseService: FirebaseService
) {
    
    suspend operator fun invoke(userId: String): User? {
        return try {
            val user = firebaseService.getUserFromFirestore(userId)
            return  user
        } catch (e: Exception) {
            null
        }
    }

}
