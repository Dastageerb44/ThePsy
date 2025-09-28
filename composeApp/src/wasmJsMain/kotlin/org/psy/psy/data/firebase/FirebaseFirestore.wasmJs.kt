package org.psy.psy.data.firebase

import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.serialization.json.Json
import org.psy.psy.domain.model.User
import org.psy.psy.data.models.UserRole
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

// JS interop declarations for Firestore
external class Firestore {
    fun collection(collectionPath: String): CollectionReference
}

external class CollectionReference {
    fun doc(documentPath: String): DocumentReference
}

external class DocumentReference {
    fun set(data: dynamic): Promise<dynamic>
    fun get(): Promise<DocumentSnapshot>
}

external class DocumentSnapshot {
    val exists: Boolean
    fun data(): dynamic?
}

/**
 * Web (WASM) implementation of Firebase Firestore using Firebase Web SDK with JS interop
 */
actual class FirebaseFirestore {
    private val firestore: Firestore
    private val json = Json { ignoreUnknownKeys = true; isLenient = true; encodeDefaults = false }
    
    init {
        // Initialize Firestore - this should be called after Firebase Auth is initialized
        this.firestore = FirebaseFirestoreWeb.getFirestore()
    }
    
    actual suspend fun saveUser(user: User): Boolean {
        return suspendCancellableCoroutine { continuation ->
            try {
                // Convert User to a plain JavaScript object
                val dataToSave = js("{}")
                
                dataToSave.uid = user.uid
                dataToSave.email = user.email
                dataToSave.displayName = user.displayName
                dataToSave.role = user.role.name
                dataToSave.phoneNumber = user.phoneNumber ?: ""
                dataToSave.gender = user.gender ?: ""
                dataToSave.genderOther = user.genderOther ?: ""
                dataToSave.therapyType = user.therapyType ?: ""
                dataToSave.questionnaireAnswers = user.questionnaireAnswers?.let { json.encodeToString(it) } ?: ""
                dataToSave.isEmailVerified = user.isEmailVerified
                dataToSave.createdAt = user.createdAt
                
                firestore.collection("users").doc(user.uid).set(dataToSave)
                    .then {
                        continuation.resume(true)
                    }
                    .catch { error: dynamic ->
                        println("Error saving user to Firestore (Web): ${error.message}")
                        continuation.resume(false)
                    }
            } catch (e: Exception) {
                println("Error saving user to Firestore (Web): ${e.message}")
                continuation.resume(false)
            }
        }
    }
    
    actual suspend fun getUser(uid: String): User? {
        return suspendCancellableCoroutine { continuation ->
            try {
                firestore.collection("users").doc(uid).get()
                    .then { document: DocumentSnapshot ->
                        if (document.exists) {
                            val data = document.data()
                            if (data != null) {
                                try {
                                    val user = User(
                                        uid = data.uid as? String ?: uid,
                                        email = data.email as? String ?: "",
                                        displayName = data.displayName as? String ?: "",
                                        role = try {
                                            UserRole.valueOf(data.role as? String ?: "PATIENT")
                                        } catch (e: Exception) {
                                            UserRole.PATIENT
                                        },
                                        phoneNumber = data.phoneNumber as? String,
                                        gender = data.gender as? String,
                                        genderOther = data.genderOther as? String,
                                        therapyType = data.therapyType as? String,
                                        questionnaireAnswers = (data.questionnaireAnswers as? String)?.let { 
                                            try {
                                                json.decodeFromString(it)
                                            } catch (e: Exception) {
                                                null
                                            }
                                        },
                                        isEmailVerified = data.isEmailVerified as? Boolean ?: false,
                                        createdAt = (data.createdAt as? Number)?.toLong() ?: 0L
                                    )
                                    continuation.resume(user)
                                } catch (e: Exception) {
                                    println("Error parsing Firestore document (Web): ${e.message}")
                                    continuation.resume(null)
                                }
                            } else {
                                continuation.resume(null)
                            }
                        } else {
                            continuation.resume(null)
                        }
                    }
                    .catch { error: dynamic ->
                        println("Error getting user from Firestore (Web): ${error.message}")
                        continuation.resume(null)
                    }
            } catch (e: Exception) {
                println("Error getting user from Firestore (Web): ${e.message}")
                continuation.resume(null)
            }
        }
    }
    
    actual suspend fun updateUser(uid: String, user: User): Boolean {
        return saveUser(user) // Firestore set() replaces the entire document
    }
    
    actual suspend fun updateUserQuestionnaireAnswers(uid: String, answers: String): Boolean {
        return suspendCancellableCoroutine { continuation ->
            try {
                val dataToUpdate = js("{}")
                dataToUpdate.questionnaireAnswers = answers
                
                firestore.collection("users").doc(uid).set(dataToUpdate, js("{ merge: true }"))
                    .then {
                        continuation.resume(true)
                    }
                    .catch { error: dynamic ->
                        println("Error updating questionnaire answers (Web): ${error.message}")
                        continuation.resume(false)
                    }
            } catch (e: Exception) {
                println("Error updating questionnaire answers (Web): ${e.message}")
                continuation.resume(false)
            }
        }
    }
}
