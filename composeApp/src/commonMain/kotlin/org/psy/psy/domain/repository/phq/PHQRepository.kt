package org.psy.psy.domain.repository.phq

import org.psy.psy.domain.model.PHQAnswers

interface PHQRepository {
    suspend fun submitAnswers(answers: PHQAnswers): Result<Unit>
}