package org.psy.psy.utils

import org.jetbrains.compose.resources.DrawableResource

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
    
    // Onboarding Screen - Therapist
    fun getTherapistOnboarding1Title(): String
    fun getTherapistOnboarding1Description(): String
    fun getTherapistOnboarding2Title(): String
    fun getTherapistOnboarding2Description(): String
    fun getTherapistOnboarding3Title(): String
    fun getTherapistOnboarding3Description(): String
    
    // Onboarding Screen - Client
    fun getClientOnboarding1Title(): String
    fun getClientOnboarding1Description(): String
    fun getClientOnboarding2Title(): String
    fun getClientOnboarding2Description(): String
    fun getClientOnboarding3Title(): String
    fun getClientOnboarding3Description(): String
    
    // Sign-up Screen
    fun getSignupTitle(): String
    fun getNameLabel(): String
    fun getNamePlaceholder(): String
    fun getPhoneLabel(): String
    fun getPhonePlaceholder(): String
    fun getConfirmPasswordLabel(): String
    fun getTermsConditionsText(): String
    fun getAlreadyHaveAccountText(): String
    fun getSignupErrorTitle(): String
    fun getNameContentDescription(): String
    fun getEmailContentDescription(): String
    fun getPhoneContentDescription(): String
    
    // Questionnaire UI
    fun getBackButton(): String
    fun getQuestionnaireTitle(): String
    fun getQuestionCounter(current: Int, total: Int): String
    fun getPlaceholderSpecify(): String
    fun getPlaceholderSelectAge(): String
    fun getDropdownContentDescription(): String
    fun getSubmitButton(): String
    
    // Questionnaire Questions
    fun getQuestionGender(): String
    fun getQuestionRelationshipStatus(): String
    fun getQuestionMedications(): String
    fun getQuestionAge(): String
    fun getQuestionTherapyExperience(): String
    fun getQuestionChronicPain(): String
    fun getQuestionLastTherapyAttempt(): String
    fun getQuestionThinkingFactors(): String
    
    // Questionnaire Options
    fun getOptionFemale(): String
    fun getOptionMale(): String
    fun getOptionDiverse(): String
    fun getOptionPleaseSpecify(): String
    fun getOptionSingle(): String
    fun getOptionInRelationship(): String
    fun getOptionMarried(): String
    fun getOptionDivorced(): String
    fun getOptionWidowed(): String
    fun getOptionComplicated(): String
    fun getOptionYes(): String
    fun getOptionNo(): String
    fun getOption24Hours(): String
    fun getOptionWeek(): String
    fun getOptionMonth(): String
    fun getOptionNever(): String
    fun getOptionFeelingDepressed(): String
    fun getOptionAnxiousWorried(): String
    fun getOptionPanicAttacks(): String
    fun getOptionTroubleFocusing(): String
    fun getOptionConflictRelationships(): String
    fun getOptionSelfDiscovery(): String
    fun getOptionOther(): String
    
    // Therapy For Screen
    fun getTherapyForTitle(): String
    fun getIndividualTherapyLabel(): String
    fun getIndividualTherapyDescription(): String
    fun getCoupleTherapyLabel(): String
    fun getCoupleTherapyDescription(): String
    fun getIndividualTherapyIllustration(): DrawableResource
    fun getCoupleTherapyIllustration(): DrawableResource
}

/**
 * Expected platform-specific implementation
 */
expect object PlatformStringFactory : StringFactory