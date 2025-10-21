package org.psy.psy.data.repository

import org.psy.psy.domain.model.SelfCareAssessment
import org.psy.psy.domain.repository.SelfCareRepository
import org.psy.psy.data.firebase.FirebaseService

class SelfCareRepositoryImpl(private val firebaseService: FirebaseService) : SelfCareRepository {
    override suspend fun submitAssessment(userId: String, assessment: SelfCareAssessment): Result<Unit> {
        return firebaseService.submitSelfCareAssessment(userId, assessment)
    }
}