package org.psy.psy.data.models

import kotlinx.serialization.Serializable

@Serializable
enum class UserRole(val displayName: String) {
    PATIENT("Patient"),
    THERAPIST("Therapist"),
    ADMIN("Admin")
}

@Serializable
data class UserRegistrationData(
    val name: String,
    val email: String,
    val phoneNumber: String,
    val password: String,
    val role: UserRole
)

@Serializable
data class UserLoginData(
    val email: String,
    val password: String,
    val role: UserRole
)

@Serializable
data class AuthState(
    val isAuthenticated: Boolean = false,
    val userRole: UserRole? = null,
    val userId: String? = null,
    val userEmail: String? = null
)