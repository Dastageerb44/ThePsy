package org.psy.psy.data.repository

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.model.QuestionnaireAnswers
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
    
    private var currentUser: User? = null
    
    override suspend fun signUp(userData: RegisterUserData): AuthResult {
        return try {
            // Create user with Firebase Auth
            android.util.Log.d("1234", "signUp: "+userData.email+" "+userData.password)
            val authResult = firebaseService.createUser(userData.email, userData.password)
            
            if (authResult.isSuccess && authResult.user != null) {
                // Create complete user with registration data
                val completeUser = authResult.user!!.copy(
                    displayName = userData.name,
                    role = userData.role,
                    phoneNumber = userData.phoneNumber,
                    gender = userData.gender,
                    genderOther = userData.genderOther,
                    therapyType = userData.therapyType
                )
                
                // Save complete user to Firestore
                val saveSuccess = firebaseService.saveUserToFirestore(completeUser)
                if (!saveSuccess) {
                    println("Warning: Failed to save user to Firestore after sign up")
                }
                
                // Save to local storage
                currentUser = completeUser
                localStorageService.saveUserData(completeUser)
                localStorageService.setLoggedIn(true)
                
                AuthResult(
                    user = completeUser,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = true
                )
            } else {
                authResult
            }
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Sign up failed: ${e.message}"
            )
        }
    }
    
    override suspend fun signIn(email: String, password: String): AuthResult {
        return try {
            val authResult = firebaseService.signInUser(email, password)
            
            if (authResult.isSuccess && authResult.user != null) {
                val user = authResult.user!!
                
                // Save to local storage
                currentUser = user
                localStorageService.saveUserData(user)
                localStorageService.setLoggedIn(true)
                
                AuthResult(
                    user = user,
                    idToken = null, // No longer using tokens
                    refreshToken = null,
                    isSuccess = true
                )
            } else {
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "Failed to sign in"
                )
            }
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Sign in failed: ${e.message}"
            )
        }
    }
    
    override suspend fun signOut(): Boolean {
        return try {
            val success = firebaseService.signOutUser()
            if (success) {
                // Clear local storage
                currentUser = null
                localStorageService.clearAllData()
                localStorageService.setLoggedIn(false)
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

    override suspend fun isEmailVerified(): Boolean {
        return try {
            firebaseService.isEmailVerified()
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
    
    override suspend fun getAllTherapists(): List<User> {
        return try {
            firebaseService.getAllTherapists()
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    override suspend fun assignTherapistToPatient(patientUid: String, therapistUid: String): Boolean {
        return try {
            firebaseService.assignTherapistToPatient(patientUid, therapistUid)
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun updateUserQuestionnaireAnswers(uid: String, answers: org.psy.psy.domain.model.QuestionnaireAnswers): Boolean {
        return try {
            println("🔄 [AuthRepository] Starting questionnaire update for user: $uid")
            println("🔄 [AuthRepository] Current user exists: ${currentUser != null}")
            
            val user = currentUser ?: run {
                println("❌ [AuthRepository] No current user found")
                return false
            }
            
            val updatedUser = user.copy(questionnaireAnswers = answers)
            println("🔄 [AuthRepository] Created updated user with questionnaire answers")
            
            // Use the dedicated questionnaire update method
            println("🔄 [AuthRepository] Calling firebaseService.updateUserQuestionnaireAnswers...")
            val success = firebaseService.updateUserQuestionnaireAnswers(uid, answers)
            println("🔄 [AuthRepository] Firebase service returned: $success")
            
            if (success) {
                currentUser = updatedUser
                localStorageService.saveUserData(updatedUser)
                println("✅ Questionnaire answers updated in Firebase and local storage")
            } else {
                println("❌ Failed to update questionnaire answers in Firebase")
            }
            success
        } catch (e: Exception) {
            println("❌ Error updating questionnaire answers: ${e.message}")
            e.printStackTrace()
            false
        }
    }
    
    override suspend fun getCurrentUser(): User? {
        return currentUser ?: run {
            println("🔄 [AuthRepository] No current user in memory, checking local storage...")
            
            // First try to get from local storage to avoid repeated Firebase calls
            val localUser = localStorageService.getUserData()
            if (localUser != null) {
                println("🔄 [AuthRepository] Found user in local storage: ${localUser.uid}")
                println("🔄 [AuthRepository] User email: ${localUser.email}")
                
                // Check if this is a mock user
                if (localUser.uid.startsWith("mock-uid-")) {
                    println("⚠️ [AuthRepository] Mock user detected in local storage, clearing it...")
                    localStorageService.clearAllData()
                    currentUser = null
                } else {
                    // Check if local user has complete data (questionnaire and therapy type)
                    val hasCompleteData = localUser.questionnaireAnswers != null && 
                                         !localUser.therapyType.isNullOrEmpty()
                    
                    if (hasCompleteData) {
                        currentUser = localUser
                        println("✅ Loaded complete user data from local storage: ${localUser.email}")
                        return localUser
                    } else {
                        println("⚠️ Local user data incomplete, fetching from Firebase")
                    }
                }
            }
            
            // Fetch complete user data from Firebase
            println("🔄 [AuthRepository] Fetching user from Firebase...")
            val firebaseUser = firebaseService.getCurrentUser()
            if (firebaseUser != null) {
                currentUser = firebaseUser
                localStorageService.saveUserData(firebaseUser)
                println("✅ Loaded complete user data from Firebase: ${firebaseUser.email}")
                println("✅ Questionnaire answers: ${firebaseUser.questionnaireAnswers != null}")
                println("✅ Therapy type: ${firebaseUser.therapyType}")
            } else {
                println("❌ [AuthRepository] No user found in Firebase Auth")
            }
            firebaseUser
        }
    }
    
    override suspend fun refreshToken(refreshToken: String): AuthResult {
        // No longer using tokens - just return current user state
        return AuthResult(
            user = getCurrentUser(),
            idToken = null,
            refreshToken = null,
            isSuccess = getCurrentUser() != null
        )
    }
}
