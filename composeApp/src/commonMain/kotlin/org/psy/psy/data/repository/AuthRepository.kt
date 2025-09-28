package org.psy.psy.data.repository

import kotlinx.serialization.json.Json
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.models.UserRole
import org.psy.psy.data.remote.FirebaseApiService
import org.psy.psy.data.remote.dto.*
import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.AuthRepository as DomainAuthRepository

/**
 * Implementation of AuthRepository using Ktor-based Firebase API
 * Following Clean Architecture principles
 */
class AuthRepositoryImpl(
    private val firebaseApiService: FirebaseApiService,
    private val localStorageService: LocalStorageService
) : DomainAuthRepository {
    
    private var currentUser: User? = null
    private var currentIdToken: String? = null
    private var currentRefreshToken: String? = null
    
    override suspend fun signUp(userData: RegisterUserData): AuthResult {
        return try {
            // Sign up with Firebase Auth
            val authResponse = firebaseApiService.signUp(userData.email, userData.password)
            
            if (authResponse.localId != null && authResponse.idToken != null) {
                // Create user object
                val user = User(
                    uid = authResponse.localId,
                    email = userData.email,
                    displayName = userData.name,
                    role = userData.role,
                    phoneNumber = userData.phoneNumber,
                    gender = userData.gender,
                    genderOther = userData.genderOther,
                    therapyType = userData.therapyType,
                    isEmailVerified = false
                )
                
                // Save user to Firestore
                val firestoreUser = createFirestoreUserDocument(user)
                val saved = firebaseApiService.saveUserToFirestore(user.uid, firestoreUser)
                
                if (saved) {
                    currentUser = user
                    currentIdToken = authResponse.idToken
                    currentRefreshToken = authResponse.refreshToken
                    
                    // Save to local storage
                    localStorageService.saveUserToken(authResponse.idToken)
                    authResponse.refreshToken?.let { localStorageService.saveRefreshToken(it) }
                    localStorageService.saveUserData(user)
                    localStorageService.setLoggedIn(true)
                    
                    AuthResult(
                        user = user,
                        idToken = authResponse.idToken,
                        refreshToken = authResponse.refreshToken,
                        isSuccess = true
                    )
                } else {
                    AuthResult(
                        user = null,
                        idToken = null,
                        refreshToken = null,
                        isSuccess = false,
                        errorMessage = "Failed to save user data"
                    )
                }
            } else {
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "Registration failed"
                )
            }
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message ?: "Registration failed"
            )
        }
    }
    
    override suspend fun signIn(email: String, password: String): AuthResult {
        return try {
            val authResponse = firebaseApiService.signIn(email, password)
            
            if (authResponse.localId != null && authResponse.idToken != null) {
                // Create a basic user object from Firebase Auth response
                val user = User(
                    uid = authResponse.localId,
                    email = authResponse.email ?: "",
                    displayName = authResponse.displayName ?: "",
                    role = org.psy.psy.data.models.UserRole.PATIENT, // Default role
                    isEmailVerified = false
                )
                
                currentUser = user
                currentIdToken = authResponse.idToken
                currentRefreshToken = authResponse.refreshToken
                
                // Save to local storage
                localStorageService.saveUserToken(authResponse.idToken)
                authResponse.refreshToken?.let { localStorageService.saveRefreshToken(it) }
                localStorageService.saveUserData(user)
                localStorageService.setLoggedIn(true)
                
                AuthResult(
                    user = user,
                    idToken = authResponse.idToken,
                    refreshToken = authResponse.refreshToken,
                    isSuccess = true
                )
            } else {
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "Sign in failed"
                )
            }
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message ?: "Sign in failed"
            )
        }
    }
    
    override suspend fun signOut(): Boolean {
        return try {
            // Clear in-memory data
            currentUser = null
            currentIdToken = null
            currentRefreshToken = null

            localStorageService.clearAllData()
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun sendEmailVerification(idToken: String): Boolean {
        return try {
            firebaseApiService.sendEmailVerification(idToken)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun getCurrentUser(): User? {
        // First try to get from memory
        if (currentUser != null) {
            return currentUser
        }
        
        // If not in memory, try to load from local storage
        return try {
            val storedUser = localStorageService.getUserData()
            if (storedUser != null) {
                // Update in-memory cache
                currentUser = storedUser
                storedUser
            } else {
                null
            }
        } catch (e: Exception) {
            println("Error loading user from storage: ${e.message}")
            null
        }
    }
    
    override suspend fun refreshToken(refreshToken: String): AuthResult {
        // Refresh token functionality is no longer needed since we use token exchange
        // This method is kept for interface compatibility but returns current state
        return AuthResult(
            user = currentUser,
            idToken = currentIdToken,
            refreshToken = currentRefreshToken,
            isSuccess = currentUser != null
        )
    }
    
    override suspend fun saveUserToFirestore(user: User): Boolean {
        return try {
            val firestoreUser = createFirestoreUserDocument(user)
            // Use API key approach for now until we implement proper SDK
            firebaseApiService.saveUserToFirestore(user.uid, firestoreUser)
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun getUserFromFirestore(uid: String): User? {
        return try {
            // Use API key approach for now until we implement proper SDK
            val firestoreUser = firebaseApiService.getUserFromFirestore(uid)
            if (firestoreUser != null) {
                mapFirestoreToUser(firestoreUser)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
    
    override suspend fun updateUserQuestionnaireAnswers(uid: String, answers: QuestionnaireAnswers): Boolean {
        return try {
            val user = currentUser ?: return false
            val updatedUser = user.copy(questionnaireAnswers = answers)
            val firestoreUser = createFirestoreUserDocument(updatedUser)
            // Use API key approach for now until we implement proper SDK
            val success = firebaseApiService.saveUserToFirestore(uid, firestoreUser)
            
            if (success) {
                currentUser = updatedUser
                localStorageService.saveUserData(updatedUser)
            }
            success
        } catch (e: Exception) {
            false
        }
    }
    
    private fun createFirestoreUserDocument(user: User): FirestoreUserDocument {
        return FirestoreUserDocument(
            fields = FirestoreUserFields(
                uid = FirestoreStringValue(user.uid),
                email = FirestoreStringValue(user.email),
                displayName = FirestoreStringValue(user.displayName),
                role = FirestoreStringValue(user.role.name),
                phoneNumber = user.phoneNumber?.let { FirestoreStringValue(it) },
                gender = user.gender?.let { FirestoreStringValue(it) },
                genderOther = user.genderOther?.let { FirestoreStringValue(it) },
                therapyType = user.therapyType?.let { FirestoreStringValue(it) },
                questionnaireAnswers = user.questionnaireAnswers?.let { 
                    FirestoreStringValue(Json.encodeToString(QuestionnaireAnswers.serializer(), it))
                },
                isEmailVerified = FirestoreBooleanValue(user.isEmailVerified),
                createdAt = FirestoreIntegerValue(user.createdAt.toString())
            )
        )
    }
    
    private fun mapFirestoreToUser(firestoreUser: FirestoreUserDocument): User {
        val fields = firestoreUser.fields
        return User(
            uid = fields.uid.stringValue,
            email = fields.email.stringValue,
            displayName = fields.displayName.stringValue,
            role = UserRole.valueOf(fields.role.stringValue),
            phoneNumber = fields.phoneNumber?.stringValue,
            gender = fields.gender?.stringValue,
            genderOther = fields.genderOther?.stringValue,
            therapyType = fields.therapyType?.stringValue,
            questionnaireAnswers = fields.questionnaireAnswers?.stringValue?.let { jsonString ->
                try {
                    Json.decodeFromString(QuestionnaireAnswers.serializer(), jsonString)
                } catch (e: Exception) {
                    null
                }
            },
            isEmailVerified = fields.isEmailVerified.booleanValue,
            createdAt = fields.createdAt.integerValue.toLong()
        )
    }
}