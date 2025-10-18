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
    val phqAnswers: PHQAnswers? = null
)