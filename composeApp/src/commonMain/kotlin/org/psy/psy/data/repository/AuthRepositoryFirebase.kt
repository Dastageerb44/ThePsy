package org.psy.psy.data.repository

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.MatchedTherapist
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

        override suspend fun signUp(userData: RegisterUserData) =  firebaseService.createUser(userData.email, userData.password)


    override suspend fun getCurrentUser() = firebaseService.auth().currentUser

    override suspend fun signIn(email: String, password: String): AuthResult {
        return try {
            val authResult = firebaseService.signInUser(email, password)

            if (authResult.isSuccess) {
                firebaseService.auth().currentUser?.uid?.let { uid ->
                    val user = firebaseService.getUserFromFirestore(uid)
                    if (user != null) {
                        localStorageService.saveUserData(user)
                        if (user.getRole() == UserRole.PATIENT) {
                            fetchTherapistInfoIfMissing(user)
                            AuthResult(
                                isSuccess = true,
                                errorMessage = "Login successful"
                            )
                        } else {
                            AuthResult(
                                isSuccess = true,
                                errorMessage = "Login successful"
                            )
                        }
                        android.util.Log.d("1234", "getUserFromFirestore: "+user.questionnaireAnswers.toString())

                    } else {
                        AuthResult(
                            isSuccess = false,
                            errorMessage = "No user found"
                        )
                    }

                } ?: run {
                    AuthResult(
                        isSuccess = false,
                        errorMessage = "No user found"
                    )
                }

            } else {
                AuthResult(
                    isSuccess = false,
                    errorMessage = "Sign in failed: ${authResult.errorMessage}"
                )
            }
        } catch (e: Exception) {
            AuthResult(
                isSuccess = false,
                errorMessage = "Sign in failed: ${e.message}"
            )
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
            val updatedUser = user?.copy(questionnaireAnswers = answers)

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

    suspend fun fetchTherapistInfoIfMissing(user: User) {
        if (user.assignedTherapist != null && localStorageService.getMatchedTherapist() == null) {
            val therapistUser = firebaseService.getUserFromFirestore(user.assignedTherapist)
            if (therapistUser != null) {
                val matchedTherapist = MatchedTherapist(
                    therapistId = therapistUser.uid ?:"",
                    displayName = therapistUser.displayName?:"",
                    email = therapistUser.email?:"",
                    profileImageUrl = null,
                    specialization = "General Therapy", // Hardcoded
                    experience = 5, // Hardcoded
                    rating = 4.8f // Hardcoded
                )
                localStorageService.saveMatchedTherapist(matchedTherapist)
            }
        }
    }
    
    override suspend fun getUser(): User? {
        return localStorageService.getUserData()
    }
}
