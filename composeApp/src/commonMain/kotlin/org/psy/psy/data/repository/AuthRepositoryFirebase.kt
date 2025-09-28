package org.psy.psy.data.repository

import org.psy.psy.data.firebase.FirebaseAuth
import org.psy.psy.data.firebase.FirebaseFirestore
import org.psy.psy.data.firebase.AuthResult
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.AuthResult as DomainAuthResult
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.repository.AuthRepository

/**
 * Firebase SDK-based AuthRepository implementation
 * Uses platform-specific Firebase SDKs instead of REST API
 */
class AuthRepositoryFirebase(
    private val firebaseAuth: FirebaseAuth,
    private val firebaseFirestore: FirebaseFirestore,
    private val localStorageService: LocalStorageService
) : AuthRepository {
    
    private var currentUser: User? = null
    private var currentIdToken: String? = null
    
    override suspend fun signUp(userData: RegisterUserData): DomainAuthResult {
        return try {
            val authResult = firebaseAuth.signUp(userData.email, userData.password)
            
            if (authResult.isSuccess && authResult.user != null) {
                val user = authResult.user!!
                
                // Save user to Firestore
                val saveSuccess = firebaseFirestore.saveUser(user)
                if (!saveSuccess) {
                    println("Warning: Failed to save user to Firestore after sign up")
                }
                
                // Save to local storage
                currentUser = user
                currentIdToken = authResult.idToken
                
                localStorageService.saveUserData(user)
                authResult.idToken?.let { localStorageService.saveUserToken(it) }
                localStorageService.setLoggedIn(true)
                
                DomainAuthResult(
                    user = user,
                    idToken = authResult.idToken,
                    refreshToken = authResult.refreshToken,
                    isSuccess = true
                )
            } else {
                DomainAuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = authResult.errorMessage
                )
            }
        } catch (e: Exception) {
            DomainAuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = "Sign up failed: ${e.message}"
            )
        }
    }
    
    override suspend fun signIn(email: String, password: String): DomainAuthResult {
        return try {
            val authResult = firebaseAuth.signIn(email, password)
            
            if (authResult.isSuccess) {
                // Try to get user data from Firestore
                val firestoreUser = if (authResult.user != null) {
                    // Use the user from auth result, but try to get complete data from Firestore
                    firebaseFirestore.getUser(authResult.user!!.uid) ?: authResult.user!!
                } else {
                    // This shouldn't happen, but handle gracefully
                    null
                }
                
                if (firestoreUser != null) {
                    // Save to local storage
                    currentUser = firestoreUser
                    currentIdToken = authResult.idToken
                    
                    localStorageService.saveUserData(firestoreUser)
                    authResult.idToken?.let { localStorageService.saveUserToken(it) }
                    localStorageService.setLoggedIn(true)
                    
                    DomainAuthResult(
                        user = firestoreUser,
                        idToken = authResult.idToken,
                        refreshToken = authResult.refreshToken,
                        isSuccess = true
                    )
                } else {
                    DomainAuthResult(
                        user = null,
                        idToken = null,
                        refreshToken = null,
                        isSuccess = false,
                        errorMessage = "Failed to load user data"
                    )
                }
            } else {
                DomainAuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = authResult.errorMessage
                )
            }
        } catch (e: Exception) {
            DomainAuthResult(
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
            val success = firebaseAuth.signOut()
            if (success) {
                // Clear local storage
                currentUser = null
                currentIdToken = null
                localStorageService.clearAllData()
                localStorageService.setLoggedIn(false)
            }
            success
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun sendEmailVerification(idToken: String): Boolean {
        return try {
            firebaseAuth.sendEmailVerification()
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun saveUserToFirestore(user: User): Boolean {
        return try {
            firebaseFirestore.saveUser(user)
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun getUserFromFirestore(uid: String): User? {
        return try {
            firebaseFirestore.getUser(uid)
        } catch (e: Exception) {
            null
        }
    }
    
    override suspend fun updateUserQuestionnaireAnswers(uid: String, answers: org.psy.psy.domain.model.QuestionnaireAnswers): Boolean {
        return try {
            val user = currentUser ?: return false
            val updatedUser = user.copy(questionnaireAnswers = answers)
            
            val success = firebaseFirestore.updateUser(uid, updatedUser)
            
            if (success) {
                currentUser = updatedUser
                localStorageService.saveUserData(updatedUser)
            }
            success
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun getCurrentUser(): User? {
        return currentUser ?: firebaseAuth.getCurrentUser()
    }

    override suspend fun refreshToken(refreshToken: String): DomainAuthResult {
        // Firebase SDKs handle token refresh automatically
        // This method is kept for interface compatibility but not needed for SDK implementations
        return DomainAuthResult(
            user = getCurrentUser(),
            idToken = null,
            refreshToken = refreshToken,
            isSuccess = true
        )
    }
}
