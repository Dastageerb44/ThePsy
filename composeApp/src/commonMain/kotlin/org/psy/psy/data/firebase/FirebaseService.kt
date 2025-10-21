package org.psy.psy.data.firebase

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.Direction
import dev.gitlive.firebase.firestore.Timestamp
import dev.gitlive.firebase.firestore.firestore
import org.psy.psy.data.models.MoodEntry
import org.psy.psy.domain.model.AuthResult
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.data.models.UserRole
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.session.UserSession
import org.psy.psy.utils.TimeProvider
import org.psy.psy.domain.model.Notification
import org.psy.psy.domain.model.NotificationType
import org.psy.psy.domain.model.PHQAnswers
import org.psy.psy.domain.model.PatientDetails
import org.psy.psy.domain.model.TherapistDetails
import org.psy.psy.domain.model.SelfCareAssessment

class FirebaseService() {

    fun auth() = Firebase.auth

    private fun firestore() = Firebase.firestore


    suspend fun createUser(userData: RegisterUserData): AuthResult {
        return try {
            val authResult =
                auth().createUserWithEmailAndPassword(userData.email, userData.password)
            val firebaseUser = authResult.user

            if (firebaseUser != null) {
                val user = User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email ?: userData.email,
                    displayName = userData.name,
                    phoneNumber = userData.phoneNumber,
                    role = userData.role.name,
                    gender = userData.gender,
                    patientDetails = if (userData.role == UserRole.PATIENT) PatientDetails() else null,
                    therapistDetails = if (userData.role == UserRole.THERAPIST) TherapistDetails() else null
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
            document.data<User>()
        } catch (e: Exception) {
            null
        }
    }

    suspend fun updateUserProfile(user: User): Boolean {
        return try {
            firestore().collection("users").document(user.uid ?: "").set(user, merge = true)
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error updating user profile: ${e.message}")
            false
        }
    }

    // In FirebaseService.kt
    suspend fun getMoodEntries(userId: String): List<MoodEntry> {
        return try {
            println("🔥 [REAL] Getting mood entries for user: $userId")

            val snapshot = firestore().collection("mood_tracker")
                .where { "userId" equalTo userId }
                .orderBy("timestamp", Direction.DESCENDING)
                .limit(7)
                .get()

            android.util.Log.d("1234", "getMoodEntries: "+snapshot.documents.toString())
            val moodEntries = snapshot.documents.mapNotNull { document ->
                try {
                    document.data<MoodEntry>()
                } catch (e: Exception) {
                    e.printStackTrace()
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
        moodEntry: MoodEntry
    ): Boolean {
        return try {
            firestore().collection(collection).document(documentId).set(moodEntry)
            true
        } catch (e: Exception) {
            println("🔥 [ERROR] Error saving document to Firestore: ${e.message}")
            false
        }
    }

    suspend fun getTherapistPatients(therapistId: String): List<User> {
        return try {

            val snapshot = firestore().collection("users")
                .where { "patientDetails.assignedTherapist" equalTo therapistId }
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
                "patientDetails" to mapOf(
                    "questionnaireAnswers" to answersData,
                    "therapyType" to therapyType
                )
            )

            val docRef = firestore().collection("users").document(userId)
            val docSnapshot = docRef.get()

            if (docSnapshot.exists) {
                docRef.set(updateData, merge = true)
            } else {
                docRef.set(
                    mapOf(
                        "uid" to userId,
                        "patientDetails" to mapOf(
                            "questionnaireAnswers" to answersData,
                            "therapyType" to therapyType
                        )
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
            firestore().collection("users")
                .document(patientId)
                .update(
                    "patientDetails.assignedTherapist" to therapistId,
                    "patientDetails.conversationId" to conversationId,
                    "updatedAt" to TimeProvider.currentTimeMillis()
                )

            val notification = Notification(
                id = generateDocumentId("notifications"),
                message = "You have been assigned a [role]",
                type = NotificationType.ASSIGNED,
                targetUserIds = listOf(patientId, therapistId),
                timeAgo = Timestamp.now()
            )
            addNotification(notification)
            true
        } catch (e: Exception) {
            println("🔥 [FIREBASE ERROR] Failed to update user: ${e.message}")
            false
        }
    }


    fun generateDocumentId(collection: String): String {
        return firestore().collection(collection).document.id
    }

    suspend fun addJournal(journal: org.psy.psy.domain.model.Journal) {
        val  id = generateDocumentId("journals")
        firestore().collection("journals").document(id)
            .set(journal.copy(timestamp = Timestamp.now(), id = generateDocumentId("journals"), userId = auth().currentUser?.uid?: ""))
    }

    suspend fun getJournals(
        pageSize: Int,
        lastVisibleJournalId: String? = null
    ): List<org.psy.psy.domain.model.Journal> {
        val query = firestore().collection("journals").orderBy("timestamp", Direction.DESCENDING)
            .limit(pageSize.toLong())
        val snapshot = if (lastVisibleJournalId != null) {
            val lastDocument =
                firestore().collection("journals").document(lastVisibleJournalId).get()
            query.startAfter(lastDocument).get()
        } else {
            query.get()
        }
        return snapshot.documents.map { it.data() }
    }

    suspend fun updateJournal(journal: org.psy.psy.domain.model.Journal) : Result<Unit> {
        android.util.Log.d("1234", "deleteJournal: "+journal.id)
        firestore().collection("journals").document(journal.id).set(journal, merge = true)
        return Result.success(Unit)
    }

    suspend fun deleteJournal(journalId: String) :  Result<Unit> {

        firestore().collection("journals").document(journalId).delete()
        return Result.success(Unit)
    }

    suspend fun submitPhqAnswers(answers: org.psy.psy.domain.model.PHQAnswers): Result<Unit> {
        return try {
            val userId =
                auth().currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            val documentRef = firestore().collection("phq").document( firestore().collection("phq").document.id)
            val newAnswers = answers.copy(id = documentRef.id, userId = userId)
            documentRef.set(newAnswers)
            firestore().collection("users").document(userId)
                .update("patientDetails.lastPhqTaken" to newAnswers.timestamp)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPhqAnswersList(userId: String): List<org.psy.psy.domain.model.PHQAnswers> {
        return try {
            val snapshot = firestore().collection("phq")
                .where { "userId" equalTo userId }
                .orderBy("timestamp", Direction.DESCENDING)
                .get()
            (snapshot.documents.map { it.data<PHQAnswers>() })
        } catch (e: Exception) {
           emptyList()
        }
    }

    suspend fun editPhqAnswer(answers: org.psy.psy.domain.model.PHQAnswers): Result<Unit> {
        return try {
            firestore().collection("phq").document(answers.id).set(answers, merge = true)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addNotification(notification: Notification): Result<Unit> {
        return try {
            firestore().collection("notifications").add(notification)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getNotifications(): Result<List<Notification>> {
        return try {
            val currentUser = auth().currentUser ?: return Result.success(emptyList())
            val user = getUserFromFirestore(currentUser.uid)

            val notificationsRef = firestore().collection("notifications")

            val allNotifications = notificationsRef.get().documents.map { it.data<Notification>() }

            val filteredNotifications = allNotifications.filter { notification ->
                (notification.targetUserIds.contains(currentUser.uid)) ||
                        (user?.role?.let { notification.targetRoles.contains(it) } == true) ||
                        (notification.global)
            }

            Result.success(filteredNotifications)
        } catch (e: Exception) {
            Result.failure(e)
        }}


        suspend fun submitSelfCareAssessment(
            userId: String,
            assessment: SelfCareAssessment
        ): Result<Unit> {
            return try {
                firestore().collection("users").document(userId)
                    .update("patientDetails.selfCareAssessment" to assessment)
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}