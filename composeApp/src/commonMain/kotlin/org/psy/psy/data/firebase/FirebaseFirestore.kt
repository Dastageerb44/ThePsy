package org.psy.psy.data.firebase

import kotlinx.coroutines.flow.Flow
import org.psy.psy.domain.model.User

/**
 * Common Firebase Firestore interface for Kotlin Multiplatform
 * Each platform will provide its own implementation
 */
expect class FirebaseFirestore {
    suspend fun saveUser(user: User): Boolean
    suspend fun getUser(uid: String): User?
    suspend fun updateUser(uid: String, user: User): Boolean
    suspend fun updateUserQuestionnaireAnswers(uid: String, answers: String): Boolean
}
