package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.repository.AuthRepository

class AssignTherapistUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(patientUid: String, therapistUid: String): Boolean {
        return authRepository.assignTherapistToPatient(patientUid, therapistUid)
    }
}
