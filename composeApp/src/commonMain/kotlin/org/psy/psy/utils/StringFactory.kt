package org.psy.psy.utils

/**
 * Platform-specific string factory interface
 * Allows different implementations for web (hardcoded strings) vs mobile (resource strings)
 */
interface StringFactory {
    // Intro Screen
    fun getIntroTitle(): String
    fun getIntroSubtitle(): String
    fun getGetStartedButton(): String
    fun getLanguageSelection(): String
    fun getEnglish(): String
    fun getGerman(): String
    
    // Role Selection Screen
    fun getRoleSelectionTitle(): String
    fun getTherapistRoleLabel(): String
    fun getClientRoleLabel(): String
    
    // Content Descriptions
    fun getLogoDescription(): String
    fun getIntroIllustrationDescription(): String
    fun getChooseScreenTopIllustration(): String
    fun getAppLogoDescription(): String
    fun getTherapistIllustration(): String
    fun getClientIllustration(): String
}

/**
 * Expected platform-specific implementation
 */
expect object PlatformStringFactory : StringFactory