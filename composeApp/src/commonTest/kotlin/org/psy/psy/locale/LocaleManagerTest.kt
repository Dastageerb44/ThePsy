package org.psy.psy.locale

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest

class LocaleManagerTest {

    @Test
    fun `test initial language is English`() = runTest {
        val localeManager = LocaleManager()
        val initialLanguage = localeManager.currentLanguage.first()
        assertEquals(AppLanguage.ENGLISH, initialLanguage)
    }

    @Test
    fun `test language change to German`() = runTest {
        val localeManager = LocaleManager()
        
        // Change to German
        localeManager.setLanguage(AppLanguage.GERMAN)
        
        val currentLanguage = localeManager.currentLanguage.first()
        assertEquals(AppLanguage.GERMAN, currentLanguage)
    }

    @Test
    fun `test language change to English`() = runTest {
        val localeManager = LocaleManager()
        
        // First change to German
        localeManager.setLanguage(AppLanguage.GERMAN)
        
        // Then change back to English
        localeManager.setLanguage(AppLanguage.ENGLISH)
        
        val currentLanguage = localeManager.currentLanguage.first()
        assertEquals(AppLanguage.ENGLISH, currentLanguage)
    }

    @Test
    fun `test AppLanguage enum properties`() {
        // Test English language properties
        assertEquals("en", AppLanguage.ENGLISH.code)
        assertEquals("English", AppLanguage.ENGLISH.displayName)
        
        // Test German language properties
        assertEquals("de", AppLanguage.GERMAN.code)
        assertEquals("Deutsch", AppLanguage.GERMAN.displayName)
    }

    @Test
    fun `test AppLanguage fromCode function`() {
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromCode("en"))
        assertEquals(AppLanguage.GERMAN, AppLanguage.fromCode("de"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromCode("invalid")) // Should default to English
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromCode("")) // Should default to English
    }

    @Test
    fun `test locale manager instance creation`() {
        val localeManager = LocaleManager()
        assertNotNull(localeManager)
        assertNotNull(localeManager.currentLanguage)
    }

    @Test
    fun `test multiple language changes`() = runTest {
        val localeManager = LocaleManager()
        
        // Test multiple rapid changes
        localeManager.setLanguage(AppLanguage.GERMAN)
        localeManager.setLanguage(AppLanguage.ENGLISH)
        localeManager.setLanguage(AppLanguage.GERMAN)
        localeManager.setLanguage(AppLanguage.ENGLISH)
        
        val finalLanguage = localeManager.currentLanguage.first()
        assertEquals(AppLanguage.ENGLISH, finalLanguage)
    }

    @Test
    fun `test language state persistence concept`() = runTest {
        // This test verifies the concept of language state management
        // In a real app, this would test actual persistence
        val localeManager = LocaleManager()
        
        localeManager.setLanguage(AppLanguage.GERMAN)
        val language1 = localeManager.currentLanguage.first()
        
        // Simulate app restart by creating new instance
        // In real implementation, this would load from storage
        val newLocaleManager = LocaleManager()
        val language2 = newLocaleManager.currentLanguage.first()
        
        // Currently defaults to English on new instance
        // In production, this would load the saved preference
        assertEquals(AppLanguage.GERMAN, language1)
        assertEquals(AppLanguage.ENGLISH, language2) // Default behavior
    }
}