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
            authRepository.signIn(email, password)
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