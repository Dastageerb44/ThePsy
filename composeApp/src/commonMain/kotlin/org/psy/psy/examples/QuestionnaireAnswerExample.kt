package org.psy.psy.examples

import org.psy.psy.data.models.QuestionnaireData
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.utils.QuestionnaireAnswerMapper

/**
 * Example demonstrating the new questionnaire answer system
 * 
 * Key improvements:
 * 1. Stores option IDs instead of localized text (supports language changes)
 * 2. Handles multiple answers for multi-choice questions
 * 3. Preserves custom "specify" text
 * 4. Easy to map back to questions for display
 */
object QuestionnaireAnswerExample {
    
    fun demonstrateAnswerStorage() {
        println("=== Questionnaire Answer Storage Example ===")
        
        // Example: User completes questionnaire
        val userAnswers = QuestionnaireAnswers(
            answers = listOf(
                // Question 1: Relationship status (Single choice)
                QuestionnaireAnswerPair("single", null),
                
                // Question 2: Takes medications (Yes/No)
                QuestionnaireAnswerPair("yes", null),
                
                // Question 3: Age (Dropdown)
                QuestionnaireAnswerPair("age_25_34", null),
                
                // Question 4: Therapy experience (Yes/No with specify)
                QuestionnaireAnswerPair("yes", "I had therapy 2 years ago for anxiety"),
                
                // Question 5: Chronic pain (Yes/No)
                QuestionnaireAnswerPair("no", null),
                
                // Question 6: Self-harm thoughts (Yes/No)
                QuestionnaireAnswerPair("yes", null),
                
                // Question 7: Last attempt (Single choice)
                QuestionnaireAnswerPair("less_than_24_hours", null),
                
                // Question 8: Thinking factors (Multi-choice with specify)
                QuestionnaireAnswerPair("depression", null),
                QuestionnaireAnswerPair("anxiety", null),
                QuestionnaireAnswerPair("other", "Feeling overwhelmed with work"),
                QuestionnaireAnswerPair("stress", null)
            )
        )
        
        println("Stored answers:")
        userAnswers.answers.forEachIndexed { index, answer ->
            println("  $index: optionId='${answer.optionId}', customValue='${answer.customValue}'")
        }
        
        // Convert to readable format for display
        val readableAnswers = QuestionnaireAnswerMapper.mapAnswersToReadableFormat(
            userAnswers.answers,
            QuestionnaireData.questions
        )
        
        println("\nReadable answers:")
        readableAnswers.forEach { (questionId, answer) ->
            println("  $questionId: $answer")
        }
        
        // Get specific multi-choice answers
        val thinkingFactors = QuestionnaireAnswerMapper.getAnswersForQuestion(
            "thinking_factors",
            userAnswers.answers,
            QuestionnaireData.questions
        )
        
        println("\nThinking factors (individual answers):")
        thinkingFactors.forEach { answer ->
            println("  - $answer")
        }
    }
    
    fun demonstrateLanguageChange() {
        println("\n=== Language Change Example ===")
        
        // Same stored answers, but now user changes language
        val storedAnswers = listOf(
            QuestionnaireAnswerPair("single", null),
            QuestionnaireAnswerPair("yes", null),
            QuestionnaireAnswerPair("depression", null),
            QuestionnaireAnswerPair("other", "Feeling overwhelmed with work")
        )
        
        println("Stored answers (language-independent):")
        storedAnswers.forEach { answer ->
            println("  optionId='${answer.optionId}', customValue='${answer.customValue}'")
        }
        
        // When displaying, the option.text will be localized based on current language
        println("\nWhen displaying in different languages:")
        println("  English: 'Single' (from option.text)")
        println("  German: 'Ledig' (from option.text)")
        println("  Custom text: 'Feeling overwhelmed with work' (preserved as-is)")
    }
    
    fun demonstrateMultipleAnswers() {
        println("\n=== Multiple Answers Example ===")
        
        // Multi-choice question with multiple selections
        val multiChoiceAnswers = listOf(
            QuestionnaireAnswerPair("depression", null),
            QuestionnaireAnswerPair("anxiety", null),
            QuestionnaireAnswerPair("stress", null),
            QuestionnaireAnswerPair("other", "Financial worries")
        )
        
        println("Multi-choice answers stored as separate pairs:")
        multiChoiceAnswers.forEach { answer ->
            println("  optionId='${answer.optionId}', customValue='${answer.customValue}'")
        }
        
        // When displaying, join with newlines
        val displayText = multiChoiceAnswers.map { answer ->
            // In real app, option.text would be localized
            val optionText = when (answer.optionId) {
                "depression" -> "I have been feeling depressed"
                "anxiety" -> "I have been feeling anxious"
                "stress" -> "I have been feeling stressed"
                "other" -> "Other"
                else -> "Unknown"
            }
            answer.customValue ?: optionText
        }.joinToString("\n")
        
        println("\nDisplay format:")
        println(displayText)
    }
}
