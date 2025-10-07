package org.psy.psy.domain.repository

import org.psy.psy.domain.model.User

interface TherapistRepository {

    suspend fun getTherapistPatients(): List<User>

}