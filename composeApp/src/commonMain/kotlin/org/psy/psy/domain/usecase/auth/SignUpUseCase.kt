package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.repository.AuthRepository

class SignUpUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(userData: RegisterUserData): AuthResult {
        if (!isValidEmail(userData.email)) {
            return AuthResult(
                isSuccess = false,
                errorMessage = "Invalid email format"
            )
        }
        
        if (!isValidPassword(userData.password)) {
            return AuthResult(
                isSuccess = false,
                errorMessage = "Password must be at least 6 characters"
            )
        }
        
        if (userData.name.isBlank()) {
            return AuthResult(
                isSuccess = false,
                errorMessage = "Name cannot be empty"
            )
        }
        
        // Perform registration
        return try {
            val result = authRepository.signUp(userData)

            if (result.isSuccess) {
                val emailSent = authRepository.sendEmailVerification()

                // Mark that email verification is required
                return result.copy(
                    requiresEmailVerification = true,
                    errorMessage = "Registration successful! Please check your email to verify your account."
                )
            }
            
            result
        } catch (e: Exception) {
            AuthResult(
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