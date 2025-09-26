package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for updating user questionnaire answers
 */
class UpdateUserQuestionnaireAnswersUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(uid: String, answers: QuestionnaireAnswers): Boolean {
        return authRepository.updateUserQuestionnaireAnswers(uid, answers)
    }
}
