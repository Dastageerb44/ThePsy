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
    
    // Sign-in Screen
    fun getLoginTitle(): String
    fun getEmailLabel(): String
    fun getEmailPlaceholder(): String
    fun getPasswordLabel(): String
    fun getPasswordPlaceholder(): String
    fun getLoginButton(): String
    fun getNoAccountText(): String
    fun getSignupLink(): String
    fun getLoginErrorTitle(): String
    fun getOkButton(): String
    fun getShowPassword(): String
    fun getHidePassword(): String
    fun getLogoContentDescription(): String
}

/**
 * Expected platform-specific implementation
 */
expect object PlatformStringFactory : StringFactory