package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for user registration following Clean Architecture principles
 */
class SignUpUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(userData: RegisterUserData): AuthResult {
        // Validate input data
        if (!isValidEmail(userData.email)) {
            return AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Invalid email format"
            )
        }
        
        if (!isValidPassword(userData.password)) {
            return AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Password must be at least 6 characters"
            )
        }
        
        if (userData.name.isBlank()) {
            return AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Name cannot be empty"
            )
        }
        
        // Perform registration
        return try {
            val result = authRepository.signUp(userData)
            
            // If registration successful, send email verification
            if (result.isSuccess && result.idToken != null) {
                authRepository.sendEmailVerification(result.idToken)
            }
            
            result
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message ?: "Registration failed"
            )
        }
    }
    
    private fun isValidEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }
    
    private fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }
}