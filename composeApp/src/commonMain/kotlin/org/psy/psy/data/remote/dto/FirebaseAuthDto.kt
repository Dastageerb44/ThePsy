package org.psy.psy.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FirebaseSignUpRequest(
    val email: String,
    val password: String,
    val returnSecureToken: Boolean = true
)

@Serializable
data class FirebaseSignInRequest(
    val email: String,
    val password: String,
    val returnSecureToken: Boolean = true
)

@Serializable
data class FirebaseAuthResponse(
    val localId: String? = null,
    val email: String? = null,
    val displayName: String? = null,
    val idToken: String? = null,
    val refreshToken: String? = null,
    val expiresIn: String? = null,
    val registered: Boolean? = null
)

@Serializable
data class FirebaseErrorResponse(
    val error: FirebaseError
)

@Serializable
data class FirebaseError(
    val code: Int,
    val message: String,
    val errors: List<FirebaseErrorDetail>? = null
)

@Serializable
data class FirebaseErrorDetail(
    val message: String,
    val domain: String,
    val reason: String
)

@Serializable
data class EmailVerificationRequest(
    val requestType: String = "VERIFY_EMAIL",
    val idToken: String
)

@Serializable
data class EmailVerificationResponse(
    val email: String
)

@Serializable
data class TokenExchangeResponse(
    val access_token: String,
    val expires_in: Int,
    val token_type: String
)

@Serializable
data class FirestoreUserDocument(
    val fields: FirestoreUserFields
)

@Serializable
data class FirestoreUserFields(
    val uid: FirestoreStringValue,
    val email: FirestoreStringValue,
    val displayName: FirestoreStringValue,
    val role: FirestoreStringValue,
    val phoneNumber: FirestoreStringValue? = null,
    val gender: FirestoreStringValue? = null,
    val genderOther: FirestoreStringValue? = null,
    val therapyType: FirestoreStringValue? = null,
    val questionnaireAnswers: FirestoreStringValue? = null, // JSON string of questionnaire answers
    val isEmailVerified: FirestoreBooleanValue,
    val createdAt: FirestoreIntegerValue
)

@Serializable
data class FirestoreStringValue(
    val stringValue: String
)

@Serializable
data class FirestoreBooleanValue(
    val booleanValue: Boolean
)

@Serializable
data class FirestoreIntegerValue(
    val integerValue: String
)