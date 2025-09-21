package org.psy.psy.utils

/**
 * iOS-specific string factory implementation using Compose resources
 * This maintains the existing localization system for iOS
 */
actual object PlatformStringFactory : StringFactory {
    
    // For iOS, we'll use the existing localizedString function approach in composables
    // These are fallback values
    
    // Intro Screen
    override fun getIntroTitle(): String = "Welcome to PsyCMp"
    override fun getIntroSubtitle(): String = "Your mental health companion"
    override fun getGetStartedButton(): String = "Get Started"
    override fun getLanguageSelection(): String = "Language Selection"
    override fun getEnglish(): String = "English"
    override fun getGerman(): String = "German"
    
    // Role Selection Screen
    override fun getRoleSelectionTitle(): String = "Choose Your Role"
    override fun getTherapistRoleLabel(): String = "Therapist"
    override fun getClientRoleLabel(): String = "Client"
    
    // Content Descriptions
    override fun getLogoDescription(): String = "PsyCMp Logo"
    override fun getIntroIllustrationDescription(): String = "Welcome illustration"
    override fun getChooseScreenTopIllustration(): String = "Choose screen top illustration"
    override fun getAppLogoDescription(): String = "App logo"
    override fun getTherapistIllustration(): String = "Therapist illustration"
    override fun getClientIllustration(): String = "Client illustration"
}