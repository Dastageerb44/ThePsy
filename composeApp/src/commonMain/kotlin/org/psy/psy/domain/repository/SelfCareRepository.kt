package org.psy.psy.domain.repository

import org.psy.psy.domain.model.SelfCareAssessment

interface SelfCareRepository {
    suspend fun submitAssessment(userId: String, assessment: SelfCareAssessment) : Result<Unit>
}