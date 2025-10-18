package org.psy.psy.data.local

import kotlinx.serialization.Serializable
import org.psy.psy.domain.model.PatientDetails
import org.psy.psy.domain.model.TherapistDetails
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
    val createdAt: Long,
    val therapistDetails: TherapistDetails? = null,
    val patientDetails: PatientDetails? = null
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
        createdAt = this.createdAt.seconds,
        therapistDetails = this.therapistDetails,
        patientDetails = this.patientDetails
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
        createdAt = dev.gitlive.firebase.firestore.Timestamp(this.createdAt, 0),
        therapistDetails = this.therapistDetails,
        patientDetails = this.patientDetails
    )
}
