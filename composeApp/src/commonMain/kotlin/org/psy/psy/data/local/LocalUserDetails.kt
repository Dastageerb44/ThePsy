package org.psy.psy.data.local

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable
import org.psy.psy.domain.model.PatientDetails
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.SelfCareAssessment
import org.psy.psy.domain.model.TherapistDetails

@Serializable
data class LocalTherapistDetails(
    val specialization: String? = null,
    val country: String? = null,
    val cvLink: String? = null,
    val message: String? = null,
    val upcomingSessions: Int = 0,
    val completedSessions: Int = 0,
    val rescheduledSessions: Int = 0,
)

fun LocalTherapistDetails.toTherapistDetails(): TherapistDetails {
    return TherapistDetails(
        specialization = specialization,
        country = country,
        cvLink = cvLink,
        message = message,
        upcomingSessions = upcomingSessions,
        completedSessions = completedSessions,
        rescheduledSessions = rescheduledSessions
    )
}

fun TherapistDetails.toLocalTherapistDetails(): LocalTherapistDetails {
    return LocalTherapistDetails(
        specialization = specialization,
        country = country,
        cvLink = cvLink,
        message = message,
        upcomingSessions = upcomingSessions,
        completedSessions = completedSessions,
        rescheduledSessions = rescheduledSessions
    )
}

@Serializable
data class LocalPatientDetails(
    val therapyType: String? = null,
    val questionnaireAnswers: QuestionnaireAnswers? = null,
    val assignedTherapist: String? = null,
    val conversationId: String? = null,
    val selfCareAssessment: LocalSelfCareAssessment? = null,
    val lastPhqTaken: Long? = null
)

fun LocalPatientDetails.toPatientDetails(): PatientDetails {
    return PatientDetails(
        therapyType = therapyType,
        questionnaireAnswers = questionnaireAnswers,
        assignedTherapist = assignedTherapist,
        conversationId = conversationId,
        selfCareAssessment = selfCareAssessment?.toSelfCareAssessment(),
        lastPhqTaken = lastPhqTaken?.let { Timestamp(it, 0) }
    )
}

fun PatientDetails.toLocalPatientDetails(): LocalPatientDetails {
    return LocalPatientDetails(
        therapyType = therapyType,
        questionnaireAnswers = questionnaireAnswers,
        assignedTherapist = assignedTherapist,
        conversationId = conversationId,
        selfCareAssessment = selfCareAssessment?.toLocalSelfCareAssessment(),
        lastPhqTaken = lastPhqTaken?.seconds
    )
}

@Serializable
data class LocalSelfCareAssessment(
    val timestamp: Long,
    val responses: List<org.psy.psy.domain.model.QuestionResponse> = emptyList()
)

fun LocalSelfCareAssessment.toSelfCareAssessment(): SelfCareAssessment {
    return SelfCareAssessment(
        timestamp = Timestamp(this.timestamp, 0),
        responses = responses
    )
}

fun SelfCareAssessment.toLocalSelfCareAssessment(): LocalSelfCareAssessment {
    return LocalSelfCareAssessment(
        timestamp = this.timestamp.seconds,
        responses = responses
    )
}
