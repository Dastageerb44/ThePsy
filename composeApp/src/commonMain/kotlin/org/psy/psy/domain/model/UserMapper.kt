package org.psy.psy.domain.model

import org.psy.psy.data.local.LocalUser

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
        phqAnswers = this.phqAnswers,
        createdAt = this.createdAt.seconds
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
        phqAnswers = this.phqAnswers,
        createdAt = dev.gitlive.firebase.firestore.Timestamp(this.createdAt, 0)
    )
}
