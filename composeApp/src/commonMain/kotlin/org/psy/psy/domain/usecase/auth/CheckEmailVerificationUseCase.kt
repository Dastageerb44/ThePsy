package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for checking email verification status
 */
class CheckEmailVerificationUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(): Boolean {
        return try {
            authRepository.isEmailVerified()
        } catch (e: Exception) {
            println("❌ Error checking email verification status: ${e.message}")
            false
        }
    }
}
