package org.psy.psy.presentation.screens.patient.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.domain.model.User
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase

data class PatientHomeState(
    val isTherapistLoading: Boolean = false,
    val therapist: User? = null,
    val currentUser: User ? = null
)


class PatientHomeViewModel(
    val getCurrentUserUseCase: GetCurrentUserUseCase) : ViewModel() {

        val _uiState: MutableStateFlow<PatientHomeState> =
            MutableStateFlow(PatientHomeState())

    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val user = getCurrentUserUseCase.invoke()
        _uiState.update { it.copy(currentUser = user) }
        }
    }



}