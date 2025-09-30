package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for checking and handling email verification status
 * This can be used to refresh verification status after user clicks verification link
 */
class VerifyEmailStatusUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(): AuthResult {
        return try {
            val currentUser = authRepository.getCurrentUser()
            if (currentUser != null) {
                val isEmailVerified = authRepository.isEmailVerified()
                val updatedUser = currentUser.copy(isEmailVerified = isEmailVerified)
                
                if (isEmailVerified) {
                    println("✅ Email verification confirmed for ${currentUser.email}")
                    AuthResult(
                        user = updatedUser,
                        idToken = null,
                        refreshToken = null,
                        isSuccess = true,
                        requiresEmailVerification = false,
                        errorMessage = "Email verified successfully!"
                    )
                } else {
                    println("⚠️ Email still not verified for ${currentUser.email}")
                    AuthResult(
                        user = updatedUser,
                        idToken = null,
                        refreshToken = null,
                        isSuccess = true,
                        requiresEmailVerification = true,
                        errorMessage = "Email verification still pending. Please check your inbox."
                    )
                }
            } else {
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "No user logged in"
                )
            }
        } catch (e: Exception) {
            println("❌ Error checking email verification status: ${e.message}")
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Failed to check email verification status"
            )
        }
    }
}
