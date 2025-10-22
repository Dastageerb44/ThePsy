package org.psy.psy.data.local

import kotlinx.serialization.Serializable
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
    val therapistDetails: LocalTherapistDetails? = null,
    val patientDetails: LocalPatientDetails? = null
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
        therapistDetails = this.therapistDetails?.toLocalTherapistDetails(),
        patientDetails = this.patientDetails?.toLocalPatientDetails()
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
        therapistDetails = this.therapistDetails?.toTherapistDetails(),
        patientDetails = this.patientDetails?.toPatientDetails()
    )
}

