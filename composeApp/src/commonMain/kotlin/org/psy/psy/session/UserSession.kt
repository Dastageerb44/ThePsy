package org.psy.psy.session

import androidx.compose.runtime.mutableStateOf
import org.psy.psy.data.models.UserRole

object UserSession {
    var userRole = mutableStateOf(UserRole.PATIENT)
}