package org.psy.psy.presentation.screens.questionnaire

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.data.models.*
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.ui.theme.BackgroundColor
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.ui.theme.WhiteColor
import org.psy.psy.utils.PlatformStringHelper
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Kalnia_Bold
import psycmp.composeapp.generated.resources.Kalnia_Regular
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.back_button
import psycmp.composeapp.generated.resources.logo

@Composable
fun getLocalizedQuestionText(question: Question): String {
    return when (question.textResourceKey) {
        "question_gender" -> PlatformStringHelper.getQuestionGender()
        "question_relationship" -> PlatformStringHelper.getQuestionRelationshipStatus()
        "question_medications" -> PlatformStringHelper.getQuestionMedications()
        "question_age" -> PlatformStringHelper.getQuestionAge()
        "question_therapy_experience" -> PlatformStringHelper.getQuestionTherapyExperience()
        "question_chronic_pain" -> PlatformStringHelper.getQuestionChronicPain()
        "question_last_therapy_attempt" -> PlatformStringHelper.getQuestionLastTherapyAttempt()
        "question_thinking_factors" -> PlatformStringHelper.getQuestionThinkingFactors()
        else -> question.text
    }
}



@Composable
fun OnboardingQuestionnaireScreen(
    onComplete: (Map<String, QuestionAnswer>) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var questionnaireState by remember {
        mutableStateOf(
            QuestionnaireState(
                questions = QuestionnaireData.questions,
                answers = emptyMap(),
                currentQuestionIndex = 0,
                isCompleted = false
            )
        )
    }

    val currentQuestion = questionnaireState.questions.getOrNull(questionnaireState.currentQuestionIndex)
    val visibleQuestions = getVisibleQuestions(questionnaireState.questions, questionnaireState.answers)
    val currentVisibleIndex = visibleQuestions.indexOfFirst { it.id == currentQuestion?.id }
    val progress = if (visibleQuestions.isNotEmpty()) (currentVisibleIndex + 1).toFloat() / visibleQuestions.size else 0f

    Surface(
        modifier = modifier.fillMaxSize(),
        color = WhiteColor // Changed from BackgroundColor to white
    ) {
        if (questionnaireState.isCompleted) {
            CompletionScreen(
                answers = questionnaireState.answers,
                onComplete = { 
                    val arrayFormatAnswers = convertAnswersToArrayFormat(questionnaireState.answers, questionnaireState.questions)
                    onComplete(questionnaireState.answers)
                    // Save questionnaire answers to user profile
                    // This will be handled by the parent component that has access to AuthViewModel
                    println("Questionnaire answers in array format: ${arrayFormatAnswers.answers}")
                },
                onRedo = {
                    questionnaireState = QuestionnaireState(
                        questions = QuestionnaireData.questions,
                        answers = emptyMap(),
                        currentQuestionIndex = 0,
                        isCompleted = false
                    )
                }
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                // Header with back button, logo, and progress
                QuestionnaireHeader(
                    progress = progress,
                    currentStep = currentVisibleIndex + 1,
                    totalSteps = visibleQuestions.size,
                    onBack = {
                        val previousQuestion = getPreviousVisibleQuestion(
                            questionnaireState.questions,
                            questionnaireState.answers,
                            questionnaireState.currentQuestionIndex
                        )
                        if (previousQuestion != null) {
                            questionnaireState = questionnaireState.copy(
                                currentQuestionIndex = questionnaireState.questions.indexOf(previousQuestion)
                            )
                        } else {
                            onBack()
                        }
                    }
                )

                Spacer(modifier = Modifier.height(32.dp))
                AnimatedContent(
                    targetState = currentQuestion,
                    transitionSpec = {
                        slideInHorizontally(
                            initialOffsetX = { it },
                            animationSpec = tween(300)
                        ) + fadeIn(animationSpec = tween(300)) togetherWith
                                slideOutHorizontally(
                                    targetOffsetX = { -it },
                                    animationSpec = tween(300)
                                ) + fadeOut(animationSpec = tween(300))
                    },
                    modifier = Modifier.weight(1f)
                ) { question ->
                    if (question != null) {
                        QuestionContent(
                            question = question,
                            answer = questionnaireState.answers[question.id],
                            onAnswerChanged = { answer ->
                                questionnaireState = questionnaireState.copy(
                                    answers = questionnaireState.answers + (question.id to answer)
                                )
                            },
                            canGoNext = canProceedToNext(currentQuestion, questionnaireState.answers[currentQuestion?.id]),
                            isLastQuestion = isLastVisibleQuestion(
                                questionnaireState.questions,
                                questionnaireState.answers,
                                questionnaireState.currentQuestionIndex
                            ),
                            onNext = {
                                val nextQuestion = getNextVisibleQuestion(
                                    questionnaireState.questions,
                                    questionnaireState.answers,
                                    questionnaireState.currentQuestionIndex
                                )
                                if (nextQuestion != null) {
                                    questionnaireState = questionnaireState.copy(
                                        currentQuestionIndex = questionnaireState.questions.indexOf(nextQuestion)
                                    )
                                } else {
                                    questionnaireState = questionnaireState.copy(isCompleted = true)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuestionnaireHeader(
    progress: Float,
    currentStep: Int,
    totalSteps: Int,
    onBack: () -> Unit
) {
    Column {
        // Back button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = stringResource(Res.string.back_button),
                    tint = SecondaryColor
                )
            }
        }

        Text(
            text = PlatformStringHelper.getQuestionnaireTitle(),
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium,
            color = SecondaryColor,
            fontFamily = FontFamily(Font(Res.font.Kalnia_Regular)),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp), // Changed to 1dp height
            color = Color(0xFF000000), // Covered progress color
            trackColor = Color(0xFF92C7CF) // Uncovered progress color
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = PlatformStringHelper.getQuestionCounter(currentStep, totalSteps),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xff999393),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun QuestionContent(
    question: Question,
    answer: QuestionAnswer?,
    onAnswerChanged: (QuestionAnswer) -> Unit,
    canGoNext: Boolean = false,
    isLastQuestion: Boolean = false,
    onNext: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = getLocalizedQuestionText(question),
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xff827D7D),
            textAlign = TextAlign.Start,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        )

        when (question.type) {
            QuestionType.SINGLE_CHOICE -> {
                SingleChoiceQuestion(
                    options = question.options,
                    selectedOptionId = answer?.selectedOptionIds?.firstOrNull(),
                    specifyText = answer?.specifyText,
                    onSelectionChanged = { optionId, specifyText ->
                        onAnswerChanged(
                            QuestionAnswer(
                                questionId = question.id,
                                selectedOptionIds = listOfNotNull(optionId),
                                specifyText = specifyText
                            )
                        )
                    }
                )
            }
            QuestionType.YES_NO -> {
                YesNoQuestion(
                    options = question.options,
                    selectedOptionId = answer?.selectedOptionIds?.firstOrNull(),
                    onSelectionChanged = { optionId ->
                        onAnswerChanged(
                            QuestionAnswer(
                                questionId = question.id,
                                selectedOptionIds = listOfNotNull(optionId)
                            )
                        )
                    }
                )
            }
            QuestionType.MULTI_CHOICE, QuestionType.MULTI_CHOICE_SPECIFY -> {
                MultiChoiceQuestion(
                    options = question.options,
                    selectedOptionIds = answer?.selectedOptionIds ?: emptyList(),
                    specifyText = answer?.specifyText,
                    onSelectionChanged = { optionIds, specifyText ->
                        onAnswerChanged(
                            QuestionAnswer(
                                questionId = question.id,
                                selectedOptionIds = optionIds,
                                specifyText = specifyText
                            )
                        )
                    }
                )
            }
            QuestionType.YES_NO_SPECIFY -> {
                YesNoSpecifyQuestion(
                    options = question.options,
                    selectedOptionId = answer?.selectedOptionIds?.firstOrNull(),
                    specifyText = answer?.specifyText,
                    onSelectionChanged = { optionId, specifyText ->
                        onAnswerChanged(
                            QuestionAnswer(
                                questionId = question.id,
                                selectedOptionIds = listOfNotNull(optionId),
                                specifyText = specifyText
                            )
                        )
                    }
                )
            }
            QuestionType.DROPDOWN -> {
                DropdownQuestion(
                    options = question.options,
                    selectedValue = answer?.dropdownValue,
                    onSelectionChanged = { value ->
                        onAnswerChanged(
                            QuestionAnswer(
                                questionId = question.id,
                                dropdownValue = value
                            )
                        )
                    }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Submit button below options
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = onNext,
                enabled = canGoNext,
                colors = ButtonDefaults.buttonColors(
                    containerColor = WhiteColor, // White background
                    contentColor = PrimaryColor, // Primary color text
                    disabledContainerColor = Color(0xFFE5E7EB),
                    disabledContentColor = Color(0xFF9CA3AF)
                ),
                shape = RoundedCornerShape(24.dp), // Rounded corners
                modifier = Modifier
                    .height(48.dp)
                    .widthIn(min = 120.dp)
                    .border(
                        width = 1.dp,
                        color = if (canGoNext) PrimaryColor else Color(0xFFE5E7EB),
                        shape = RoundedCornerShape(24.dp)
                    )
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(24.dp)
                    )
            ) {
                Text(
                    text = PlatformStringHelper.getSubmitButton(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

    }
}

// Helper functions for navigation logic
private fun getVisibleQuestions(questions: List<Question>, answers: Map<String, QuestionAnswer>): List<Question> {
    return questions.filter { question ->
        question.conditionalLogic?.let { logic ->
            val dependentAnswer = answers[logic.dependsOnQuestionId]
            val hasRequiredAnswer = dependentAnswer?.selectedOptionIds?.any { it in logic.dependsOnAnswerIds } == true
            if (logic.showWhen) hasRequiredAnswer else !hasRequiredAnswer
        } ?: true
    }
}

private fun getNextVisibleQuestion(
    questions: List<Question>,
    answers: Map<String, QuestionAnswer>,
    currentIndex: Int
): Question? {
    val visibleQuestions = getVisibleQuestions(questions, answers)
    val currentQuestion = questions.getOrNull(currentIndex)
    val currentVisibleIndex = visibleQuestions.indexOfFirst { it.id == currentQuestion?.id }
    return visibleQuestions.getOrNull(currentVisibleIndex + 1)
}

private fun getPreviousVisibleQuestion(
    questions: List<Question>,
    answers: Map<String, QuestionAnswer>,
    currentIndex: Int
): Question? {
    val visibleQuestions = getVisibleQuestions(questions, answers)
    val currentQuestion = questions.getOrNull(currentIndex)
    val currentVisibleIndex = visibleQuestions.indexOfFirst { it.id == currentQuestion?.id }
    return visibleQuestions.getOrNull(currentVisibleIndex - 1)
}

private fun isLastVisibleQuestion(
    questions: List<Question>,
    answers: Map<String, QuestionAnswer>,
    currentIndex: Int
): Boolean {
    val visibleQuestions = getVisibleQuestions(questions, answers)
    val currentQuestion = questions.getOrNull(currentIndex)
    val currentVisibleIndex = visibleQuestions.indexOfFirst { it.id == currentQuestion?.id }
    return currentVisibleIndex == visibleQuestions.size - 1
}

private fun canProceedToNext(question: Question?, answer: QuestionAnswer?): Boolean {
    return when (question?.type) {
        QuestionType.SINGLE_CHOICE, QuestionType.MULTI_CHOICE, QuestionType.MULTI_CHOICE_SPECIFY -> {
            val hasSelection = answer?.selectedOptionIds?.isNotEmpty() == true
            if (hasSelection && question.type == QuestionType.MULTI_CHOICE_SPECIFY) {
                // Check if any selected option requires specify text and if it's filled
                val hasSpecifyOption = question.options.any { option ->
                    option.hasSpecifyField && option.id in (answer.selectedOptionIds ?: emptyList())
                }
                if (hasSpecifyOption) {
                    answer.specifyText?.isNotBlank() == true
                } else {
                    true
                }
            } else {
                hasSelection
            }
        }
        QuestionType.YES_NO -> {
            answer?.selectedOptionIds?.isNotEmpty() == true
        }
        QuestionType.DROPDOWN -> {
            answer?.dropdownValue?.isNotBlank() == true
        }
        QuestionType.YES_NO_SPECIFY -> {
            val hasSelection = answer?.selectedOptionIds?.isNotEmpty() == true
            if (hasSelection) {
                // Check if the selected option requires specify text and if it's filled
                val selectedOption = question.options.find { it.id in (answer.selectedOptionIds ?: emptyList()) }
                if (selectedOption?.hasSpecifyField == true) {
                    answer.specifyText?.isNotBlank() == true
                } else {
                    true
                }
            } else {
                false
            }
        }
        null -> false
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