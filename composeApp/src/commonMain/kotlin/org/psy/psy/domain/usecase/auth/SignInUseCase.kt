package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for user sign-in following Clean Architecture principles
 */
class SignInUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(email: String, password: String): AuthResult {
        // Validate input data
        if (email.isBlank()) {
            return AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Email cannot be empty"
            )
        }
        
        if (password.isBlank()) {
            return AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Password cannot be empty"
            )
        }
        
        // Perform sign-in
        return try {
            val result = authRepository.signIn(email, password)
            
            // If sign-in successful, check email verification status
            if (result.isSuccess && result.user != null) {
                val isEmailVerified = authRepository.isEmailVerified()
                if (!isEmailVerified) {
                    println("⚠️ User ${result.user.email} is not email verified")
                    // Update the user object with current verification status
                    val updatedUser = result.user.copy(isEmailVerified = false)
                    return result.copy(
                        user = updatedUser,
                        requiresEmailVerification = true,
                        errorMessage = "Please verify your email address. Check your inbox for a verification email."
                    )
                } else {
                    println("✅ User ${result.user.email} is email verified")
                    // Update the user object with current verification status
                    val updatedUser = result.user.copy(isEmailVerified = true)
                    return result.copy(
                        user = updatedUser,
                        requiresEmailVerification = false
                    )
                }
            }
            
            result
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message ?: "Sign-in failed"
            )
        }
    }
}