package org.psy.psy.domain.usecase.auth

import org.psy.psy.data.firebase.ChatService
import org.psy.psy.data.firebase.Conversation
import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.repository.ChatRepositoryFirebase
import org.psy.psy.domain.model.MatchedTherapist
import org.psy.psy.domain.repository.ChatRepository
import org.psy.psy.utils.TimeProvider

class MatchTherapistUseCase(
    private val firebaseService: FirebaseService,
    private val localStorageService: LocalStorageService,
    private val chatRepository: ChatRepositoryFirebase
) {

    suspend operator fun invoke(patientId: String): MatchResult {
        return try {
            val therapists = firebaseService.getAllTherapists()
            
            if (therapists.isEmpty()) {
                return MatchResult(
                    isSuccess = false,
                    errorMessage = "No therapists available for matching"
                )
            }
            
            // Randomly select a therapist
            val randomTherapist = therapists.random()

            val conversationSaved = chatRepository.createConversation(randomTherapist.uid?:"", patientId)
            if (!conversationSaved) {
                return MatchResult(
                    isSuccess = false,
                    errorMessage = "Failed to save conversation"
                )
            }

            val matchedTherapist = MatchedTherapist(
                therapistId = randomTherapist.uid?:"",
                displayName = randomTherapist.displayName?:"",
                email = randomTherapist.email?:"",
                profileImageUrl = null, // Will be loaded separately if needed
                specialization = "General Therapy", // Hardcoded as requested
                experience = 5, // Hardcoded as requested
                rating = 4.8f // Hardcoded as requested
            )
            

            localStorageService.saveMatchedTherapist(matchedTherapist)
            
            // Update patient's assigned therapist and conversation ID
            val updateSuccess = firebaseService.updateUserTherapistAndConversation(
                patientId = patientId,
                therapistId = randomTherapist.uid?:"",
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
