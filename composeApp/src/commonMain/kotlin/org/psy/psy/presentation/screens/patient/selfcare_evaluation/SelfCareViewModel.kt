package org.psy.psy.presentation.screens.patient.selfcare_evaluation

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.domain.model.QuestionResponse
import org.psy.psy.domain.model.SelfCareAssessment
import org.psy.psy.domain.repository.SelfCareRepository

class SelfCareViewModel(private val selfCareRepository: SelfCareRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(SelfCareUiState())
    val uiState: StateFlow<SelfCareUiState> = _uiState.asStateFlow()

    val responses = mutableStateListOf<QuestionResponse>()

    fun onTabSelected(tab: Int) {
        _uiState.value = _uiState.value.copy(selectedTab = tab)
    }

    fun onResponseChanged(category: String, questionIndex: Int, rating: Int) {
        val existingResponse = responses.find { it.category == category && it.questionIndex == questionIndex }
        if (existingResponse != null) {
            val index = responses.indexOf(existingResponse)
            responses[index] = existingResponse.copy(rating = rating)
        } else {
            responses.add(QuestionResponse(category = category, questionIndex = questionIndex, rating = rating))
        }
    }

    fun onImproveFlagChanged(category: String, questionIndex: Int) {
        val existingResponse = responses.find { it.category == category && it.questionIndex == questionIndex }
        if (existingResponse != null) {
            val index = responses.indexOf(existingResponse)
            responses[index] = existingResponse.copy(wantsToImprove = !existingResponse.wantsToImprove)
        } else {
            responses.add(QuestionResponse(category = category, questionIndex = questionIndex, wantsToImprove = true))
        }
    }

    fun validateAndSubmit() = viewModelScope.launch {
        val missingQuestions = mutableListOf<String>()
        val allQuestions = physicalQuestions + emotionalQuestions + socialQuestions

        allQuestions.forEachIndexed { index, question ->
            val tab = when {
                index < physicalQuestions.size -> 0
                index < physicalQuestions.size + emotionalQuestions.size -> 1
                else -> 2
            }
            val tabName = when (tab) {
                0 -> "physical"
                1 -> "emotional"
                else -> "social"
            }
            val questionIndex = when (tab) {
                0 -> index
                1 -> index - physicalQuestions.size
                else -> index - physicalQuestions.size - emotionalQuestions.size
            }
            val response = responses.find { it.category == tabName && it.questionIndex == questionIndex }
            if (response == null || response.rating == null) {
                missingQuestions.add("$tabName-$questionIndex")
            }
        }

        if (missingQuestions.isNotEmpty()) {
            val firstMissing = missingQuestions.first()
            val tab = when {
                firstMissing.startsWith("physical") -> 0
                firstMissing.startsWith("emotional") -> 1
                else -> 2
            }
            _uiState.value = _uiState.value.copy(
                selectedTab = tab,
                validationErrors = missingQuestions.toSet()
            )
            return@launch
        }


        // All questions answered, clear errors and proceed
        _uiState.value = _uiState.value.copy(validationErrors = emptySet())
        _uiState.update { it.copy(isLoading = false) }
        submitAssessment()
    }

    private fun submitAssessment() {
        val userId = Firebase.auth.currentUser?.uid ?: return
        val assessment = SelfCareAssessment(
            responses = responses
        )
        viewModelScope.launch(Dispatchers.Main) {
            selfCareRepository.submitAssessment(userId, assessment).onSuccess {
                _uiState.update { it.copy(isLoading = false, submitted = true) }
            }.onFailure {
                _uiState.update { it.copy(isLoading = false) }

            }
        }
    }
}

data class SelfCareUiState(
    val selectedTab: Int = 0,
    val validationErrors: Set<String> = emptySet(),
    val isLoading: Boolean = false,
    val submitted: Boolean = false,
)

val physicalQuestions = listOf(
    "Eat healthy foods",
    "Take care of my personal hygiene",
    "Exercise",
    "Wear clothes that help me feel good",
    "Eat regularly",
    "Participate in activities that are fun",
    "Get enough sleep",
    "Go to preventive medical appointments (e.g. check-ups, dental cleanings)",
    "Rest when I am sick",
    "General physical self-care"
)

val emotionalQuestions = listOf(
    "Take time out from work, school and other commitments",
    "Hobbies",
    "Avoid distractions (e.g. mobile phone, email)",
    "Learn new things that have nothing to do with work or school",
    "Express my feelings in a healthy way",
    "Recognise my own strengths and successes",
    "Go on holiday or day trips",
    "Do something calming",
    "Find reasons to laugh",
    "Talk about my problems",
    "Comprehensive psychological and emotional self-care"
)

val socialQuestions = listOf(
    "Spend time with people I like",
    "Calling or writing to friends and family who are far away",
    "Have stimulating conversations",
    "Get to know new people",
    "Spend time alone with my romantic partner",
    "Ask others for help when I need it",
    "Do enjoyable activities with other people",
    "Spend intimate time with my partner",
    "Keep in touch with old friends",
    "General social self-care"
)
