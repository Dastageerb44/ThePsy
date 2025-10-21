package org.psy.psy.data.models

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable

@Serializable
data class MoodEntry(
    val id: String = "",
    val userId: String = "",
    val moodType: String = "", // happy, sad, angry, downcast, sleepy,
    val timestamp: Timestamp = Timestamp.now()
)

@Serializable
data class MoodTrackerData(
    val userId: String = "",
    val currentMood: MoodEntry? = null,
    val weeklyMoods: List<MoodEntry> = emptyList()
)
