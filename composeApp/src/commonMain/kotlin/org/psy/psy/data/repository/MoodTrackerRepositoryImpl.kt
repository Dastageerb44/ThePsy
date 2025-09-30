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
    
    override suspend fun saveMoodEntry(moodEntry: MoodEntry): Result<Unit> {
        return try {
            val data = mapOf(
                "id" to moodEntry.id,
                "userId" to moodEntry.userId,
                "moodType" to moodEntry.moodType,
                "date" to moodEntry.date,
                "timestamp" to moodEntry.timestamp
            )
            
            val success = firebaseService.saveDocumentToFirestore(
                collection = collection,
                documentId = moodEntry.id,
                data = data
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
            val documents = firebaseService.getMoodEntries(userId)
            
            val moodEntries = documents.mapNotNull { doc ->
                try {
                    MoodEntry(
                        id = doc["id"] as? String ?: "",
                        userId = doc["userId"] as? String ?: "",
                        moodType = doc["moodType"] as? String ?: "",
                        date = doc["date"] as? String ?: "",
                        timestamp = doc["timestamp"] as? Long ?: 0L
                    )
                } catch (e: Exception) {
                    null
                }
            }
            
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
    
    override suspend fun getWeeklyMoods(userId: String): Result<List<MoodEntry>> {
        return try {
            val documents = firebaseService.getMoodEntries(userId)
            
            val moodEntries = documents.mapNotNull { doc ->
                try {
                    MoodEntry(
                        id = doc["id"] as? String ?: "",
                        userId = doc["userId"] as? String ?: "",
                        moodType = doc["moodType"] as? String ?: "",
                        date = doc["date"] as? String ?: "",
                        timestamp = doc["timestamp"] as? Long ?: 0L
                    )
                } catch (e: Exception) {
                    null
                }
            }
            
            Result.success(moodEntries.take(7))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
