package org.psy.psy.domain.usecase.auth

import org.psy.psy.data.firebase.ChatService
import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.repository.ChatRepositoryFirebase
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.User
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

            val randomTherapist = therapists.random()

            val conversationSaved = chatRepository.createConversation(randomTherapist.uid?:"", patientId)
            if (conversationSaved?.isEmpty() == true) {
                return MatchResult(
                    isSuccess = false,
                    errorMessage = "Failed to save conversation"
                )
            }


            localStorageService.saveMatchedTherapist(randomTherapist)

            val updateSuccess = firebaseService.updateUserTherapistAndConversation(
                patientId = patientId,
                therapistId = randomTherapist.uid?:"",
                conversationId = conversationSaved ?: ""
            )
            
            if (!updateSuccess) {
                return MatchResult(
                    isSuccess = false,
                    errorMessage = "Failed to update patient with therapist assignment"
                )
            }
            
            MatchResult(
                isSuccess = true,
                matchedTherapist = randomTherapist,
                conversation = conversationSaved ?: ""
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
    val matchedTherapist: User? = null,
    val conversation: String? = null,
    val errorMessage: String? = null
)
