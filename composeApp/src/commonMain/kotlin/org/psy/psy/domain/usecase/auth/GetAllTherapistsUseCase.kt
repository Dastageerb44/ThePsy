package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.AuthRepository

class GetAllTherapistsUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(): List<User> {
        return authRepository.getAllTherapists()
    }
}
