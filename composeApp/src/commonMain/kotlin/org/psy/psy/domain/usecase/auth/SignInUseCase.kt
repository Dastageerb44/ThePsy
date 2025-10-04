package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for user sign-in following Clean Architecture principles
 */
class SignInUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(email: String, password: String): AuthResult {
        if (email.isBlank()) {
            return AuthResult(
                isSuccess = false,
                errorMessage = "Email cannot be empty"
            )
        }
        
        if (password.isBlank()) {
            return AuthResult(
                isSuccess = false,
                errorMessage = "Password cannot be empty"
            )
        }
        return try {
            val result = authRepository.signIn(email, password)

//            if (result.isSuccess) {
//                val isEmailVerified = authRepository.isEmailVerified()
//                return if (!isEmailVerified) {
//                    result.copy(
//                        requiresEmailVerification = true,
//                        errorMessage = "Please verify your email address. Check your inbox for a verification email."
//                    )
//                } else {
//                    result.copy(
//                        requiresEmailVerification = false
//                    )
//                }
//            }
            
            result
        } catch (e: Exception) {
            AuthResult(
                isSuccess = false,
                errorMessage = e.message ?: "Sign-in failed"
            )
        }
    }
}