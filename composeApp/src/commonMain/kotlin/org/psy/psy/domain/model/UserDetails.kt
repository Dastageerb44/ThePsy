package org.psy.psy.domain.model

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable

@Serializable
data class TherapistDetails(
    val specialization: String? = null,
    val country: String? = null,
    val cvLink: String? = null,
    val message: String? = null,
    val upcomingSessions: Int = 0,
    val completedSessions: Int = 0,
    val rescheduledSessions: Int = 0,
    )

@Serializable
data class PatientDetails(
    val therapyType: String? = null,
    val questionnaireAnswers: QuestionnaireAnswers? = null,
    val assignedTherapist: String? = null,
    val conversationId: String? = null,
    val selfCareAssessment: SelfCareAssessment? = null,
    val lastPhqTaken: dev.gitlive.firebase.firestore.Timestamp? = null
)

@Serializable
data class SelfCareAssessment(
    val timestamp: Timestamp = Timestamp.now(),
    val responses: List<QuestionResponse> = emptyList()
)

@Serializable
data class QuestionResponse(
    val category: String = "",
    val questionIndex: Int = 0,
    val rating: Int? = null,
    val wantsToImprove: Boolean = false
)