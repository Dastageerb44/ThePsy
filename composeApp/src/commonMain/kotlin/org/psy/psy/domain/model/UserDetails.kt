package org.psy.psy.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class TherapistDetails(
    val specialization: String? = null,
    val country: String? = null,
    val cvLink: String? = null,
    val message: String? = null,
    val agreedToTerms: Boolean? = false
)

@Serializable
data class PatientDetails(
    val therapyType: String? = null,
    val questionnaireAnswers: QuestionnaireAnswers? = null,
    val assignedTherapist: String? = null,
    val conversationId: String? = null,
    val phqAnswers: PHQAnswers? = null,
    val selfCareAssessment: SelfCareAssessment? = null
)

@Serializable
data class SelfCareAssessment(
    val timestamp: Long = 0,
    val responses: List<QuestionResponse> = emptyList()
)

@Serializable
data class QuestionResponse(
    val category: String = "",
    val questionIndex: Int = 0,
    val rating: Int? = null,
    val wantsToImprove: Boolean = false
)