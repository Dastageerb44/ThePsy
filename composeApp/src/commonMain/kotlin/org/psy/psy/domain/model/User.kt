package org.psy.psy.domain.model


import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable
import org.psy.psy.data.models.UserRole

@Serializable
data class User(
    val uid: String? = "",
    val email: String? = "",
    val displayName: String? = null,
    val profilePicture: String? = null,
    var role: String? = null,
    val phoneNumber: String? = null,
    val gender: String? = null,
    val genderOther: String? = null,
    val therapyType: String? = null,
    val questionnaireAnswers: QuestionnaireAnswers? = null, // Completed questionnaire answers
    val assignedTherapist: String? = null,   // Assigned therapist UID for patients
    val conversationId: String? = null, // Conversation ID for chat
    val phqAnswers: PHQAnswers? = null,
    val lastMessage: ChatMessage? = null,
    val createdAt: Timestamp = Timestamp.now(),
    val specialization: String? = null,
    val country: String? = null,
    val cvLink: String? = null,
    val message: String? = null,
    val agreedToTerms: Boolean? = false,
) {
    public fun getRole(): UserRole {
        return UserRole.valueOf(role ?: UserRole.PATIENT.name)
    }
    fun setRole(role: UserRole) {
        this.role = role.name
    }

    fun isTherapistProfileComplete(): Boolean {
        return if (getRole() == UserRole.THERAPIST) {
            !specialization.isNullOrBlank() &&
                    !country.isNullOrBlank() &&
                    !cvLink.isNullOrBlank() &&
                    agreedToTerms == true
        } else {
            true
        }
    }
}

@Serializable
data class AuthResult(
    val isSuccess: Boolean,
    val errorMessage: String? = null,
    val requiresEmailVerification: Boolean = false
)


@Serializable
data class RegisterUserData(
    val name: String,
    val email: String,
    val password: String,
    val phoneNumber: String?,
    val gender: String?,
    val genderOther: String?,
    val therapyType: String? = null, // "individual" or "couple"
    val role: UserRole
)


@Serializable
data class QuestionnaireAnswerPair(
    val optionId: String,
    val customValue: String? = null
)


@Serializable
data class QuestionnaireAnswers(
    val answers: List<QuestionnaireAnswerPair>
)