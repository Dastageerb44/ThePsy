package org.psy.psy.domain.repository

import org.psy.psy.data.models.MoodEntry
import org.psy.psy.data.models.MoodTrackerData

interface MoodTrackerRepository {
    suspend fun saveMoodEntry(moodEntry: MoodEntry): Result<Unit>
    suspend fun getMoodTrackerData(userId: String): Result<MoodTrackerData>
    suspend fun getWeeklyMoods(userId: String): Result<List<MoodEntry>>
}
