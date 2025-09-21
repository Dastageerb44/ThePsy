package org.psy.psy.utils

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.stringResource
import psycmp.composeapp.generated.resources.*
import psycmp.composeapp.generated.resources.Res

/**
 * Android-specific string factory implementation using Compose resources
 * This maintains the existing localization system for Android
 */
actual object PlatformStringFactory : StringFactory {
    
    // Note: These methods cannot be @Composable in the interface, so we'll need a different approach
    // For Android, we'll use the existing localizedString function approach
    
    // Intro Screen
    override fun getIntroTitle(): String = "Your Psyche Companion" // Fallback, should use localizedString in composables
    override fun getIntroSubtitle(): String = "Discover a safe space to talk, heal, and grow."
    override fun getGetStartedButton(): String = "Get Started"
    override fun getLanguageSelection(): String = "Language Selection"
    override fun getEnglish(): String = "English"
    override fun getGerman(): String = "German"
    
    // Role Selection Screen
    override fun getRoleSelectionTitle(): String = "Choose Your Role"
    override fun getTherapistRoleLabel(): String = "Therapist"
    override fun getClientRoleLabel(): String = "Client"
    
    // Therapy For Screen
    override fun getTherapyForTitle(): String = "Who is the Therapy For?"
    override fun getIndividualTherapyLabel(): String = "Individual"
    override fun getIndividualTherapyDescription(): String = "For myself & other"
    override fun getCoupleTherapyLabel(): String = "Couple"
    override fun getCoupleTherapyDescription(): String = "For me and my partner"
    override fun getIndividualTherapyIllustration(): DrawableResource = Res.drawable.therapy_for_individual
    override fun getCoupleTherapyIllustration(): DrawableResource = Res.drawable.therapy_couple
    
    // Content Descriptions
    override fun getLogoDescription(): String = "PsyCMp Logo"
    override fun getIntroIllustrationDescription(): String = "Welcome illustration"
    override fun getChooseScreenTopIllustration(): String = "Choose screen top illustration"
    override fun getAppLogoDescription(): String = "App logo"
    override fun getTherapistIllustration(): String = "Therapist illustration"
    override fun getClientIllustration(): String = "Client illustration"
    
    // Sign-in Screen
    override fun getLoginTitle(): String = "Log in" // Fallback, should use localizedString in composables
    override fun getEmailLabel(): String = "Email"
    override fun getEmailPlaceholder(): String = "example@gmail.com"
    override fun getPasswordLabel(): String = "Password"
    override fun getPasswordPlaceholder(): String = "••••••••••"
    override fun getLoginButton(): String = "Log in"
    override fun getNoAccountText(): String = "Don't have an account? "
    override fun getSignupLink(): String = "Sign up"
    override fun getLoginErrorTitle(): String = "Login Error"
    override fun getOkButton(): String = "OK"
    override fun getShowPassword(): String = "Show password"
    override fun getHidePassword(): String = "Hide password"
    override fun getLogoContentDescription(): String = "ThePsy Logo"
    
    // Onboarding Screen - Therapist
    override fun getTherapistOnboarding1Title(): String = "Stay Connected, Your Way"
    override fun getTherapistOnboarding1Description(): String = "Chat, voice, or video — choose how you communicate with clients. Seamless, secure, and flexible support at your fingertips."
    override fun getTherapistOnboarding2Title(): String = "Set your schedule with Ease"
    override fun getTherapistOnboarding2Description(): String = "Update your availability effortlessly using our smart calendar. Manage your time the way it works best for you."
    override fun getTherapistOnboarding3Title(): String = "Never Miss What Matters"
    override fun getTherapistOnboarding3Description(): String = "Get gentle reminders for upcoming sessions, reschedules, and important updates — all in real time."
    
    // Onboarding Screen - Client
    override fun getClientOnboarding1Title(): String = "Our Vision"
    override fun getClientOnboarding1Description(): String = "Our vision is to make therapy accessible to as many people as possible during challenging times."
    override fun getClientOnboarding2Title(): String = "Your Psyche Companion"
    override fun getClientOnboarding2Description(): String = "Discover a safe space to talk, heal, and grow. We're here to support your journey—one step at a time."
    override fun getClientOnboarding3Title(): String = "Support for your mental health, right at your fingertips"
    override fun getClientOnboarding3Description(): String = "Choose between video, phone, or chat sessions\nResponse from a therapist within 24 hours\nRisk and emotional check-ins before every session\nSecure and GDPR-compliant\nThree different subscription plans for various clients"
    
    // Sign-up Screen
    override fun getSignupTitle(): String = "Sign Up"
    override fun getNameLabel(): String = "Name"
    override fun getNamePlaceholder(): String = "e.g. John Smith"
    override fun getPhoneLabel(): String = "Phone number"
    override fun getPhonePlaceholder(): String = "+49"
    override fun getConfirmPasswordLabel(): String = "Confirm Password"
    override fun getTermsConditionsText(): String = "Agree to terms & conditions"
    override fun getAlreadyHaveAccountText(): String = "Already have an account? "
    override fun getSignupErrorTitle(): String = "Sign Up Error"
    override fun getNameContentDescription(): String = "Name"
    override fun getEmailContentDescription(): String = "Email"
    override fun getPhoneContentDescription(): String = "Phone"
    
    // Questionnaire UI
    override fun getBackButton(): String = "Back"
    override fun getQuestionnaireTitle(): String = "Questionnaire"
    override fun getQuestionCounter(current: Int, total: Int): String = "$current of $total"
    override fun getPlaceholderSpecify(): String = "Please specify"
    override fun getPlaceholderSelectAge(): String = "Select your age"
    override fun getDropdownContentDescription(): String = "Dropdown menu"
    override fun getSubmitButton(): String = "Submit"
    
    // Questionnaire Questions
    override fun getQuestionGender(): String = "What is your gender?"
    override fun getQuestionRelationshipStatus(): String = "What is your relationship status?"
    override fun getQuestionMedications(): String = "Are you currently taking any medications?"
    override fun getQuestionAge(): String = "What is your age?"
    override fun getQuestionTherapyExperience(): String = "Have you ever been to therapy before?"
    override fun getQuestionChronicPain(): String = "Do you experience chronic pain?"
    override fun getQuestionLastTherapyAttempt(): String = "When was your last therapy attempt?"
    override fun getQuestionThinkingFactors(): String = "What factors are making you think about therapy?"
    
    // Questionnaire Options
    override fun getOptionFemale(): String = "Female"
    override fun getOptionMale(): String = "Male"
    override fun getOptionDiverse(): String = "Diverse"
    override fun getOptionPleaseSpecify(): String = "Please specify"
    override fun getOptionSingle(): String = "Single"
    override fun getOptionInRelationship(): String = "In a relationship"
    override fun getOptionMarried(): String = "Married"
    override fun getOptionDivorced(): String = "Divorced"
    override fun getOptionWidowed(): String = "Widowed"
    override fun getOptionComplicated(): String = "It's complicated"
    override fun getOptionYes(): String = "Yes"
    override fun getOptionNo(): String = "No"
    override fun getOption24Hours(): String = "24 hours"
    override fun getOptionWeek(): String = "A week"
    override fun getOptionMonth(): String = "A month"
    override fun getOptionNever(): String = "Never"
    override fun getOptionFeelingDepressed(): String = "Feeling depressed"
    override fun getOptionAnxiousWorried(): String = "Feeling anxious or worried"
    override fun getOptionPanicAttacks(): String = "Panic attacks"
    override fun getOptionTroubleFocusing(): String = "Trouble focusing"
    override fun getOptionConflictRelationships(): String = "Conflict in relationships"
    override fun getOptionSelfDiscovery(): String = "Self-discovery"
    override fun getOptionOther(): String = "Other"
}

/**
 * Composable helper functions for Android that use the resource system
 */
object AndroidStringHelper {
    @Composable
    fun getIntroTitle(): String = stringResource(Res.string.intro_title)
    
    @Composable
    fun getIntroSubtitle(): String = stringResource(Res.string.intro_subtitle)
    
    @Composable
    fun getGetStartedButton(): String = stringResource(Res.string.get_started_button)
    
    @Composable
    fun getRoleSelectionTitle(): String = stringResource(Res.string.role_selection_title)
    
    @Composable
    fun getTherapistRoleLabel(): String = stringResource(Res.string.therapist_role_label)
    
    @Composable
    fun getClientRoleLabel(): String = stringResource(Res.string.client_role_label)
}