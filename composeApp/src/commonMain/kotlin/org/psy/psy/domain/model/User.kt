package org.psy.psy.domain.model


import kotlinx.serialization.Serializable
import org.psy.psy.data.models.UserRole
import org.psy.psy.utils.TimeProvider

/**
 * Domain model for User entity
 */
@Serializable
data class User(
    val uid: String,
    val email: String,
    val displayName: String,
    val role: UserRole,
    val phoneNumber: String? = null,
    val gender: String? = null,
    val genderOther: String? = null,
    val therapyType: String? = null,
    val questionnaireAnswers: QuestionnaireAnswers? = null, // Completed questionnaire answers
    val assignedTherapist: String? = null,   // Assigned therapist UID for patients
    val conversationId: String? = null, // Conversation ID for chat
    val isEmailVerified: Boolean = false,
    val createdAt: Long = TimeProvider.currentTimeMillis(),
)

/**
 * Domain model for authentication result
 */
@Serializable
data class AuthResult(
    val user: User?,
    val idToken: String?,
    val refreshToken: String?,
    val isSuccess: Boolean,
    val errorMessage: String? = null,
    val requiresEmailVerification: Boolean = false
)

/**
 * Domain model for registration data
 */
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

/**
 * Represents a questionnaire answer pair (optionId, customValue)
 * - optionId: The ID of the selected option (for localization)
 * - customValue: Custom text for "specify" fields, null for regular options
 */
@Serializable
data class QuestionnaireAnswerPair(
    val optionId: String,
    val customValue: String? = null
)

/**
 * Represents questionnaire answers in array format
 * Each question can have multiple answers (for multi-choice questions)
 */
@Serializable
data class QuestionnaireAnswers(
    val answers: List<QuestionnaireAnswerPair>
)