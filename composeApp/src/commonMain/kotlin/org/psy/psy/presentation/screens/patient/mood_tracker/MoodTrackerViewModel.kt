package org.psy.psy.presentation.screens.patient.mood_tracker

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.input.key.Key.Companion.Calendar
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.models.MoodEntry
import org.psy.psy.data.models.MoodTrackerData
import org.psy.psy.domain.repository.MoodTrackerRepository
import org.psy.psy.utils.TimeProvider
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

data class MoodTrackerUiState(
    val isLoading: Boolean = false,
    val currentMood: MoodEntry? = null,
    val weeklyMoods: List<MoodEntry> = emptyList(),
    val error: String? = null,
    val moodSaved: Boolean = false
)

class MoodTrackerViewModel(
    private val moodTrackerRepository: MoodTrackerRepository,
    private val localStorageService: LocalStorageService
) : ViewModel(), KoinComponent {


    var uiState by mutableStateOf(MoodTrackerUiState())
        private set

    fun getCurrentUserId(): String? {
        return localStorageService.getUserData()?.uid
    }

    fun loadMoodData() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)

            moodTrackerRepository.getMoodTrackerData(getCurrentUserId()?:"")
                .onSuccess { data ->
                    uiState = uiState.copy(
                        isLoading = false,
                        currentMood = data.currentMood,
                        weeklyMoods = data.weeklyMoods
                    )
                }
                .onFailure { error ->
                    uiState = uiState.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to load mood data"
                    )
                }
        }
    }

    fun saveMood(moodType: String) {
        viewModelScope.launch {

            val todaysMoodId = getTodaysMoodId()


            moodTrackerRepository.saveMoodEntry(moodType, todaysMoodId)
                .onSuccess {
                    // Reload data after successful save
                    loadMoodData()
                    uiState = uiState.copy(moodSaved = true)
                }
                .onFailure { error ->
                    uiState = uiState.copy(
                        error = error.message ?: "Failed to save mood"
                    )
                }
        }
    }
    fun moodSavedHandled() {
        uiState = uiState.copy(moodSaved = false)
    }

    fun clearError() {
        uiState = uiState.copy(error = null)
    }

    private fun getTodaysMoodId(): String? {
        val todayMood = getTodaysMoodEntry()
        return todayMood?.id?.takeIf { it.isNotEmpty() }
    }

    // Helper function to get today's mood entry
    @OptIn(ExperimentalTime::class)
    private fun getTodaysMoodEntry(): MoodEntry? {
        val timeZone = TimeZone.currentSystemDefault()
        val now = Instant.fromEpochMilliseconds(TimeProvider.currentTimeMillis())
        val today = now.toLocalDateTime(timeZone).date

        return uiState.weeklyMoods.find { moodEntry ->
            // Convert Firestore Timestamp to Instant using the same approach as formatTimestamp
            val moodInstant = Instant.fromEpochSeconds(
                moodEntry.timestamp.seconds,
                moodEntry.timestamp.nanoseconds.toLong()
            )
            val moodDate = moodInstant.toLocalDateTime(timeZone).date

            moodDate == today
        }
    }

}
