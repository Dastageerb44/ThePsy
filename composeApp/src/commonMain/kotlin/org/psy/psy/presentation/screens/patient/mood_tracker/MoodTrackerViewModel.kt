package org.psy.psy.presentation.screens.patient.mood_tracker

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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

data class MoodTrackerUiState(
    val isLoading: Boolean = false,
    val currentMood: MoodEntry? = null,
    val weeklyMoods: List<MoodEntry> = emptyList(),
    val error: String? = null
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
    
    fun saveMood(userId: String, moodType: String) {
        viewModelScope.launch {
            val timestamp = TimeProvider.currentTimeMillis()
            
            val moodEntry = MoodEntry(
                id = "${userId}_${timestamp}",
                userId = userId,
                moodType = moodType,
                date = "today", // Simple string for now
                timestamp = timestamp
            )
            
            moodTrackerRepository.saveMoodEntry(moodEntry)
                .onSuccess {
                    // Reload data after successful save
                    loadMoodData()
                }
                .onFailure { error ->
                    uiState = uiState.copy(
                        error = error.message ?: "Failed to save mood"
                    )
                }
        }
    }
    
    fun clearError() {
        uiState = uiState.copy(error = null)
    }
}
