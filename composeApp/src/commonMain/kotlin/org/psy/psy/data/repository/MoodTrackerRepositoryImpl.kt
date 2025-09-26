package org.psy.psy.data.repository

import org.psy.psy.data.models.MoodEntry
import org.psy.psy.data.models.MoodTrackerData
import org.psy.psy.data.remote.FirebaseApiService
import org.psy.psy.data.firebase.FirebaseConfig
import org.psy.psy.domain.repository.MoodTrackerRepository
import kotlinx.serialization.json.Json

class MoodTrackerRepositoryImpl(
    private val firebaseApiService: FirebaseApiService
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
            
            val success = firebaseApiService.saveDocumentToFirestore(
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
            val moodEntries = firebaseApiService.getCollectionFromFirestore(
                collection = collection,
                field = "userId",
                value = userId
            )?.mapNotNull { doc ->
                try {
                    val fields = doc["fields"] as? Map<String, Any>
                    MoodEntry(
                        id = (fields?.get("id") as? Map<String, String>)?.get("stringValue") ?: "",
                        userId = (fields?.get("userId") as? Map<String, String>)?.get("stringValue") ?: "",
                        moodType = (fields?.get("moodType") as? Map<String, String>)?.get("stringValue") ?: "",
                        date = (fields?.get("date") as? Map<String, String>)?.get("stringValue") ?: "",
                        timestamp = (fields?.get("timestamp") as? Map<String, Long>)?.get("integerValue") ?: 0L
                    )
                } catch (e: Exception) {
                    null
                }
            } ?: emptyList()
            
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
            val moodEntries = firebaseApiService.getCollectionFromFirestore(
                collection = collection,
                field = "userId",
                value = userId
            )?.mapNotNull { doc ->
                try {
                    val fields = doc["fields"] as? Map<String, Any>
                    MoodEntry(
                        id = (fields?.get("id") as? Map<String, String>)?.get("stringValue") ?: "",
                        userId = (fields?.get("userId") as? Map<String, String>)?.get("stringValue") ?: "",
                        moodType = (fields?.get("moodType") as? Map<String, String>)?.get("stringValue") ?: "",
                        date = (fields?.get("date") as? Map<String, String>)?.get("stringValue") ?: "",
                        timestamp = (fields?.get("timestamp") as? Map<String, Long>)?.get("integerValue") ?: 0L
                    )
                } catch (e: Exception) {
                    null
                }
            } ?: emptyList()
            
            Result.success(moodEntries.take(7))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
