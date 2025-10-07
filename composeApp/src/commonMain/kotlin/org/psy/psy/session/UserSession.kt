package org.psy.psy.session

import androidx.compose.runtime.mutableStateOf
import org.psy.psy.data.models.TherapyFor
import org.psy.psy.data.models.UserRole
import org.psy.psy.domain.model.User

object UserSession {
    var userRole = mutableStateOf(UserRole.PATIENT)
    var userEmail = mutableStateOf("")
    var therapyFor = mutableStateOf(TherapyFor.INDIVIDUAL)
    var chatRoomId = mutableStateOf<String?>(null)

    var user = mutableStateOf<User?>(null)

    fun clearUserData() {
        userEmail.value = ""
        userRole.value = UserRole.PATIENT
        therapyFor.value = TherapyFor.INDIVIDUAL
        chatRoomId.value = null
    }
}