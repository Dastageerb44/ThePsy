package org.psy.psy.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.psy.psy.data.models.UserRole
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase
import org.psy.psy.domain.usecase.auth.LogoutUseCase
import org.psy.psy.domain.usecase.auth.SignInUseCase
import org.psy.psy.domain.usecase.auth.SignUpUseCase
import org.psy.psy.domain.usecase.auth.UpdateUserQuestionnaireAnswersUseCase
import org.psy.psy.session.UserSession

/**
 * ViewModel for authentication operations
 * Manages UI state and coordinates with use cases
 */
class AuthViewModel(
    private val signUpUseCase: SignUpUseCase,
    private val signInUseCase: SignInUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val updateUserQuestionnaireAnswersUseCase: UpdateUserQuestionnaireAnswersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    init {
        checkCurrentUser()
    }

    fun signUp(
        name: String,
        email: String,
        phoneNumber: String?,
        password: String,
        gender: String?,
        genderOther: String?,
        therapyType: String?,
        role: UserRole
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            try {
                val userData = RegisterUserData(
                    name = name,
                    email = email,
                    phoneNumber = phoneNumber,
                    password = password,
                    gender = gender,
                    genderOther = genderOther,
                    therapyType = therapyType,
                    role = role
                )

                val result = signUpUseCase(userData)

                if (result.isSuccess && result.user != null) {
                    _currentUser.value = result.user
                    // Store user data in session
                    UserSession.setUserData(email, role)
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSignUpSuccess = true,
                        showEmailVerificationMessage = true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.errorMessage ?: "Sign up failed"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "An unexpected error occurred"
                )
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            try {
                val result = signInUseCase(email, password)

                if (result.isSuccess && result.user != null) {
                    _currentUser.value = result.user
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSignInSuccess = true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.errorMessage ?: "Sign in failed"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "An unexpected error occurred"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    fun clearSuccessStates() {
        _uiState.value = _uiState.value.copy(
            isSignUpSuccess = false,
            isSignInSuccess = false,
            showEmailVerificationMessage = false
        )
    }

    fun dismissEmailVerificationMessage() {
        _uiState.value = _uiState.value.copy(showEmailVerificationMessage = false)
    }

    fun logout() {
        viewModelScope.launch {
            try {
                val success = logoutUseCase()
                if (success) {
                    _currentUser.value = null
                    UserSession.clearUserData() // Clear session data
                    _uiState.value = AuthUiState() // Reset to initial state
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Logout failed: ${e.message}"
                )
            }
        }
    }

    fun updateUserQuestionnaireAnswers(uid: String, answers: QuestionnaireAnswers) {
        viewModelScope.launch {
            try {
                val success = updateUserQuestionnaireAnswersUseCase(uid, answers)
                if (success) {
                    // Update the current user with the new questionnaire answers
                    val currentUser = _currentUser.value
                    if (currentUser != null) {
                        _currentUser.value = currentUser.copy(questionnaireAnswers = answers)
                    }
                    println("Questionnaire answers saved successfully!")
                } else {
                    println("Failed to save questionnaire answers")
                }
            } catch (e: Exception) {
                println("Error saving questionnaire answers: ${e.message}")
            }
        }
    }

    private fun checkCurrentUser() {
        viewModelScope.launch {
            try {
                val user = getCurrentUserUseCase()
                _currentUser.value = user
            } catch (e: Exception) {
                // Handle error silently for now
            }
        }
    }
}

/**
 * UI state for authentication screens
 */
data class AuthUiState(
    val isLoading: Boolean = false,
    val isSignUpSuccess: Boolean = false,
    val isSignInSuccess: Boolean = false,
    val showEmailVerificationMessage: Boolean = false,
    val errorMessage: String? = null
)