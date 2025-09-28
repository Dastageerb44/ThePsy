package org.psy.psy.data.firebase

import com.google.firebase.firestore.FirebaseFirestore as AndroidFirebaseFirestore
import kotlinx.coroutines.tasks.await
import org.psy.psy.domain.model.User
import org.psy.psy.data.models.UserRole
import kotlinx.serialization.json.Json

/**
 * Android implementation of Firebase Firestore using Firebase Android SDK
 */
actual class FirebaseFirestore {
    private val firestore: AndroidFirebaseFirestore = AndroidFirebaseFirestore.getInstance()
    private val json = Json { ignoreUnknownKeys = true; isLenient = true; encodeDefaults = false }
    
    actual suspend fun saveUser(user: User): Boolean {
        return try {
            val userData = createFirestoreUserData(user)
            firestore.collection("users").document(user.uid).set(userData).await()
            true
        } catch (e: Exception) {
            false
        }
    }
    
    actual suspend fun getUser(uid: String): User? {
        return try {
            val document = firestore.collection("users").document(uid).get().await()
            
            if (document.exists()) {
                mapFirestoreToUser(document.data)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
    
    actual suspend fun updateUser(uid: String, user: User): Boolean {
        return try {
            val userData = createFirestoreUserData(user)
            firestore.collection("users").document(uid).set(userData).await()
            true
        } catch (e: Exception) {
            false
        }
    }
    
    actual suspend fun updateUserQuestionnaireAnswers(uid: String, answers: String): Boolean {
        return try {
            firestore.collection("users").document(uid)
                .update("questionnaireAnswers", answers).await()
            true
        } catch (e: Exception) {
            false
        }
    }
    
    // Helper functions
    
    private fun createFirestoreUserData(user: User): Map<String, Any> {
        return mapOf(
            "uid" to user.uid,
            "email" to user.email,
            "displayName" to user.displayName,
            "role" to user.role.name,
            "phoneNumber" to (user.phoneNumber ?: ""),
            "gender" to (user.gender ?: ""),
            "genderOther" to (user.genderOther ?: ""),
            "therapyType" to (user.therapyType ?: ""),
            "questionnaireAnswers" to (user.questionnaireAnswers?.let { json.encodeToString(org.psy.psy.domain.model.QuestionnaireAnswers.serializer(), it) } ?: ""),
            "isEmailVerified" to user.isEmailVerified,
            "createdAt" to user.createdAt.toString()
        )
    }
    
    private fun mapFirestoreToUser(data: Map<String, Any>?): User {
        return User(
            uid = data?.get("uid") as? String ?: "",
            email = data?.get("email") as? String ?: "",
            displayName = data?.get("displayName") as? String ?: "",
            role = try {
                UserRole.valueOf(data?.get("role") as? String ?: "PATIENT")
            } catch (e: Exception) {
                UserRole.PATIENT
            },
            phoneNumber = data?.get("phoneNumber") as? String,
            gender = data?.get("gender") as? String,
            genderOther = data?.get("genderOther") as? String,
            therapyType = data?.get("therapyType") as? String,
            questionnaireAnswers = (data?.get("questionnaireAnswers") as? String)?.let { 
                try {
                    Json.decodeFromString(it)
                } catch (e: Exception) {
                    null
                }
            },
            isEmailVerified = data?.get("isEmailVerified") as? Boolean ?: false,
            createdAt = (data?.get("createdAt") as? String)?.toLongOrNull() ?: org.psy.psy.utils.TimeProvider.currentTimeMillis()
        )
    }
}
