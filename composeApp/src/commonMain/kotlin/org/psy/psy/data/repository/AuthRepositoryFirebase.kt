package org.psy.psy.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.repository.AuthRepository
import org.psy.psy.data.models.UserRole

/**
 * KMP Firebase-based AuthRepository implementation
 * Uses dev.gitlive Firebase KMP SDK for shared Firebase functionality
 */
class AuthRepositoryFirebase(
    private val firebaseService: FirebaseService,
    private val localStorageService: LocalStorageService
) : AuthRepository {

        override suspend fun signUp(userData: RegisterUserData) =  firebaseService.createUser(userData)


    override suspend fun getCurrentUser() = firebaseService.auth().currentUser

    override suspend fun signIn(email: String, password: String): AuthResult {
        try {
            val authResult = firebaseService.signInUser(email, password)
            if (!authResult.isSuccess) {
                return AuthResult(isSuccess = false, errorMessage = "Sign in failed: ${authResult.errorMessage}")
            }

            val uid = firebaseService.auth().currentUser?.uid
                ?: return AuthResult(isSuccess = false, errorMessage = "User not found after sign-in.")

            val user = firebaseService.getUserFromFirestore(uid)
                ?: return AuthResult(isSuccess = false, errorMessage = "User data not found in database.")

            localStorageService.saveUserData(user)

            if (user.getRole() == UserRole.PATIENT && !user.patientDetails?.assignedTherapist.isNullOrEmpty()) {
                val therapist = getUserById(user.patientDetails?.assignedTherapist!!)
                therapist?.let { localStorageService.saveMatchedTherapist(it) }
            }

            return AuthResult(isSuccess = true, errorMessage = "Login successful")

        } catch (e: Exception) {

            return AuthResult(isSuccess = false, errorMessage = "An unexpected error occurred: ${e.message}")
        }
    }
    
    override suspend fun signOut(): Boolean {
        return try {
            val success = firebaseService.signOutUser()
            if (success) {
                localStorageService.clearAllData()
            }
            success
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun sendEmailVerification(): Boolean {
        return try {
            firebaseService.sendEmailVerification()
        } catch (e: Exception) {
            false
        }
    }

    
    override suspend fun saveUserToFirestore(user: User): Boolean {
        return try {
            firebaseService.saveUserToFirestore(user)
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun getUserFromFirestore(uid: String): User? {
        return try {
            firebaseService.getUserFromFirestore(uid)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun updateUserQuestionnaireAnswers(uid: String, answers: org.psy.psy.domain.model.QuestionnaireAnswers): Boolean {
        return try {

            val user = localStorageService.getUserData()
            val updatedUser = user?.copy(
                patientDetails = user.patientDetails?.copy(
                    questionnaireAnswers = answers
                )
            )

            val success = firebaseService.updateUserQuestionnaireAnswers(uid, answers)

            if (success) {
                updatedUser?.let {
                    localStorageService.saveUserData(updatedUser)
                }
            }
            success
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override suspend fun getUserById(therapistId: String): User? {
        return firebaseService.getUserFromFirestore(therapistId)


    }
    
    override suspend fun getUser(): User? {
        return localStorageService.getUserData()
    }
}
