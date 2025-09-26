package org.psy.psy.data.models

import org.jetbrains.compose.resources.StringResource
import psycmp.composeapp.generated.resources.*

/**
 * Represents different types of questions in the onboarding questionnaire
 */
enum class QuestionType {
    SINGLE_CHOICE,
    MULTI_CHOICE,
    YES_NO,
    YES_NO_SPECIFY,
    DROPDOWN,
    MULTI_CHOICE_SPECIFY
}

/**
 * Represents an option for a question
 */
data class QuestionOption(
    val id: String,
    val text: String,
    val hasSpecifyField: Boolean = false,
    val textResourceKey: String? = null // For localization
)

/**
 * Represents a single question in the onboarding questionnaire
 */
data class Question(
    val id: String,
    val text: String,
    val type: QuestionType,
    val options: List<QuestionOption> = emptyList(),
    val isRequired: Boolean = true,
    val conditionalLogic: ConditionalLogic? = null,
    val textResourceKey: String? = null // For localization
)

/**
 * Represents conditional logic for showing/hiding questions
 */
data class ConditionalLogic(
    val dependsOnQuestionId: String,
    val dependsOnAnswerIds: List<String>,
    val showWhen: Boolean = true // true = show when condition met, false = hide when condition met
)

/**
 * Represents an answer to a question
 */
data class QuestionAnswer(
    val questionId: String,
    val selectedOptionIds: List<String> = emptyList(),
    val specifyText: String? = null,
    val dropdownValue: String? = null
)

/**
 * Represents the complete questionnaire state
 */
data class QuestionnaireState(
    val questions: List<Question> = emptyList(),
    val answers: Map<String, QuestionAnswer> = emptyMap(),
    val currentQuestionIndex: Int = 0,
    val isCompleted: Boolean = false
)

/**
 * Predefined questionnaire data based on the React implementation
 */
object QuestionnaireData {
    val questions = listOf(
        Question(
            id = "relationship_status",
            text = "What is your relationship status?",
            type = QuestionType.SINGLE_CHOICE,
            textResourceKey = "question_relationship",
            options = listOf(
                QuestionOption("single", "Single", textResourceKey = "option_single"),
                QuestionOption("relationship", "In a relationship", textResourceKey = "option_relationship"),
                QuestionOption("married", "Married", textResourceKey = "option_married"),
                QuestionOption("divorced", "Divorced", textResourceKey = "option_divorced"),
                QuestionOption("widowed", "Widowed", textResourceKey = "option_widowed"),
                QuestionOption("complicated", "It's Complicated", textResourceKey = "option_complicated"),
              //  QuestionOption("specify", "Please Specify", hasSpecifyField = true, textResourceKey = "option_specify")
            )
        ),
        Question(
            id = "medications",
            text = "Do you take any medications?",
            type = QuestionType.YES_NO_SPECIFY,
            textResourceKey = "question_medications",
            options = listOf(
                QuestionOption("yes", "Yes", hasSpecifyField = true, textResourceKey = "option_yes"),
                QuestionOption("no", "No", textResourceKey = "option_no")
            )
        ),
        Question(
            id = "age",
            text = "How old are you?",
            type = QuestionType.DROPDOWN,
            textResourceKey = "question_age",
            options = (18..100).map { age ->
                QuestionOption(age.toString(), age.toString())
            }
        ),
        Question(
            id = "therapy_experience",
            text = "Have you ever taken therapy before?",
            type = QuestionType.YES_NO,
            textResourceKey = "question_therapy_experience",
            options = listOf(
                QuestionOption("yes", "Yes", textResourceKey = "option_yes"),
                QuestionOption("no", "No", textResourceKey = "option_no")
            )
        ),
        Question(
            id = "chronic_pain",
            text = "Do you experience chronic pain?",
            type = QuestionType.YES_NO,
            options = listOf(
                QuestionOption("yes", "Yes"),
                QuestionOption("no", "No")
            )
        ),
        Question(
            id = "self_harm_thoughts",
            text = "Do you have thoughts of wanting to harm yourself?",
            type = QuestionType.YES_NO,
            textResourceKey = "question_self_harm_thoughts",
            options = listOf(
                QuestionOption("yes", "Yes", textResourceKey = "option_yes"),
                QuestionOption("no", "No", textResourceKey = "option_no")
            )
        ),
        Question(
            id = "last_therapy_attempt",
            text = "When was the last time you attempted to harm yourself?",
            type = QuestionType.SINGLE_CHOICE,
            textResourceKey = "question_last_therapy_attempt",
            options = listOf(
                QuestionOption("24_hours", "Less than 24 hours", textResourceKey = "option_24_hours"),
                QuestionOption("week", "A week ago", textResourceKey = "option_week"),
                QuestionOption("month", "One month ago", textResourceKey = "option_month"),
                QuestionOption("never", "Never", textResourceKey = "option_never")
            ),
            conditionalLogic = ConditionalLogic(
                dependsOnQuestionId = "self_harm_thoughts",
                dependsOnAnswerIds = listOf("yes")
            )
        ),
        Question(
            id = "thinking_factors",
            text = "What prompted you to think about therapy?",
            type = QuestionType.MULTI_CHOICE_SPECIFY,
            options = listOf(
                QuestionOption("feeling_depressed", "I have been feeling depressed for long"),
                QuestionOption("anxious_worried", "I feel very anxious and worried"),
                QuestionOption("panic_attacks", "I feel facing panic attacks"),
                QuestionOption("trouble_focusing", "I'm having trouble focusing and making decisions"),
                QuestionOption("conflict_relationships", "Conflict with partner/spouse"),
                QuestionOption("self_discovery", "Self discovery or self improvement"),
                QuestionOption("other", "Other", hasSpecifyField = true)
            )
        )
    )
}