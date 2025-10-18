package org.psy.psy.domain.repository

import org.psy.psy.domain.model.User

interface TherapistProfileRepository {
    suspend fun updateTherapistProfile(user: User): Result<Unit>
}