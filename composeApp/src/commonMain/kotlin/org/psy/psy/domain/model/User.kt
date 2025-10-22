package org.psy.psy.domain.model


import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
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
    @Transient
    val lastMessage: ChatMessage? = null,
    val createdAt: Timestamp = Timestamp.now(),
    val therapistDetails: TherapistDetails? = null,
    val patientDetails: PatientDetails? = null
) {
    public fun getRole(): UserRole {
        return UserRole.valueOf(role ?: UserRole.PATIENT.name)
    }
    fun setRole(role: UserRole) {
        this.role = role.name
    }

    fun isTherapistProfileComplete(): Boolean {
        return if (getRole() == UserRole.THERAPIST) {
            !therapistDetails?.specialization.isNullOrBlank() &&
                    !therapistDetails?.country.isNullOrBlank() &&
                    !therapistDetails?.cvLink.isNullOrBlank()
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