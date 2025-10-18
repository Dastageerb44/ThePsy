package org.psy.psy.data.local

import kotlinx.serialization.Serializable
import org.psy.psy.domain.model.PHQAnswers
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.User

@Serializable
data class LocalUser(
    val uid: String? = "",
    val email: String? = "",
    val displayName: String? = null,
    val profilePicture: String? = null,
    var role: String? = null,
    val phoneNumber: String? = null,
    val gender: String? = null,
    val genderOther: String? = null,
    val therapyType: String? = null,
    val questionnaireAnswers: QuestionnaireAnswers? = null,
    val assignedTherapist: String? = null,
    val conversationId: String? = null,
    val phqAnswers: PHQAnswers? = null,
    val createdAt: Long,
    val specialization: String? = null,
    val country: String? = null,
    val cvLink: String? = null,
    val message: String? = null
)

fun User.toLocalUser(): LocalUser {
    return LocalUser(
        uid = this.uid,
        email = this.email,
        displayName = this.displayName,
        profilePicture = this.profilePicture,
        role = this.role,
        phoneNumber = this.phoneNumber,
        gender = this.gender,
        genderOther = this.genderOther,
        therapyType = this.therapyType,
        questionnaireAnswers = this.questionnaireAnswers,
        assignedTherapist = this.assignedTherapist,
        conversationId = this.conversationId,
        createdAt = this.createdAt.seconds,
        specialization = this.specialization,
        country = this.country,
        cvLink = this.cvLink,
        message = this.message
    )
}

fun LocalUser.toUser(): User {
    return User(
        uid = this.uid,
        email = this.email,
        displayName = this.displayName,
        profilePicture = this.profilePicture,
        role = this.role,
        phoneNumber = this.phoneNumber,
        gender = this.gender,
        genderOther = this.genderOther,
        therapyType = this.therapyType,
        questionnaireAnswers = this.questionnaireAnswers,
        assignedTherapist = this.assignedTherapist,
        conversationId = this.conversationId,
        createdAt = dev.gitlive.firebase.firestore.Timestamp(this.createdAt, 0),
        specialization = this.specialization,
        country = this.country,
        cvLink = this.cvLink,
        message = this.message
    )
}
