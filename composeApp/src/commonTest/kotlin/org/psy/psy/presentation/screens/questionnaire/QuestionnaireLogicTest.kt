package org.psy.psy.presentation.screens.questionnaire

import org.psy.psy.data.models.Question
import org.psy.psy.data.models.QuestionAnswer
import org.psy.psy.data.models.QuestionOption
import org.psy.psy.data.models.QuestionType
import org.psy.psy.data.models.QuestionnaireData
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.domain.model.QuestionnaireAnswers
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class QuestionnaireLogicTest {

    @Test
    fun `questionnaire data should have correct structure`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        assertTrue(questions.isNotEmpty(), "Should have questions")
        assertTrue(questions.all { it.id.isNotBlank() }, "All questions should have IDs")
        assertTrue(questions.all { it.text.isNotBlank() }, "All questions should have text")
        assertTrue(questions.all { it.options.isNotEmpty() }, "All questions should have options")
    }

    @Test
    fun `question types should be valid`() {
        // Given
        val questions = QuestionnaireData.questions
        val validTypes = QuestionType.values()
        
        // When & Then
        questions.forEach { question ->
            assertTrue(validTypes.contains(question.type), "Question type should be valid: ${question.type}")
        }
    }

    @Test
    fun `question options should have valid structure`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        questions.forEach { question ->
            question.options.forEach { option ->
                assertTrue(option.id.isNotBlank(), "Option ID should not be blank")
                assertTrue(option.text.isNotBlank(), "Option text should not be blank")
            }
        }
    }

    @Test
    fun `questionnaire answers structure should work correctly`() {
        // Given
        val answerPairs = listOf(
            QuestionnaireAnswerPair("option1", null),
            QuestionnaireAnswerPair("option2", "custom text")
        )
        val answers = QuestionnaireAnswers(answerPairs)
        
        // When & Then
        assertEquals(2, answers.answers.size, "Should have 2 answers")
        assertEquals("option1", answers.answers[0].optionId, "First option ID should match")
        assertTrue(answers.answers[0].customValue == null, "First custom value should be null")
        assertEquals("option2", answers.answers[1].optionId, "Second option ID should match")
        assertEquals("custom text", answers.answers[1].customValue, "Second custom value should match")
    }

    @Test
    fun `question answer structure should work correctly`() {
        // Given
        val answer = QuestionAnswer(
            questionId = "test_question",
            selectedOptionIds = listOf("option1", "option2"),
            specifyText = "custom text",
            dropdownValue = "Option 1"
        )
        
        // When & Then
        assertEquals("test_question", answer.questionId, "Question ID should match")
        assertEquals(2, answer.selectedOptionIds.size, "Should have 2 selected options")
        assertTrue(answer.selectedOptionIds.contains("option1"), "Should contain option1")
        assertTrue(answer.selectedOptionIds.contains("option2"), "Should contain option2")
        assertEquals("custom text", answer.specifyText, "Specify text should match")
        assertEquals("Option 1", answer.dropdownValue, "Dropdown value should match")
    }

    @Test
    fun `question option structure should work correctly`() {
        // Given
        val option = QuestionOption(
            id = "test_option",
            text = "Test Option",
            hasSpecifyField = true
        )
        
        // When & Then
        assertEquals("test_option", option.id, "Option ID should match")
        assertEquals("Test Option", option.text, "Option text should match")
        assertTrue(option.hasSpecifyField, "Should have specify field")
    }

    @Test
    fun `question structure should work correctly`() {
        // Given
        val question = Question(
            id = "test_question",
            text = "Test Question",
            type = QuestionType.SINGLE_CHOICE,
            options = listOf(
                QuestionOption("option1", "Option 1"),
                QuestionOption("option2", "Option 2")
            ),
            isRequired = true
        )
        
        // When & Then
        assertEquals("test_question", question.id, "Question ID should match")
        assertEquals("Test Question", question.text, "Question text should match")
        assertEquals(QuestionType.SINGLE_CHOICE, question.type, "Question type should match")
        assertEquals(2, question.options.size, "Should have 2 options")
        assertTrue(question.isRequired, "Question should be required")
    }

    @Test
    fun `questionnaire data should have specific questions`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        assertTrue(questions.any { it.id == "thinking_factors" }, "Should have thinking factors question")
        assertTrue(questions.any { it.id == "self_harm_thoughts" }, "Should have self harm thoughts question")
        assertTrue(questions.any { it.id == "relationship_status" }, "Should have relationship status question")
        assertTrue(questions.any { it.id == "medications" }, "Should have medications question")
        assertTrue(questions.any { it.id == "age" }, "Should have age question")
    }

    @Test
    fun `questionnaire data should have correct question types`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        assertTrue(questions.any { it.type == QuestionType.SINGLE_CHOICE }, "Should have single choice questions")
        assertTrue(questions.any { it.type == QuestionType.MULTI_CHOICE_SPECIFY }, "Should have multi choice specify questions")
        assertTrue(questions.any { it.type == QuestionType.YES_NO }, "Should have yes/no questions")
        assertTrue(questions.any { it.type == QuestionType.YES_NO_SPECIFY }, "Should have yes/no specify questions")
        assertTrue(questions.any { it.type == QuestionType.DROPDOWN }, "Should have dropdown questions")
    }

    @Test
    fun `questionnaire data should have specify fields where needed`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        val questionsWithSpecify = questions.filter { question ->
            question.options.any { it.hasSpecifyField }
        }
        assertTrue(questionsWithSpecify.isNotEmpty(), "Should have questions with specify fields")
        
        // Check specific questions that should have specify fields
        val thinkingFactorsQuestion = questions.find { it.id == "thinking_factors" }
        assertTrue(thinkingFactorsQuestion != null, "Should have thinking factors question")
        assertTrue(thinkingFactorsQuestion!!.options.any { it.hasSpecifyField }, "Thinking factors should have specify field")
    }

    @Test
    fun `questionnaire data should have conditional logic`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        val questionsWithConditional = questions.filter { it.conditionalLogic != null }
        assertTrue(questionsWithConditional.isNotEmpty(), "Should have questions with conditional logic")
        
        // Check specific question with conditional logic
        val lastTherapyAttemptQuestion = questions.find { it.id == "last_therapy_attempt" }
        assertTrue(lastTherapyAttemptQuestion != null, "Should have last therapy attempt question")
        assertTrue(lastTherapyAttemptQuestion!!.conditionalLogic != null, "Last therapy attempt should have conditional logic")
    }

    @Test
    fun `questionnaire data should have valid conditional logic`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        questions.forEach { question ->
            question.conditionalLogic?.let { logic ->
                assertTrue(logic.dependsOnQuestionId.isNotBlank(), "Dependent question ID should not be blank")
                assertTrue(logic.dependsOnAnswerIds.isNotEmpty(), "Dependent answer IDs should not be empty")
            }
        }
    }

    @Test
    fun `questionnaire data should have valid question IDs`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        val questionIds = questions.map { it.id }
        val uniqueIds = questionIds.toSet()
        assertEquals(questionIds.size, uniqueIds.size, "All question IDs should be unique")
    }

    @Test
    fun `questionnaire data should have correct number of questions`() {
        // Given
        val questions = QuestionnaireData.questions
        
        // When & Then
        assertTrue(questions.size >= 7, "Should have at least 7 questions")
        assertTrue(questions.size <= 10, "Should have at most 10 questions")
    }

    @Test
    fun `questionnaire data should have age question with correct range`() {
        // Given
        val questions = QuestionnaireData.questions
        val ageQuestion = questions.find { it.id == "age" }
        
        // When & Then
        assertTrue(ageQuestion != null, "Should have age question")
        assertEquals(QuestionType.DROPDOWN, ageQuestion!!.type, "Age question should be dropdown")
        assertTrue(ageQuestion.options.size >= 80, "Age question should have many options (18-100)")
        assertTrue(ageQuestion.options.any { it.id == "18" }, "Should have age 18 option")
        assertTrue(ageQuestion.options.any { it.id == "100" }, "Should have age 100 option")
    }
}