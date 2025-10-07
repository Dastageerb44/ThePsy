package org.psy.psy.data.firebase

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.Direction
import dev.gitlive.firebase.firestore.firestore
import org.psy.psy.data.models.MoodEntry
import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.data.models.UserRole
import org.psy.psy.session.UserSession
import org.psy.psy.utils.TimeProvider

class FirebaseService(private val firebase: Firebase) {

    fun auth() = firebase.auth
    private fun firestore() = firebase.firestore

    suspend fun createUser(email: String, password: String): AuthResult {
        return try {
            val authResult = auth().createUserWithEmailAndPassword(email, password)
            val firebaseUser = authResult.user

            if (firebaseUser != null) {
                val user = User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email ?: email,
                    displayName = firebaseUser.displayName ?: email.substringBefore("@"),
                    phoneNumber = firebaseUser.phoneNumber,
                    createdAt = TimeProvider.currentTimeMillis(),
                    role = UserRole.PATIENT.name,
                    questionnaireAnswers = null
                )

                saveUserToFirestore(user)

                AuthResult(
                    isSuccess = true,
                    errorMessage = null
                )
            } else {
                AuthResult(
                    isSuccess = false,
                    errorMessage = "Failed to create user - no user returned from Firebase"
                )
            }
        } catch (e: Exception) {

            e.printStackTrace()
            AuthResult(
                isSuccess = false,
                errorMessage = e.message ?: "Failed to create user"
            )
        }
    }

    suspend fun signInUser(email: String, password: String): AuthResult {
        return try {

            val authResult = auth().signInWithEmailAndPassword(email, password)
            val firebaseUser = authResult.user

            if (firebaseUser != null) {
                // Fetch complete user data from Firestore
                android.util.Log.d("1234", "signInUser: " + firebaseUser.email)
                val completeUser = getUserFromFirestore(firebaseUser.uid)

                if (completeUser != null) {
                    AuthResult(
                        isSuccess = true,
                        errorMessage = null
                    )
                } else {
                    AuthResult(
                        isSuccess = false,
                        errorMessage = "Failed to sign in - no user returned from Firebase"
                    )
                }
            } else {
                AuthResult(
                    isSuccess = false,
                    errorMessage = "Failed to sign in - no user returned from Firebase"
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            AuthResult(
                isSuccess = false,
                errorMessage = e.message ?: "Failed to sign in"
            )
        }
    }

    suspend fun signOutUser(): Boolean {
        return try {
            auth().signOut()

            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun sendEmailVerification(): Boolean {
        return try {
            val currentUser = auth().currentUser
            if (currentUser != null) {
                currentUser.sendEmailVerification()
                true
            } else {
                false
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    // Firestore operations - simplified for now
    suspend fun saveUserToFirestore(user: User): Boolean {
        return try {
            auth().currentUser?.uid?.let { uid ->
                firestore().collection("users").document(uid).set(user)
                true
            } ?: false

        } catch (e: Exception) {
            println("🔥 [ERROR] Error saving user to Firestore: ${e.message}")
            false
        }
    }

    suspend fun getAllTherapists(): List<User> {
        return try {
            println("🔥 [FIREBASE] Fetching therapists with where query...")

            val snapshot = firestore().collection("users")
                .where { "role" equalTo "THERAPIST" }
                .get()

            val therapists = snapshot.documents.mapNotNull { document ->
                try {
                    val data = document.data<User>() ?: return@mapNotNull null
                    data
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


    suspend fun getUserFromFirestore(uid: String): User? {
        return try {
            val document = firestore().collection("users").document(uid).get()
            android.util.Log.d("1234", "getUserFromFirestore: " + uid)
            document.data<User>()
        } catch (e: Exception) {
            android.util.Log.d("1234", "getUserFromFirestore: " + e.message)
            null
        }
    }

    // In FirebaseService.kt
    suspend fun getMoodEntries(userId: String): List<MoodEntry> {
        return try {
            println("🔥 [REAL] Getting mood entries for user: $userId")

            val snapshot = firestore().collection("mood_entries")
                .where { "userId" equalTo userId }
                .orderBy("createdAt", Direction.DESCENDING)
                .get()

            val moodEntries = snapshot.documents.mapNotNull { document ->
                try {
                    document.data<MoodEntry>()
                } catch (e: Exception) {
                    null // If a single document fails to parse, skip it and return null.
                }
            }

           return moodEntries // FIX: Added the missing return statement.

        } catch (e: Exception) {
            println("🔥 [ERROR] Error getting mood entries from Firestore: ${e.message}")
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun saveDocumentToFirestore(
        collection: String,
        documentId: String,
        data: Map<String, Any>
    ): Boolean {
        return try {
            firestore().collection(collection).document(documentId).set(data)
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error saving document to Firestore: ${e.message}")
            false
        }
    }

    suspend fun getTherapistPatients(therapistId: String) : List<User> {
        return try {

            val snapshot = firestore().collection("users")
                .where { "assignedTherapist" equalTo therapistId }
             //   .orderBy("createdAt", Direction.DESCENDING)
                .get()

            val moodEntries = snapshot.documents.mapNotNull { document ->
                try {
                    document.data<User>()
                } catch (e: Exception) {
                    null // If a single document fails to parse, skip it and return null.
                }
            }

            return moodEntries // FIX: Added the missing return statement.

        } catch (e: Exception) {
            println("🔥 [ERROR] Error getting mood entries from Firestore: ${e.message}")
            e.printStackTrace() // Log the full stack trace for better debugging.
            emptyList() // This is correct: return an empty list on failure.
        }

    }

    suspend fun updateUserQuestionnaireAnswers(
        userId: String,
        questionnaireAnswers: QuestionnaireAnswers
    ): Boolean {
        return try {

            val currentFirebaseUser = auth().currentUser
            if (currentFirebaseUser == null) {
                return false
            }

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

            val updateData = mapOf(
                "questionnaireAnswers" to answersData,
                "therapyType" to therapyType
            )

            val docRef = firestore().collection("users").document(userId)
            val docSnapshot = docRef.get()

            if (docSnapshot.exists) {
                docRef.set(updateData, merge = true)
            } else {
                docRef.set(
                    mapOf(
                        "uid" to userId,
                        "questionnaireAnswers" to answersData,
                        "therapyType" to therapyType
                    )
                )
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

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

            firestore().collection("users")
                .document(patientId)
                .update(updateData)

            println("🔥 [FIREBASE] User updated with therapist and conversation: $patientId")
            true
        } catch (e: Exception) {
            println("🔥 [FIREBASE ERROR] Failed to update user: ${e.message}")
            false
        }
    }


    fun generateDocumentId(): String {
        return firestore().document("users").id
    }

}