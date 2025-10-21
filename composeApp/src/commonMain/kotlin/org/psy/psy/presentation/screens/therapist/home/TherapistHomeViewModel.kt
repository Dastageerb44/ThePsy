package org.psy.psy.presentation.screens.therapist.home

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.domain.model.User
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase

class TherapistHomeViewModel(private val getCurrentUserUseCase: GetCurrentUserUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(TherapistHomeUiState())
    val uiState = _uiState.asStateFlow()



    init {
        getCurrentUser()
    }

    fun getCurrentUser() {
        viewModelScope.launch {
            val user = getCurrentUserUseCase()
            _uiState.update { it.copy(currentUser = user) }
        }
    }
}

@Immutable
data class TherapistHomeUiState(
    val currentUser: User? = null,
)
