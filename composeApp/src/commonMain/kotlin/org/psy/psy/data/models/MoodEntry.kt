package org.psy.psy.data.models

import kotlinx.serialization.Serializable

@Serializable
data class MoodEntry(
    val id: String = "",
    val userId: String = "",
    val moodType: String = "", // happy, sad, angry, downcast, sleepy
    val date: String = "", // YYYY-MM-DD format
    val timestamp: Long = 0L
)

@Serializable
data class MoodTrackerData(
    val userId: String = "",
    val currentMood: MoodEntry? = null,
    val weeklyMoods: List<MoodEntry> = emptyList()
)
