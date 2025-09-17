package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for user logout
 * Clears all user data and tokens from local storage
 */
class LogoutUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): Boolean {
        return authRepository.signOut()
    }
}