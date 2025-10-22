package org.psy.psy.domain.repository

import org.psy.psy.data.models.MoodEntry
import org.psy.psy.data.models.MoodTrackerData

interface MoodTrackerRepository {
    suspend fun saveMoodEntry(moodType: String, todaysMoodId: String?): Result<Unit>
    suspend fun getMoodTrackerData(userId: String): Result<MoodTrackerData>
}
