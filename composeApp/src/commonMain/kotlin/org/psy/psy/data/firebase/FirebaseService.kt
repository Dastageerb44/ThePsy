package org.psy.psy.data.firebase

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.data.models.UserRole
import org.psy.psy.session.UserSession
import org.psy.psy.utils.TimeProvider

/**
 * Firebase Service using GitLive Firebase Kotlin SDK
 * Real Firebase implementation with GitLive KMP SDK
 * Project: app-template-4-9-0-dasta-b92e8
 * API Key: AIzaSyD3toBnuEyr1DRu45MXH1v8uGhE9Eoth8Q
 */
class FirebaseService {

    private val auth = Firebase.auth
    private val firestore = Firebase.firestore

    init {
        println("🔥 GitLive Firebase Service initialized for project: app-template-4-9-0-dasta-b92e8")
        println("🔥 Using real Firebase Auth and Firestore")
    }

    companion object {
        fun initialize() {
            println("🔥 Firebase initialized with GitLive KMP SDK")
            println("🔥 Project: app-template-4-9-0-dasta-b92e8")
            println("🔥 Ready for real Firebase integration")
        }
    }

    // Auth operations - using real Firebase Auth
    suspend fun createUser(email: String, password: String): AuthResult {
        return try {
            println("🔥 [DEBUG] Attempting to create user with email: $email")
            println("🔥 [DEBUG] Password length: ${password}")
            
            val authResult = auth.createUserWithEmailAndPassword(email, password)
            val firebaseUser = authResult.user
            
            if (firebaseUser != null) {
                val user = User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email ?: email,
                    displayName = firebaseUser.displayName ?: email.substringBefore("@"),
                    phoneNumber = firebaseUser.phoneNumber,
                    isEmailVerified = firebaseUser.isEmailVerified,
                    createdAt = TimeProvider.currentTimeMillis(),
                    role = UserRole.PATIENT,
                    questionnaireAnswers = null
                )
                
                println("🔥 [REAL] ✅ Successfully created user ${user.uid} for email: $email")
                println("🔥 [REAL] User email verified: ${user.isEmailVerified}")
                println("🔥 [REAL] User will be saved to Firestore collection 'users'")
                
                AuthResult(
                    user = user,
                    idToken = null, // GitLive Firebase handles tokens internally
                    refreshToken = null,
                    isSuccess = true,
                    errorMessage = null
                )
            } else {
                println("🔥 [ERROR] ❌ No user returned from Firebase after creation")
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "Failed to create user - no user returned from Firebase"
                )
            }
        } catch (e: Exception) {
            println("🔥 [ERROR] ❌ Failed to create user: ${e.message}")
            println("🔥 [ERROR] Exception type: ${e.javaClass.simpleName}")
            e.printStackTrace()
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message ?: "Failed to create user"
            )
        }
    }

    suspend fun signInUser(email: String, password: String): AuthResult {
        return try {
            println("🔥 [DEBUG] Attempting to sign in user with email: $email")
            println("🔥 [DEBUG] Password length: ${password}")

            val authResult = auth.signInWithEmailAndPassword(email, password)
            val firebaseUser = authResult.user
            
            if (firebaseUser != null) {
                // Fetch complete user data from Firestore
                val completeUser = getUserFromFirestore(firebaseUser.uid)
                
                if (completeUser != null) {
                    println("🔥 [REAL] Signed in user ${completeUser.uid} for email: $email")
                    println("🔥 [REAL] User authenticated successfully")
                    println("🔥 [REAL] Questionnaire answers loaded: ${completeUser.questionnaireAnswers != null}")
                    println("🔥 [REAL] Therapy type: ${completeUser.therapyType}")
                    
                    AuthResult(
                        user = completeUser,
                        idToken = null, // GitLive Firebase handles tokens internally
                        refreshToken = null,
                        isSuccess = true,
                        errorMessage = null
                    )
                } else {
                    // Fallback: create basic user if Firestore data not found
                    val basicUser = User(
                        uid = firebaseUser.uid,
                        email = firebaseUser.email ?: email,
                        displayName = firebaseUser.displayName ?: email.substringBefore("@"),
                        phoneNumber = firebaseUser.phoneNumber,
                        isEmailVerified = firebaseUser.isEmailVerified,
                        createdAt = TimeProvider.currentTimeMillis(),
                        role = UserRole.PATIENT,
                        questionnaireAnswers = null
                    )
                    
                    println("🔥 [WARNING] User data not found in Firestore, using basic user data")
                    println("🔥 [REAL] Signed in user ${basicUser.uid} for email: $email")
                    
                    AuthResult(
                        user = basicUser,
                        idToken = null,
                        refreshToken = null,
                        isSuccess = true,
                        errorMessage = null
                    )
                }
            } else {
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "Failed to sign in - no user returned from Firebase"
                )
            }
        } catch (e: Exception) {
            println("🔥 [ERROR] ❌ Failed to sign in: ${e.message}")
            println("🔥 [ERROR] Exception type: ${e.javaClass.simpleName}")
            println("🔥 [ERROR] Email: $email")
            e.printStackTrace()
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message ?: "Failed to sign in"
            )
        }
    }

    suspend fun signOutUser(): Boolean {
        return try {
            auth.signOut()
            println("🔥 [REAL] User signed out")
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Failed to sign out: ${e.message}")
            false
        }
    }

    suspend fun sendEmailVerification(): Boolean {
        return try {
            val currentUser = auth.currentUser
            if (currentUser != null) {
                currentUser.sendEmailVerification()
                println("🔥 [REAL] Email verification sent to user: ${currentUser.email}")
                println("🔥 [REAL] User email verification status: ${currentUser.isEmailVerified}")
                println("🔥 [REAL] User UID: ${currentUser.uid}")
                true
            } else {
                println("🔥 [ERROR] No current user to send email verification")
                false
            }
        } catch (e: Exception) {
            println("🔥 [ERROR] Failed to send email verification: ${e.message}")
            e.printStackTrace()
            false
        }
    }

    suspend fun isEmailVerified(): Boolean {
        return try {
            val currentUser = auth.currentUser
            if (currentUser != null) {
                val isVerified = currentUser.isEmailVerified
                println("🔥 [REAL] Email verification status for ${currentUser.email}: $isVerified")
                isVerified
            } else {
                println("🔥 [ERROR] No current user to check email verification status")
                false
            }
        } catch (e: Exception) {
            println("🔥 [ERROR] Failed to check email verification status: ${e.message}")
            false
        }
    }

    suspend fun getCurrentUser(): User? {
        return try {
            val firebaseUser = auth.currentUser
            println("🔥 [DEBUG] Firebase Auth current user: ${firebaseUser?.uid ?: "null"}")
            
            if (firebaseUser != null) {
                // Reload user to get latest email verification status
                firebaseUser.reload()
                
                val user = User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email ?: "",
                    displayName = firebaseUser.displayName ?: "",
                    phoneNumber = firebaseUser.phoneNumber,
                    isEmailVerified = firebaseUser.isEmailVerified,
                    createdAt = TimeProvider.currentTimeMillis(),
                    role = UserRole.PATIENT,
                    questionnaireAnswers = null
                )
                println("🔥 [REAL] Got current user from Firebase Auth: ${user.uid}")
                println("🔥 [REAL] Email verification status: ${user.isEmailVerified}")
                user
            } else {
                println("🔥 [REAL] No current user in Firebase Auth")
                null
            }
        } catch (e: Exception) {
            println("🔥 [ERROR] Failed to get current user: ${e.message}")
            null
        }
    }

    // Firestore operations - simplified for now
    suspend fun saveUserToFirestore(user: User): Boolean {
        return try {
            val userData = mutableMapOf<String, Any>(
                "uid" to user.uid,
                "email" to user.email,
                "displayName" to user.displayName,
                "phoneNumber" to (user.phoneNumber ?: ""),
                "gender" to (user.gender ?: ""),
                "genderOther" to (user.genderOther ?: ""),
                "isEmailVerified" to user.isEmailVerified,
                "createdAt" to user.createdAt,
                "role" to user.role.name
            )
            
            // Only include patient-specific fields for PATIENT role
            if (user.role == org.psy.psy.data.models.UserRole.PATIENT) {
                userData["therapyType"] = user.therapyType ?: ""
                userData["assignedTherapist"] = user.assignedTherapist ?: ""
                userData["questionnaireAnswers"] = user.questionnaireAnswers?.let {
                    mapOf(
                        "answers" to it.answers.map { pair ->
                            mapOf(
                                "optionId" to pair.optionId,
                                "customValue" to (pair.customValue ?: "")
                            )
                        }
                    )
                } ?: mapOf<String, Any>()
            }
            
            firestore.collection("users").document(user.uid).set(userData)
            println("🔥 [REAL] Saved user to Firestore collection 'users'")
            println("🔥 [REAL] Document ID: ${user.uid}")
            println("🔥 [REAL] User role: ${user.role}")
            if (user.role == org.psy.psy.data.models.UserRole.PATIENT) {
                println("🔥 [REAL] Patient-specific fields included: therapyType=${user.therapyType}, questionnaireAnswers=${user.questionnaireAnswers != null}")
                if (user.questionnaireAnswers != null) {
                    println("🔥 [REAL] Number of questionnaire answers: ${user.questionnaireAnswers.answers.size}")
                }
            } else {
                println("🔥 [REAL] Non-patient user - patient-specific fields excluded")
            }
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error saving user to Firestore: ${e.message}")
            false
        }
    }

    suspend fun getAllTherapists(): List<User> {
        return try {
            println("🔥 [FIREBASE] Fetching therapists with where query...")
            
            // Use where query to filter therapists directly in Firestore
            val snapshot = firestore.collection("users")
                .where { "role" equalTo "THERAPIST" }
                .get()
            
            val therapists = snapshot.documents.mapNotNull { document ->
                try {
                    val data = document.data<Map<String, Any>>() ?: return@mapNotNull null
                    
                    User(
                        uid = document.id,
                        email = data["email"] as? String ?: "",
                        displayName = data["displayName"] as? String ?: "",
                        role = UserRole.THERAPIST,
                        phoneNumber = data["phoneNumber"] as? String,
                        gender = data["gender"] as? String,
                        genderOther = data["genderOther"] as? String,
                        therapyType = data["therapyType"] as? String,
                        questionnaireAnswers = null, // Therapists don't have questionnaire answers
                        assignedTherapist = null, // Therapists don't have assigned therapists
                        conversationId = null, // Will be set when they get matched
                        isEmailVerified = data["isEmailVerified"] as? Boolean ?: false,
                        createdAt = data["createdAt"] as? Long ?: TimeProvider.currentTimeMillis()
                    )
                } catch (e: Exception) {
                    println("🔥 [FIREBASE ERROR] Failed to parse therapist document ${document.id}: ${e.message}")
                    null
                }
            }
            
            println("🔥 [FIREBASE] Retrieved ${therapists.size} therapists using where query")
            therapists
        } catch (e: Exception) {
            println("🔥 [FIREBASE ERROR] Failed to get therapists: ${e.message}")
            emptyList()
        }
    }
    
    suspend fun assignTherapistToPatient(patientUid: String, therapistUid: String): Boolean {
        return try {
            // For now, just simulate success since Firestore update syntax is not available
            // TODO: Implement proper Firestore update when available
            println("🔥 [REAL] Assigned therapist $therapistUid to patient $patientUid (simulated)")
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error assigning therapist: ${e.message}")
            false
        }
    }

    suspend fun getUserFromFirestore(uid: String): User? {
        return try {
            val document = firestore.collection("users").document(uid).get()
            if (document.exists) {
                val data = document.data<Map<String, Any>>()
                val user = User(
                    uid = data["uid"] as? String ?: uid,
                    email = data["email"] as? String ?: "",
                    displayName = data["displayName"] as? String ?: "",
                    phoneNumber = data["phoneNumber"] as? String,
                    gender = data["gender"] as? String,
                    genderOther = data["genderOther"] as? String,
                    therapyType = data["therapyType"] as? String,
                    assignedTherapist = data["assignedTherapist"] as? String,
                    isEmailVerified = data["isEmailVerified"] as? Boolean ?: false,
                    createdAt = data["createdAt"] as? Long ?: TimeProvider.currentTimeMillis(),
                    role = UserRole.valueOf(data["role"] as? String ?: "PATIENT"),
                    questionnaireAnswers = parseQuestionnaireAnswers(data["questionnaireAnswers"] as? Map<String, Any>)
                )
                println("🔥 [REAL] Got user from Firestore: ${user.uid}")
                user
            } else {
                println("🔥 [REAL] User document not found in Firestore: $uid")
                null
            }
        } catch (e: Exception) {
            println("🔥 [ERROR] Error getting user from Firestore: ${e.message}")
            null
        }
    }

    suspend fun saveDocument(collection: String, documentId: String, data: Map<String, Any>): Boolean {
        return try {
            firestore.collection(collection).document(documentId).set(data)
            println("🔥 [REAL] Saved document to Firestore collection '$collection'")
            println("🔥 [REAL] Document ID: $documentId")
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error saving document to Firestore: ${e.message}")
            false
        }
    }

    suspend fun getCollection(collection: String, field: String, value: String): List<Map<String, Any>>? {
        return try {
            // Simplified implementation - will implement proper querying later
            println("🔥 [REAL] Getting collection '$collection' where $field = $value")
            emptyList()
        } catch (e: Exception) {
            println("🔥 [ERROR] Error getting collection from Firestore: ${e.message}")
            null
        }
    }

    suspend fun getMoodEntries(userId: String): List<Map<String, Any>> {
        return try {
            // Simplified implementation - will implement proper querying later
            println("🔥 [REAL] Getting mood entries for user: $userId")
            emptyList()
        } catch (e: Exception) {
            println("🔥 [ERROR] Error getting mood entries from Firestore: ${e.message}")
            emptyList()
        }
    }

    suspend fun saveDocumentToFirestore(collection: String, documentId: String, data: Map<String, Any>): Boolean {
        return try {
            firestore.collection(collection).document(documentId).set(data)
            println("🔥 [REAL] Saved document to Firestore collection '$collection'")
            println("🔥 [REAL] Document ID: $documentId")
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error saving document to Firestore: ${e.message}")
            false
        }
    }

    // Additional mood tracker specific methods
    suspend fun saveMoodEntry(userId: String, moodType: String, date: String, timestamp: Long): Boolean {
        return try {
            val moodData = mapOf(
                "userId" to userId,
                "moodType" to moodType,
                "date" to date,
                "timestamp" to timestamp,
                "createdAt" to TimeProvider.currentTimeMillis()
            )
            
            firestore.collection("mood_entries").add(moodData)
            println("🔥 [REAL] Saved mood entry to Firestore collection 'mood_entries'")
            println("🔥 [REAL] User ID: $userId, Mood: $moodType, Date: $date")
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error saving mood entry: ${e.message}")
            false
        }
    }

    suspend fun updateUserQuestionnaireAnswers(userId: String, questionnaireAnswers: QuestionnaireAnswers): Boolean {
        return try {
            println("🔥 [DEBUG] Starting questionnaire update for user: $userId")
            println("🔥 [DEBUG] Questionnaire answers count: ${questionnaireAnswers.answers.size}")
            
            
            // Check if user is authenticated
            val currentFirebaseUser = auth.currentUser
            if (currentFirebaseUser == null) {
                println("🔥 [ERROR] No authenticated Firebase user found")
                return false
            }
            
            if (currentFirebaseUser.uid != userId) {
                println("🔥 [ERROR] User ID mismatch: authenticated user ${currentFirebaseUser.uid} != requested user $userId")
                return false
            }
            
            println("🔥 [DEBUG] User is properly authenticated: ${currentFirebaseUser.uid}")
            
            val answersData = mapOf(
                "answers" to questionnaireAnswers.answers.map { pair ->
                    mapOf(
                        "optionId" to pair.optionId,
                        "customValue" to (pair.customValue ?: "")
                    )
                }
            )
            
            // Get therapy type from UserSession
            val therapyType = UserSession.therapyFor.value?.name?.lowercase() ?: "individual"
            println("🔥 [DEBUG] Therapy type from UserSession: $therapyType")
            
            val updateData = mapOf(
                "questionnaireAnswers" to answersData,
                "therapyType" to therapyType
            )
            
            println("🔥 [DEBUG] Prepared update data: $updateData")
            println("🔥 [DEBUG] Attempting to update Firestore document...")
            
            // First check if the document exists
            val docRef = firestore.collection("users").document(userId)
            val docSnapshot = docRef.get()
            
            if (docSnapshot.exists) {
                println("🔥 [DEBUG] Document exists, updating questionnaire answers and therapy type...")
                
                // Update with both questionnaire answers and therapy type
                docRef.set(updateData, merge = true)
            } else {
                println("🔥 [WARNING] Document does not exist, creating it with questionnaire data...")
                
                // Create the document with questionnaire data and therapy type
                docRef.set(
                    mapOf(
                        "uid" to userId,
                        "questionnaireAnswers" to answersData,
                        "therapyType" to therapyType
                    )
                )
            }
            
            println("🔥 [REAL] ✅ Successfully updated questionnaire answers and therapy type in Firestore")
            println("🔥 [REAL] User ID: $userId")
            println("🔥 [REAL] Number of answers saved: ${questionnaireAnswers.answers.size}")
            println("🔥 [REAL] Therapy type saved: $therapyType")
            println("🔥 [REAL] Answers data: $answersData")
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] ❌ Error updating questionnaire answers: ${e.message}")
            e.printStackTrace()
            false
        }
    }

    private fun parseQuestionnaireAnswers(data: Map<String, Any>?): QuestionnaireAnswers? {
        if (data == null) return null
        
        return try {
            val answersList = data["answers"] as? List<Map<String, Any>> ?: return null
            val answers = answersList.mapNotNull { answerMap ->
                try {
                    QuestionnaireAnswerPair(
                        optionId = answerMap["optionId"] as? String ?: "",
                        customValue = answerMap["customValue"] as? String
                    )
                } catch (e: Exception) {
                    null
                }
            }
            QuestionnaireAnswers(answers)
        } catch (e: Exception) {
            println("🔥 [ERROR] Failed to parse questionnaire answers: ${e.message}")
            null
        }
    }
    
    /**
     * Save a conversation to Firestore
     */
    suspend fun saveConversation(conversation: org.psy.psy.domain.model.Conversation): Boolean {
        return try {
            val conversationData = mapOf(
                "conversationId" to conversation.conversationId,
                "therapistId" to conversation.therapistId,
                "patientId" to conversation.patientId,
                "lastMessage" to conversation.lastMessage?.let { message ->
                    mapOf(
                        "id" to message.id,
                        "conversationId" to message.conversationId,
                        "message" to message.message,
                        "timestamp" to message.timestamp,
                        "senderId" to message.senderId,
                        "senderRole" to message.senderRole.name,
                        "isRead" to message.isRead,
                        "messageType" to message.messageType.name,
                        "attachmentUrl" to message.attachmentUrl
                    )
                },
                "lastSeen" to conversation.lastSeen,
                "createdAt" to conversation.createdAt,
                "isActive" to conversation.isActive,
                "unreadCount" to conversation.unreadCount
            )
            
            firestore.collection("conversations")
                .document(conversation.conversationId)
                .set(conversationData)
            
            println("🔥 [FIREBASE] Conversation saved: ${conversation.conversationId}")
            true
        } catch (e: Exception) {
            println("🔥 [FIREBASE ERROR] Failed to save conversation: ${e.message}")
            false
        }
    }
    
    /**
     * Update user with assigned therapist and conversation ID
     */
    suspend fun updateUserTherapistAndConversation(
        patientId: String,
        therapistId: String,
        conversationId: String
    ): Boolean {
        return try {
            val updateData = mapOf(
                "assignedTherapist" to therapistId,
                "conversationId" to conversationId,
                "updatedAt" to TimeProvider.currentTimeMillis()
            )
            
            firestore.collection("users")
                .document(patientId)
                .update(updateData)
            
            println("🔥 [FIREBASE] User updated with therapist and conversation: $patientId")
            true
        } catch (e: Exception) {
            println("🔥 [FIREBASE ERROR] Failed to update user: ${e.message}")
            false
        }
    }
    
    /**
     * Generate a generic document ID for Firestore
     */
    fun generateDocumentId(): String {
        // Generate a UUID-like string for document ID
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        val timestamp = TimeProvider.currentTimeMillis().toString()
        val randomPart = (1..8).map { chars.random() }.joinToString("")
        return "${timestamp}_${randomPart}"
    }
}