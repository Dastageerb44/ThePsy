package org.psy.psy.data.repository

import org.psy.psy.data.models.MoodEntry
import org.psy.psy.data.models.MoodTrackerData
import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.repository.MoodTrackerRepository
import kotlinx.serialization.json.Json

class MoodTrackerRepositoryImpl(
    private val firebaseService: FirebaseService
) : MoodTrackerRepository {
    
    private val json = Json { ignoreUnknownKeys = true }
    private val collection = "mood_tracker"
    
    override suspend fun saveMoodEntry(moodType: String, todaysMoodId: String?): Result<Unit> {
        return try {

            val moodEntry = MoodEntry(
                id = todaysMoodId?: firebaseService.generateDocumentId(collection),
                userId = firebaseService.auth().currentUser?.uid ?: "",
                moodType = moodType,
            )
            
            val success = firebaseService.saveDocumentToFirestore(
                collection = collection,
                documentId = moodEntry.id,
                moodEntry = moodEntry
            )
            
            if (success) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Failed to save mood entry"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getMoodTrackerData(userId: String): Result<MoodTrackerData> {
        return try {
            val moodEntries = firebaseService.getMoodEntries(userId)

            val currentMood = moodEntries.firstOrNull()
            val weeklyMoods = moodEntries.take(7)
            
            Result.success(
                MoodTrackerData(
                    userId = userId,
                    currentMood = currentMood,
                    weeklyMoods = weeklyMoods
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
