package org.psy.psy.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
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
import org.psy.psy.domain.usecase.auth.GetAllTherapistsUseCase
import org.psy.psy.domain.usecase.auth.AssignTherapistUseCase
import org.psy.psy.domain.usecase.auth.MatchTherapistUseCase
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.firebase.ChatService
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
    private val getAllTherapistsUseCase: GetAllTherapistsUseCase,
    private val assignTherapistUseCase: AssignTherapistUseCase,
    private val matchTherapistUseCase: MatchTherapistUseCase,
    private val localStorageService: LocalStorageService,
    private val chatService: ChatService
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
                println("🔄 [AuthViewModel] Starting sign up for email: $email")
                println("🔄 [AuthViewModel] Password : ${password}")
                println("🔄 [AuthViewModel] Name: $name")
                println("🔄 [AuthViewModel] Role: $role")
                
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

                println("🔄 [AuthViewModel] Created RegisterUserData, calling signUpUseCase...")
                val result = signUpUseCase(userData)
                println("🔄 [AuthViewModel] Sign up use case result: ${result.isSuccess}")
                println("🔄 [AuthViewModel] Error message: ${result.errorMessage}")

                if (result.isSuccess && result.user != null) {
                    _currentUser.value = result.user
                    
                    // Save user data to local storage
                    localStorageService.saveUserData(result.user)
                    
                    // Store user data in session
                    UserSession.setUserData(email, role)
                    
                    println("✅ [AuthViewModel] User signed up successfully")
                    println("✅ [AuthViewModel] User UID: ${result.user.uid}")
                    println("✅ [AuthViewModel] User email: ${result.user.email}")
                    
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSignUpSuccess = true,
                        showEmailVerificationMessage = true
                    )
                } else {
                    println("❌ [AuthViewModel] Sign up failed: ${result.errorMessage}")
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.errorMessage ?: "Sign up failed"
                    )
                }
            } catch (e: Exception) {
                println("❌ [AuthViewModel] Sign up exception: ${e.message}")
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
                println("🔄 [AuthViewModel] Starting sign in for email: $email")
                println("🔄 [AuthViewModel] Password length: ${password.length}")
                
                val result = signInUseCase(email, password)
                println("🔄 [AuthViewModel] Sign in use case result: ${result.isSuccess}")
                println("🔄 [AuthViewModel] Error message: ${result.errorMessage}")
                println("🔄 [AuthViewModel] User: ${result.user?.uid}")

                if (result.isSuccess && result.user != null) {
                    _currentUser.value = result.user
                    
                    // Save user data to local storage
                    localStorageService.saveUserData(result.user)
                    
                    // Log questionnaire and therapy type status
                    println("✅ [AuthViewModel] Sign-in successful - User data saved to local storage")
                    println("✅ [AuthViewModel] User UID: ${result.user.uid}")
                    println("✅ [AuthViewModel] User email: ${result.user.email}")
                    println("✅ [AuthViewModel] User role: ${result.user.role}")
                    println("✅ [AuthViewModel] Questionnaire answers: ${result.user.questionnaireAnswers != null}")
                    println("✅ [AuthViewModel] Therapy type: ${result.user.therapyType}")
                    
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSignInSuccess = true
                    )
                } else {
                    println("❌ [AuthViewModel] Sign in failed: ${result.errorMessage}")
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.errorMessage ?: "Sign in failed"
                    )
                }
            } catch (e: Exception) {
                println("❌ [AuthViewModel] Sign in exception: ${e.message}")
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

    fun completeQuestionnaire(answers: Map<String, QuestionAnswer>) {
        viewModelScope.launch {
            try {
                val currentUser = _currentUser.value
                if (currentUser != null) {
                    // Check if this is a mock user
                    if (currentUser.uid.startsWith("mock-uid-")) {
                        println("❌ [AuthViewModel] Cannot complete questionnaire - mock user detected: ${currentUser.uid}")
                        println("❌ [AuthViewModel] User needs to sign in with a real Firebase account")
                        return@launch
                    }
                    
                    println("🔄 Starting questionnaire completion for user: ${currentUser.uid}")
                    println("🔄 Number of answers to save: ${answers.size}")
                    
                    val arrayFormatAnswers = convertAnswersToArrayFormat(answers, QuestionnaireData.questions)
                    println("🔄 Converted to array format: ${arrayFormatAnswers.answers.size} answers")
                    
                    val success = updateUserQuestionnaireAnswersUseCase(currentUser.uid, arrayFormatAnswers)
                    println("🔄 Update use case result: $success")
                    
                    if (success) {
                        // Determine therapy type from UserSession (set during therapy selection)
                        val therapyType = UserSession.therapyFor.value?.name?.lowercase() ?: "individual"
                        
                        // Update the current user with the new questionnaire answers and therapy type
                        // Therapist matching will be handled in the matching screen
                        val updatedUser = currentUser.copy(
                            questionnaireAnswers = arrayFormatAnswers,
                            therapyType = therapyType
                        )
                        _currentUser.value = updatedUser
                        
                        // Save updated user data to local storage
                        localStorageService.saveUserData(updatedUser)
                        
                        println("✅ Questionnaire completed and saved successfully!")
                        println("✅ User data saved to local storage with questionnaire answers")
                        println("✅ Updated user questionnaire answers: ${updatedUser.questionnaireAnswers?.answers?.size} answers")
                        println("✅ Updated user therapy type: ${updatedUser.therapyType}")
                        println("✅ Assigned therapist: ${updatedUser.assignedTherapist}")
                    } else {
                        println("❌ Failed to save questionnaire answers to Firebase")
                    }
                } else {
                    println("❌ No current user found - cannot complete questionnaire")
                }
            } catch (e: Exception) {
                println("❌ Error completing questionnaire: ${e.message}")
                e.printStackTrace()
            }
        }
    }
    
    private suspend fun assignRandomTherapist(patientUid: String): String? {
        return try {
            val therapists = getAllTherapistsUseCase()
            if (therapists.isNotEmpty()) {
                val randomTherapist = therapists.random()
                val success = assignTherapistUseCase(patientUid, randomTherapist.uid)
                if (success) {
                    println("✅ Randomly assigned therapist: ${randomTherapist.displayName} (${randomTherapist.uid})")
                    randomTherapist.uid
                } else {
                    println("❌ Failed to assign therapist to patient")
                    null
                }
            } else {
                println("❌ No therapists available for assignment")
                null
            }
        } catch (e: Exception) {
            println("❌ Error assigning random therapist: ${e.message}")
            null
        }
    }

    private fun checkCurrentUser() {
        viewModelScope.launch {
            try {
                val user = getCurrentUserUseCase()
                if (user != null) {
                    _currentUser.value = user
                    // Save user data to local storage as backup
                    localStorageService.saveUserData(user)
                } else {
                    // Try to load user from local storage as fallback
                    val localUser = localStorageService.getUserData()
                    if (localUser != null) {
                        // Check if this is a mock user
                        if (localUser.uid.startsWith("mock-uid-")) {
                            println("⚠️ [AuthViewModel] Mock user detected in local storage, clearing it...")
                            localStorageService.clearAllData()
                            _currentUser.value = null
                        } else {
                            _currentUser.value = localUser
                            println("Loaded user from local storage: ${localUser.email}")
                        }
                    }
                }
            } catch (e: Exception) {
                // Try to load user from local storage as fallback
                try {
                    val localUser = localStorageService.getUserData()
                    if (localUser != null) {
                        // Check if this is a mock user
                        if (localUser.uid.startsWith("mock-uid-")) {
                            println("⚠️ [AuthViewModel] Mock user detected in local storage after error, clearing it...")
                            localStorageService.clearAllData()
                            _currentUser.value = null
                        } else {
                            _currentUser.value = localUser
                            println("Loaded user from local storage after error: ${localUser.email}")
                        }
                    }
                } catch (localError: Exception) {
                    println("Error loading user from local storage: ${localError.message}")
                }
            } finally {
                // Set initializing to false after checking for current user
                _uiState.value = _uiState.value.copy(isInitializing = false)
            }
        }
    }

    /**
     * Converts questionnaire answers to array format with pairs (optionId, customValue)
     * - optionId: The ID of the selected option (for localization)
     * - customValue: Custom text for "specify" fields, null for regular options
     * - Multiple answers for multi-choice questions are stored as separate pairs
     */
    private fun convertAnswersToArrayFormat(answers: Map<String, QuestionAnswer>, questions: List<Question>): QuestionnaireAnswers {
        val answerPairs = mutableListOf<QuestionnaireAnswerPair>()
        
        questions.forEach { question ->
            val answer = answers[question.id]
            if (answer != null) {
                when (question.type) {
                    QuestionType.SINGLE_CHOICE, QuestionType.YES_NO -> {
                        // For single choice, store option ID and custom value if any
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
                        // For multi-choice, add each selected option as separate pair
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
                        // For dropdown, find option by value and store its ID
                        answer.dropdownValue?.let { value ->
                            val option = question.options.find { it.text == value }
                            if (option != null) {
                                answerPairs.add(QuestionnaireAnswerPair(option.id, null))
                            }
                        }
                    }
                    QuestionType.YES_NO_SPECIFY -> {
                        // For yes/no with specify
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
    
    /**
     * Match patient with a therapist and create conversation
     */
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

                val matchResult = matchTherapistUseCase(currentUser.uid)
                
                if (matchResult.isSuccess && matchResult.matchedTherapist != null && matchResult.conversation != null) {
                    // Update user with matched therapist and conversation
                    val updatedUser = currentUser.copy(
                        assignedTherapist = matchResult.matchedTherapist.therapistId,
                        conversationId = matchResult.conversation.conversationId
                    )
                    _currentUser.value = updatedUser
                    localStorageService.saveUserData(updatedUser)
                    
                    // Save conversation ID to session for easy access
                    UserSession.chatRoomId.value = matchResult.conversation.conversationId
                    
                    _uiState.value = _uiState.value.copy(isLoading = false, isSignInSuccess = true)
                    println("✅ Therapist matched successfully: ${matchResult.matchedTherapist.displayName}")
                    println("✅ Conversation created: ${matchResult.conversation.conversationId}")
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = matchResult.errorMessage ?: "Failed to match therapist"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error matching therapist: ${e.message}"
                )
                println("❌ Error matching therapist: ${e.message}")
            }
        }
    }
}

/**
 * UI state for authentication screens
 */
data class AuthUiState(
    val isLoading: Boolean = false,
    val isInitializing: Boolean = true, // Track if app is checking for existing user
    val isSignUpSuccess: Boolean = false,
    val isSignInSuccess: Boolean = false,
    val showEmailVerificationMessage: Boolean = false,
    val errorMessage: String? = null
)