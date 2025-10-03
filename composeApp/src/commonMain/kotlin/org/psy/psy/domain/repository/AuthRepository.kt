package org.psy.psy.domain.repository

import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.model.User

/**
 * Domain repository interface for authentication operations
 * Following Clean Architecture principles
 */
interface AuthRepository {
    suspend fun signUp(userData: RegisterUserData): AuthResult
    suspend fun signIn(email: String, password: String): AuthResult
    suspend fun signOut(): Boolean
    suspend fun sendEmailVerification(): Boolean
    suspend fun isEmailVerified(): Boolean
    suspend fun getCurrentUser(): User?
    suspend fun refreshToken(refreshToken: String): AuthResult
    suspend fun saveUserToFirestore(user: User): Boolean
    suspend fun getUserFromFirestore(uid: String): User?
    suspend fun updateUserQuestionnaireAnswers(uid: String, answers: QuestionnaireAnswers): Boolean
    suspend fun getAllTherapists(): List<User>
    suspend fun assignTherapistToPatient(patientUid: String, therapistUid: String): Boolean
}