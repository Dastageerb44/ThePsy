package org.psy.psy.presentation.screens.patient.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.psy.psy.domain.model.User
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase

data class PatientHomeState(
    val isTherapistLoading: Boolean,
    val therapist: User? = null,
    val conversationId: String,
)


class PatientHomeViewModel(
    val getCurrentUserUseCase: GetCurrentUserUseCase) : ViewModel() {

    init {
        viewModelScope.launch {

        }
    }



}