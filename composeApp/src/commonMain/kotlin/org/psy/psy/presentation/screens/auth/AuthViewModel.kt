package org.psy.psy.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.data.models.UserRole
import org.psy.psy.data.models.QuestionnaireData
import org.psy.psy.data.models.Question
import org.psy.psy.data.models.QuestionAnswer
import org.psy.psy.data.models.QuestionType
import org.psy.psy.domain.model.RegisterUserData
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase
import org.psy.psy.domain.usecase.auth.LogoutUseCase
import org.psy.psy.domain.usecase.auth.SignInUseCase
import org.psy.psy.domain.usecase.auth.SignUpUseCase
import org.psy.psy.domain.usecase.auth.UpdateUserQuestionnaireAnswersUseCase
import org.psy.psy.domain.usecase.auth.MatchTherapistUseCase
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.firebase.ChatService
import org.psy.psy.data.firebase.FirebaseService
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
    private val updateUserQuestionnaireAnswersUseCase: UpdateUserQuestionnaireAnswersUseCase,
    private val matchTherapistUseCase: MatchTherapistUseCase,
    private val localStorageService: LocalStorageService,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()


    init {
        viewModelScope.launch {
            _uiState.update { it.copy(isInitializing = true) }
            _currentUser.value = getCurrentUserUseCase()
            viewModelScope.launch {
                delay(2000)
                _uiState.update { it.copy(isInitializing = false) }

            }

        }
    }


    fun signUp(
        name: String,
        email: String,
        phoneNumber: String?,
        password: String,
        gender: String?,
        genderOther: String?,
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
                    role = role
                )
                val result = signUpUseCase(userData)

                if (result.isSuccess) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSignUpSuccess = true,
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.errorMessage ?: "Sign up failed"
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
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

                if (result.isSuccess) {
                    _currentUser.value = getCurrentUserUseCase()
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
                e.printStackTrace()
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
        )
    }

    fun logout() {
        viewModelScope.launch {
            try {
                val success = logoutUseCase()
                if (success) {
                    _currentUser.value = null
                    UserSession.clearUserData() // Clear session data
                    _uiState.value = AuthUiState(isInitializing = false, errorMessage = null)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Logout failed: ${e.message}"
                )
            }
        }
    }

    fun completeQuestionnaire(answers: Map<String, QuestionAnswer>) {
        viewModelScope.launch {
            try {
                val currentUser = _currentUser.value
                if (currentUser != null) {

                    val arrayFormatAnswers = convertAnswersToArrayFormat(answers, QuestionnaireData.questions)

                    currentUser.uid?.let {
                        val success = updateUserQuestionnaireAnswersUseCase(currentUser.uid, arrayFormatAnswers)

                        if (success) {
                            val therapyType = UserSession.therapyFor.value?.name?.lowercase() ?: "individual"

                            val updatedUser = currentUser.copy(
                                patientDetails = currentUser.patientDetails?.copy(
                                    questionnaireAnswers = arrayFormatAnswers,
                                    therapyType = therapyType
                                )
                            )
                            _currentUser.value = updatedUser

                            localStorageService.saveUserData(updatedUser)

                        }
                    }

                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    private fun convertAnswersToArrayFormat(answers: Map<String, QuestionAnswer>, questions: List<Question>): QuestionnaireAnswers {
        val answerPairs = mutableListOf<QuestionnaireAnswerPair>()
        
        questions.forEach { question ->
            val answer = answers[question.id]
            if (answer != null) {
                when (question.type) {
                    QuestionType.SINGLE_CHOICE, QuestionType.YES_NO -> {
                        val selectedOptionId = answer.selectedOptionIds.firstOrNull()
                        if (selectedOptionId != null) {
                            val option = question.options.find { it.id == selectedOptionId }
                            val customValue = if (option?.hasSpecifyField == true && answer.specifyText?.isNotBlank() == true) {
                                answer.specifyText
                            } else {
                                null
                            }
                            answerPairs.add(QuestionnaireAnswerPair(selectedOptionId, customValue))
                        }
                    }
                    QuestionType.MULTI_CHOICE, QuestionType.MULTI_CHOICE_SPECIFY -> {
                        answer.selectedOptionIds.forEach { selectedOptionId ->
                            val option = question.options.find { it.id == selectedOptionId }
                            val customValue = if (option?.hasSpecifyField == true && answer.specifyText?.isNotBlank() == true) {
                                answer.specifyText
                            } else {
                                null
                            }
                            answerPairs.add(QuestionnaireAnswerPair(selectedOptionId, customValue))
                        }
                    }
                    QuestionType.DROPDOWN -> {
                        answer.dropdownValue?.let { value ->
                            val option = question.options.find { it.text == value }
                            if (option != null) {
                                answerPairs.add(QuestionnaireAnswerPair(option.id, null))
                            }
                        }
                    }
                    QuestionType.YES_NO_SPECIFY -> {
                        val selectedOptionId = answer.selectedOptionIds.firstOrNull()
                        if (selectedOptionId != null) {
                            val option = question.options.find { it.id == selectedOptionId }
                            val customValue = if (option?.hasSpecifyField == true && answer.specifyText?.isNotBlank() == true) {
                                answer.specifyText
                            } else {
                                null
                            }
                            answerPairs.add(QuestionnaireAnswerPair(selectedOptionId, customValue))
                        }
                    }
                }
            }
        }
        
        return QuestionnaireAnswers(answerPairs)
    }

    fun matchTherapist() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val currentUser = _currentUser.value
                if (currentUser == null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "User not logged in."
                    )
                    return@launch
                }

                currentUser.uid?.let {
                    val matchResult = matchTherapistUseCase(currentUser.uid)

                    if (matchResult.isSuccess && matchResult.matchedTherapist != null && matchResult.conversation != null) {
                        val updatedUser = currentUser.copy(
                            patientDetails = currentUser.patientDetails?.copy(
                                assignedTherapist = matchResult.matchedTherapist.uid,
                                conversationId = matchResult.conversation
                            )
                        )
                        _currentUser.value = updatedUser
                        localStorageService.saveUserData(updatedUser)

                        UserSession.chatRoomId.value = matchResult.conversation

                        _uiState.value = _uiState.value.copy(isLoading = false, isSignInSuccess = true)
                    } else {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = matchResult.errorMessage ?: "Failed to match therapist"
                        )
                    }
                }


            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error matching therapist: ${e.message}"
                )
            }
        }
    }
}


data class AuthUiState(
    val isLoading: Boolean = false,
    val isInitializing: Boolean = true,
    val isSignUpSuccess: Boolean = false,
    val isSignInSuccess: Boolean = false,
    val errorMessage: String? = null
)