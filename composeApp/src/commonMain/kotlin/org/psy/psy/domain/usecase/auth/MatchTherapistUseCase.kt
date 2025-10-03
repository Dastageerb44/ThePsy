package org.psy.psy.domain.usecase.auth

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.MatchedTherapist
import org.psy.psy.domain.model.Conversation
import org.psy.psy.data.models.UserRole
import org.psy.psy.utils.TimeProvider

class MatchTherapistUseCase(
    private val firebaseService: FirebaseService
) {
    /**
     * Match a patient with a random therapist
     * Returns the matched therapist and creates a conversation
     */
    suspend operator fun invoke(patientId: String): MatchResult {
        return try {
            // Get all therapists from Firestore
            val therapists = firebaseService.getAllTherapists()
            
            if (therapists.isEmpty()) {
                return MatchResult(
                    isSuccess = false,
                    errorMessage = "No therapists available for matching"
                )
            }
            
            // Randomly select a therapist
            val randomTherapist = therapists.random()
            
            // Create conversation with generic document ID
            val conversationId = firebaseService.generateDocumentId()
            val conversation = Conversation(
                conversationId = conversationId,
                therapistId = randomTherapist.uid,
                patientId = patientId,
                createdAt = TimeProvider.currentTimeMillis()
            )
            
            // Save conversation to Firestore
            val conversationSaved = firebaseService.saveConversation(conversation)
            if (!conversationSaved) {
                return MatchResult(
                    isSuccess = false,
                    errorMessage = "Failed to save conversation"
                )
            }
            
            // Create matched therapist object
            val matchedTherapist = MatchedTherapist(
                therapistId = randomTherapist.uid,
                displayName = randomTherapist.displayName,
                email = randomTherapist.email,
                profileImageUrl = null, // Will be loaded separately if needed
                specialization = null, // Will be added to User model if needed
                experience = null,
                rating = null
            )
            
            // Update patient's assigned therapist and conversation ID
            val updateSuccess = firebaseService.updateUserTherapistAndConversation(
                patientId = patientId,
                therapistId = randomTherapist.uid,
                conversationId = conversationId
            )
            
            if (!updateSuccess) {
                return MatchResult(
                    isSuccess = false,
                    errorMessage = "Failed to update patient with therapist assignment"
                )
            }
            
            MatchResult(
                isSuccess = true,
                matchedTherapist = matchedTherapist,
                conversation = conversation
            )
            
        } catch (e: Exception) {
            MatchResult(
                isSuccess = false,
                errorMessage = "Error during therapist matching: ${e.message}"
            )
        }
    }
}

data class MatchResult(
    val isSuccess: Boolean,
    val matchedTherapist: MatchedTherapist? = null,
    val conversation: Conversation? = null,
    val errorMessage: String? = null
)
