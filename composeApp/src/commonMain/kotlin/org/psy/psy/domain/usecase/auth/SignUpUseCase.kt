package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.repository.AuthRepository

class SignUpUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(userData: RegisterUserData): AuthResult {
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

            if (result.isSuccess && result.user != null) {
                val emailSent = authRepository.sendEmailVerification()
                if (emailSent) {
                    println("✅ Email verification sent successfully to ${result.user.email}")
                } else {
                    println("⚠️ Failed to send email verification to ${result.user.email}")
                }
                
                // Mark that email verification is required
                return result.copy(
                    requiresEmailVerification = true,
                    errorMessage = "Registration successful! Please check your email to verify your account."
                )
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