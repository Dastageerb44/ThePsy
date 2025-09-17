package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for getting current authenticated user
 */
class GetCurrentUserUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(): User? {
        return try {
            authRepository.getCurrentUser()
        } catch (e: Exception) {
            null
        }
    }
}