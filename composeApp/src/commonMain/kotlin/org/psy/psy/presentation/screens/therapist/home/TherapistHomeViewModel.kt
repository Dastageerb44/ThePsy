package org.psy.psy.presentation.screens.therapist.home

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TherapistHomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TherapistHomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        // TODO: Fetch real data
    }
}

@Immutable
data class TherapistHomeUiState(
    val therapistName: String = "Dr. Emily",
    val therapistImageUrl: String? = "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?w=200&h=200&fit=crop",
    val upcomingSessions: Int = 4,
    val completedSessions: Int = 3,
    val rescheduledSessions: Int = 1
)
