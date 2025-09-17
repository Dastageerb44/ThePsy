package org.psy.psy.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import kotlin.test.Test
import org.psy.psy.App
import org.psy.psy.locale.AppLanguage
import org.psy.psy.locale.LocaleManager
import org.psy.psy.locale.LocaleProvider

class AppUITest {

    private val composeTestRule = createComposeRule()

    @Test
    fun `test language selector is visible`() {
        composeTestRule.setContent {
            App()
        }

        // Check if language selector is displayed
        composeTestRule
            .onNodeWithText("English")
            .assertIsDisplayed()
    }

    @Test
    fun `test language selector click opens bottom sheet`() {
        composeTestRule.setContent {
            App()
        }

        // Click on language selector
        composeTestRule
            .onNodeWithText("English")
            .performClick()

        // Check if bottom sheet options are displayed
        composeTestRule
            .onNodeWithText("English")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Deutsch")
            .assertIsDisplayed()
    }

    @Test
    fun `test language selection changes display`() {
        composeTestRule.setContent {
            App()
        }

        // Open language selector
        composeTestRule
            .onNodeWithText("English")
            .performClick()

        // Select German
        composeTestRule
            .onAllNodesWithText("Deutsch")
            .onFirst()
            .performClick()

        // Verify the language selector now shows German
        composeTestRule
            .onNodeWithText("Deutsch")
            .assertIsDisplayed()
    }

    @Test
    fun `test bottom sheet closes after language selection`() {
        composeTestRule.setContent {
            App()
        }

        // Open language selector
        composeTestRule
            .onNodeWithText("English")
            .performClick()

        // Verify bottom sheet is open (both language options visible)
        composeTestRule
            .onAllNodesWithText("English")
            .assertCountEquals(2) // One in selector, one in bottom sheet

        // Select a language
        composeTestRule
            .onAllNodesWithText("Deutsch")
            .onFirst()
            .performClick()

        // Verify bottom sheet is closed (only one language option visible)
        composeTestRule
            .onAllNodesWithText("Deutsch")
            .assertCountEquals(1) // Only in selector
    }

    @Test
    fun `test language selector positioning`() {
        composeTestRule.setContent {
            App()
        }

        // Check if language selector exists and is clickable
        composeTestRule
            .onNodeWithText("English")
            .assertIsDisplayed()
            .assertHasClickAction()
    }

    @Test
    fun `test language options have correct text`() {
        composeTestRule.setContent {
            App()
        }

        // Open language selector
        composeTestRule
            .onNodeWithText("English")
            .performClick()

        // Verify both language options are present with correct text
        composeTestRule
            .onNodeWithText("English")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Deutsch")
            .assertIsDisplayed()
    }

    @Test
    fun `test selected language shows check mark`() {
        composeTestRule.setContent {
            App()
        }

        // Open language selector
        composeTestRule
            .onNodeWithText("English")
            .performClick()

        // Check if the selected language (English by default) has a check mark
        // This would need to be implemented with content description or test tags
        composeTestRule
            .onNodeWithContentDescription("Selected")
            .assertIsDisplayed()
    }

    @Test
    fun `test role selection cards are displayed`() {
        composeTestRule.setContent {
            App()
        }

        // Check if role selection cards are displayed
        composeTestRule
            .onNodeWithText("I am a Therapist")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("I am a Client")
            .assertIsDisplayed()
    }

    @Test
    fun `test app layout structure`() {
        composeTestRule.setContent {
            App()
        }

        // Verify main components are present
        composeTestRule
            .onNodeWithText("English") // Language selector
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("I am a Therapist") // Role cards
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("I am a Client")
            .assertIsDisplayed()
    }
}