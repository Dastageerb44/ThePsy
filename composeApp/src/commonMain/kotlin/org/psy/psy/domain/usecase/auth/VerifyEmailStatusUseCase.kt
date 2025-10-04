package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.repository.AuthRepository

class VerifyEmailStatusUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(): Boolean {
        return try {
           return authRepository.sendEmailVerification()
        } catch (e: Exception) {
            false
        }
    }
}
