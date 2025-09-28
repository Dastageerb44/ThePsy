package org.psy.psy.data.firebase

import kotlinx.coroutines.flow.Flow
import org.psy.psy.domain.model.User

/**
 * Common Firebase Auth interface for Kotlin Multiplatform
 * Each platform will provide its own implementation
 */
expect class FirebaseAuth {
    suspend fun signUp(email: String, password: String): AuthResult
    suspend fun signIn(email: String, password: String): AuthResult
    suspend fun signOut(): Boolean
    suspend fun sendEmailVerification(): Boolean
    fun getCurrentUser(): User?
    fun getCurrentIdToken(): String?
}

data class AuthResult(
    val user: User?,
    val idToken: String?,
    val refreshToken: String?,
    val isSuccess: Boolean,
    val errorMessage: String? = null
)
