package data.models

import kotlinx.serialization.Serializable

@Serializable
sealed class ApiResponse<out T> {
    @Serializable
    data class Success<T>(val data: T) : ApiResponse<T>()
    
    @Serializable
    data class Error(
        val message: String,
        val code: Int? = null,
        val details: String? = null
    ) : ApiResponse<Nothing>()
    
    @Serializable
    data object Loading : ApiResponse<Nothing>()
}

@Serializable
data class AuthResponse(
    val success: Boolean,
    val message: String,
    val user: User? = null,
    val token: String? = null
)

@Serializable
data class User(
    val id: String,
    val email: String,
    val name: String,
    val phoneNumber: String,
    val role: String,
    val isEmailVerified: Boolean = false
)

@Serializable
data class SignUpRequest(
    val email: String,
    val password: String,
    val name: String,
    val phoneNumber: String,
    val role: String
)

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class EmailVerificationRequest(
    val email: String,
    val verificationCode: String
)