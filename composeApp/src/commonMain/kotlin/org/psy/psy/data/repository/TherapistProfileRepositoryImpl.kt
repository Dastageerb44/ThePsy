package org.psy.psy.data.repository

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.TherapistProfileRepository

class TherapistProfileRepositoryImpl(
    private val firebaseService: FirebaseService
) : TherapistProfileRepository {

    override suspend fun updateTherapistProfile(user: User): Result<Unit> {
        return try {
            val success = firebaseService.updateUserProfile(user)
            if (success) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Failed to update user profile"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}