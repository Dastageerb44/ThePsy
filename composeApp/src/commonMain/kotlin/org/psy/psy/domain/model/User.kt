package org.psy.psy.domain.model

import kotlinx.datetime.Clock
import kotlinx.serialization.Serializable
import org.psy.psy.data.models.UserRole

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
    val isEmailVerified: Boolean = false,
    val createdAt: Long = Clock.System.now().toEpochMilliseconds()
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
    val errorMessage: String? = null
)

/**
 * Domain model for registration data
 */
@Serializable
data class RegisterUserData(
    val name: String,
    val email: String,
    val password: String,
    val confirmPassword: String,
    val phoneNumber: String?,
    val role: UserRole
)