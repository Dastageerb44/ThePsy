package org.psy.psy.session

import androidx.compose.runtime.mutableStateOf
import org.psy.psy.data.models.TherapyFor
import org.psy.psy.data.models.UserRole

object UserSession {
    var userRole = mutableStateOf(UserRole.PATIENT)
    var userEmail = mutableStateOf("")
    var therapyFor = mutableStateOf(TherapyFor.INDIVIDUAL)
    var chatRoomId = mutableStateOf<String?>(null)
    
    fun setUserData(email: String, role: UserRole) {
        userEmail.value = email
        userRole.value = role
    }
    
    fun clearUserData() {
        userEmail.value = ""
        userRole.value = UserRole.PATIENT
        therapyFor.value = TherapyFor.INDIVIDUAL
        chatRoomId.value = null
    }
}