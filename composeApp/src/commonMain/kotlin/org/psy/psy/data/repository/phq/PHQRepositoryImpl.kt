package org.psy.psy.data.repository.phq

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.PHQAnswers
import org.psy.psy.domain.repository.phq.PHQRepository

class PHQRepositoryImpl(
    private val firebaseService: FirebaseService
) : PHQRepository {
    override suspend fun submitAnswers(answers: PHQAnswers): Result<Unit> {
        return firebaseService.submitPhqAnswers(answers)
    }
}