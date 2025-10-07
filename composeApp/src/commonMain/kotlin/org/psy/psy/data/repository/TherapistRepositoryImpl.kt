package org.psy.psy.data.repository

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.TherapistRepository

class TherapistRepositoryImpl(val firebaseService: FirebaseService) : TherapistRepository {
    override suspend fun getTherapistPatients(): List<User> {

    }
}