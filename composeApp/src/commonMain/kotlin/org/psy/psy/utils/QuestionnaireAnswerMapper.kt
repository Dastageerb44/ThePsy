package org.psy.psy.utils

import org.psy.psy.data.models.Question
import org.psy.psy.data.models.QuestionType
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.domain.model.QuestionnaireAnswers

/**
 * Utility class for mapping questionnaire answers from array format back to readable format
 * This makes it easy to display user answers when retrieving from Firestore
 * 
 * Key benefits:
 * - Stores option IDs instead of localized text (supports language changes)
 * - Handles multiple answers for multi-choice questions
 * - Preserves custom "specify" text
 */
object QuestionnaireAnswerMapper {
    
    /**
     * Maps questionnaire answers from array format to a readable format
     * @param answers Array of answer pairs from Firestore
     * @param questions List of questions to map against
     * @return Map of question ID to readable answer text
     */
    fun mapAnswersToReadableFormat(
        answers: List<QuestionnaireAnswerPair>, 
        questions: List<Question>
    ): Map<String, String> {
        val readableAnswers = mutableMapOf<String, String>()
        val answersByQuestion = groupAnswersByQuestion(answers, questions)
        
        questions.forEach { question ->
            val questionAnswers = answersByQuestion[question.id] ?: emptyList()
            if (questionAnswers.isNotEmpty()) {
                val answerTexts = questionAnswers.map { answer ->
                    val option = question.options.find { it.id == answer.optionId }
                    if (option != null) {
                        // Use custom value if available, otherwise use localized option text
                        answer.customValue ?: option.text
                    } else {
                        // Fallback to custom value if option not found
                        answer.customValue ?: "Unknown option"
                    }
                }
                
                // Join multiple answers with newline for better display
                readableAnswers[question.id] = if (question.type == QuestionType.MULTI_CHOICE || question.type == QuestionType.MULTI_CHOICE_SPECIFY) {
                    answerTexts.joinToString("\n")
                } else {
                    answerTexts.firstOrNull() ?: ""
                }
            }
        }
        
        return readableAnswers
    }
    
    /**
     * Groups answers by question ID for easier processing
     */
    private fun groupAnswersByQuestion(
        answers: List<QuestionnaireAnswerPair>,
        questions: List<Question>
    ): Map<String, List<QuestionnaireAnswerPair>> {
        val answersByQuestion = mutableMapOf<String, MutableList<QuestionnaireAnswerPair>>()
        var currentQuestionIndex = 0
        
        answers.forEach { answer ->
            // Find the question this answer belongs to
            val question = questions.getOrNull(currentQuestionIndex)
            if (question != null) {
                val questionAnswers = answersByQuestion.getOrPut(question.id) { mutableListOf() }
                questionAnswers.add(answer)
                
                // Move to next question for single-choice questions
                if (question.type == QuestionType.SINGLE_CHOICE || 
                    question.type == QuestionType.YES_NO || 
                    question.type == QuestionType.DROPDOWN || 
                    question.type == QuestionType.YES_NO_SPECIFY) {
                    currentQuestionIndex++
                }
            }
        }
        
        return answersByQuestion
    }
    
    /**
     * Gets a specific answer for a question
     * @param questionId The ID of the question
     * @param answers Array of answer pairs from Firestore
     * @param questions List of questions
     * @return The answer text for the question, or null if not found
     */
    fun getAnswerForQuestion(
        questionId: String,
        answers: List<QuestionnaireAnswerPair>,
        questions: List<Question>
    ): String? {
        val readableAnswers = mapAnswersToReadableFormat(answers, questions)
        return readableAnswers[questionId]
    }
    
    /**
     * Gets all answers for a specific question (useful for multi-choice)
     * @param questionId The ID of the question
     * @param answers Array of answer pairs from Firestore
     * @param questions List of questions
     * @return List of answer texts for the question
     */
    fun getAnswersForQuestion(
        questionId: String,
        answers: List<QuestionnaireAnswerPair>,
        questions: List<Question>
    ): List<String> {
        val question = questions.find { it.id == questionId } ?: return emptyList()
        val answersByQuestion = groupAnswersByQuestion(answers, questions)
        val questionAnswers = answersByQuestion[questionId] ?: return emptyList()
        
        return questionAnswers.map { answer ->
            val option = question.options.find { it.id == answer.optionId }
            if (option != null) {
                answer.customValue ?: option.text
            } else {
                answer.customValue ?: "Unknown option"
            }
        }
    }
    
    /**
     * Example usage:
     * 
     * // When retrieving from Firestore:
     * val user = authRepository.getUserFromFirestore(uid)
     * val questionnaireAnswers = user?.questionnaireAnswers?.answers
     * 
     * // Map to readable format:
     * val readableAnswers = QuestionnaireAnswerMapper.mapAnswersToReadableFormat(
     *     questionnaireAnswers ?: emptyList(),
     *     QuestionnaireData.questions
     * )
     * 
     * // Display answers:
     * readableAnswers.forEach { (questionId, answer) ->
     *     println("Question: $questionId, Answer: $answer")
     * }
     * 
     * // For multi-choice questions, get individual answers:
     * val multiAnswers = QuestionnaireAnswerMapper.getAnswersForQuestion(
     *     "thinking_factors",
     *     questionnaireAnswers ?: emptyList(),
     *     QuestionnaireData.questions
     * )
     * multiAnswers.forEach { answer -> println("Selected: $answer") }
     */
}
