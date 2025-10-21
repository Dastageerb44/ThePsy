package org.psy.psy.presentation.screens.patient.phq

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.domain.model.PHQAnswers
import org.psy.psy.domain.repository.phq.PHQRepository


// --- ViewModel for State Handling ---

data class Question(
    val id: Int,
    val text: String,
    val options: List<Option>
)

data class Option(
    val value: String,
    val label: String
)

data class QuestionnaireUiState(
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val answers: List<String?> = emptyList(),
    val phqAnswersList: List<PHQAnswers> = emptyList(),
    val isLoading: Boolean = false,
    val isSubmittedSuccessfully: Boolean = false
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentQuestionIndex)
    val selectedAnswer: String?
        get() = answers.getOrNull(currentQuestionIndex)
    val isLastQuestion: Boolean
        get() = currentQuestionIndex == questions.size - 1
    val areAllQuestionsAnswered: Boolean
        get() = answers.all { it != null && it.isNotBlank() }
}


    class PHQViewModel(private val phqRepository: PHQRepository) : ViewModel() {

        private val _uiState = MutableStateFlow(QuestionnaireUiState())
        val uiState: StateFlow<QuestionnaireUiState> = _uiState.asStateFlow()

        init {
            loadQuestions()
        }

        private fun loadQuestions() {
            val questions = listOf(
                Question(
                    1,
                    "1. Little interest or pleasure in doing anything",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    2,
                    "2. Felt sad, depressed or hopeless",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - Several days"),
                        Option("2", "2 - More than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    3,
                    "3. Had problems falling asleep or sleeping through the night, or slept a lot",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    4,
                    "4. Felt tired or had little energy?",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    5,
                    "5. Had little appetite or ate too much?",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    6,
                    "6. Felt bad about yourself - or that you felt like a failure or that you had let yourself or your family down.",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    7,
                    "7. Had trouble concentrating on something, like reading the newspaper or watching TV.",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    8,
                    "8. Moved slowly or spoke slowly so that other people noticed? Or the opposite - been restless that you have been moving more than usual.",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                ),
                Question(
                    9,
                    "9. Thoughts that it would be better if you were dead or if you would like to hurt yourself",
                    listOf(
                        Option("0", "0 - Not at all"),
                        Option("1", "1 - On several days"),
                        Option("2", "2 - On more than half the days"),
                        Option("3", "3 - Almost every day")
                    )
                )
            )
            _uiState.value = QuestionnaireUiState(
                questions = questions,
                answers = MutableList(questions.size) { null }
            )
        }

        fun onAnswerSelected(optionValue: String) {
            val currentAnswers = _uiState.value.answers.toMutableList()
            currentAnswers[_uiState.value.currentQuestionIndex] = optionValue
            _uiState.update { it.copy(answers = currentAnswers) }
            if (!_uiState.value.isLastQuestion) {
                onNextQuestion()
            }
        }

        fun onNextQuestion() {
            if (_uiState.value.currentQuestionIndex < _uiState.value.questions.size - 1) {
                _uiState.update { it.copy(currentQuestionIndex = it.currentQuestionIndex + 1) }
            }
        }

        fun onPreviousQuestion() {
            if (_uiState.value.currentQuestionIndex > 0) {
                _uiState.update { it.copy(currentQuestionIndex = it.currentQuestionIndex - 1) }
            }
        }

        fun onSubmit() {
            if (_uiState.value.areAllQuestionsAnswered) {
                viewModelScope.launch {
                    _uiState.update { it.copy(isLoading = true) }
                    val answers = PHQAnswers(
                        answers = _uiState.value.answers.map { it!!.toInt() },
                        timestamp = Timestamp.now()
                    )
                    val result = phqRepository.submitAnswers(answers)
                    if (result.isSuccess) {
                        _uiState.update { it.copy(isLoading = false, isSubmittedSuccessfully = true) }
                    } else {
                        _uiState.update { it.copy(isLoading = false) } // Handle error state if needed
                    }
                }
            }
        }

        fun getAnswersList(userId: String) {
            viewModelScope.launch {
                val result = phqRepository.getAnswersList(userId)
                _uiState.update { it.copy(phqAnswersList = result) }
            }
        }

        fun onEdit(answers: PHQAnswers) {
            viewModelScope.launch {
                phqRepository.editAnswer(answers)
            }
        }
    }