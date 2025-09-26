package org.psy.psy.utils

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.*

/**
 * Platform enum for distinguishing between different platforms
 */
enum class Platform {
    WEB, ANDROID, IOS
}

/**
 * Expected function to get the current platform
 */
expect fun getPlatform(): Platform

/**
 * Simplified platform-agnostic string helper
 * Only distinguishes between WEB (uses WebStringFactory) vs MOBILE (uses Compose resources)
 * This eliminates the need for platform-specific StringFactory implementations
 */
object PlatformStringHelper {
    
    // Intro Screen
    @Composable
    fun getIntroTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.intro_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.intro_title)
        }
    }
    
    @Composable
    fun getIntroSubtitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.intro_subtitle)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.intro_subtitle)
        }
    }
    
    @Composable
    fun getGetStartedButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.get_started_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.get_started_button)
        }
    }

    @Composable
    fun getLanguageSelection(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.language_selection)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.language_selection)
        }
    }
    
    @Composable
    fun getEnglish(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.english)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.english)
        }
    }
    
    @Composable
    fun getGerman(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.german)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.german)
        }
    }
    
    // Role Selection Screen
    @Composable
    fun getRoleSelectionTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.role_selection_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.role_selection_title)
        }
    }
    
    @Composable
    fun getTherapistRoleLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapist_role_label)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_role_label)
        }
    }
    
    @Composable
    fun getClientRoleLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.client_role_label)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_role_label)
        }
    }
    
    // Therapy For Screen
    @Composable
    fun getTherapyForTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapy_for_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapy_for_title)
        }
    }
    
    @Composable
    fun getIndividualTherapyLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.individual_therapy_label)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.individual_therapy_label)
        }
    }
    
    @Composable
    fun getCoupleTherapyLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.couple_therapy_label)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.couple_therapy_label)
        }
    }
    
    @Composable
    fun getIndividualTherapySubheading(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.individual_therapy_subheading)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.individual_therapy_subheading)
        }
    }
    
    @Composable
    fun getCoupleTherapySubheading(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.couple_therapy_subheading)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.couple_therapy_subheading)
        }
    }
    
    // Get To Know Screen
    @Composable
    fun getGetToKnowTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.get_to_know_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.get_to_know_title)
        }
    }
    
    @Composable
    fun getGetToKnowDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.get_to_know_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.get_to_know_description)
        }
    }
    
    @Composable
    fun getLetsBeginButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.lets_begin_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.lets_begin_button)
        }
    }
    
    // Drawable resources - these remain the same for all platforms
    @Composable
    fun getIndividualTherapyIllustration(): org.jetbrains.compose.resources.DrawableResource {
        return Res.drawable.therapy_for_individual
    }
    
    @Composable
    fun getCoupleTherapyIllustration(): org.jetbrains.compose.resources.DrawableResource {
        return Res.drawable.therapy_couple
    }
    
    // Sign-in Screen
    @Composable
    fun getLoginTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.login_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.login_title)
        }
    }
    
    @Composable
    fun getEmailLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.email_label)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.email_label)
        }
    }
    
    @Composable
    fun getEmailPlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.email_placeholder)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.email_placeholder)
        }
    }
    
    @Composable
    fun getPasswordLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.password_label)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.password_label)
        }
    }
    
    @Composable
    fun getPasswordPlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.password_placeholder)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.password_placeholder)
        }
    }
    
    @Composable
    fun getLoginButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.login_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.login_button)
        }
    }
    
    @Composable
    fun getNoAccountText(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.no_account_text)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.no_account_text)
        }
    }
    
    @Composable
    fun getSignupLink(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.signup_link)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.signup_link)
        }
    }
    
    @Composable
    fun getLoginErrorTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.login_error_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.login_error_title)
        }
    }
    
    @Composable
    fun getOkButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.ok_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.ok_button)
        }
    }
    
    @Composable
    fun getShowPassword(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.show_password)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.show_password)
        }
    }
    
    @Composable
    fun getHidePassword(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.hide_password)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.hide_password)
        }
    }
    


    // App Information
    @Composable
    fun getAppName(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.app_name)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.app_name)
        }
    }
    
    @Composable
    fun getAppDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.app_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.app_description)
        }
    }
    
    // Questionnaire Screen
    @Composable
    fun getQuestionnaireTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.questionnaire_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.questionnaire_title)
        }
    }
    
    @Composable
    fun getQuestionCounter(currentStep: Int, totalSteps: Int): String {
        return when (getPlatform()) {
            Platform.WEB -> "Question $currentStep of $totalSteps"
            Platform.ANDROID, Platform.IOS -> "Question $currentStep of $totalSteps"
        }
    }
    
    @Composable
    fun getBackButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.back_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.back_button)
        }
    }
    
    @Composable
    fun getSubmitButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.submit_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.submit_button)
        }
    }
    
    @Composable
    fun getNextButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.next_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.next_button)
        }
    }
    
    @Composable
    fun getCompleteButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.complete_button)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.complete_button)
        }
    }
    
    @Composable
    fun getCompletionTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.completion_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.completion_title)
        }
    }
    
    @Composable
    fun getCompletionMessage(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.completion_message)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.completion_message)
        }
    }
    
    @Composable
    fun getGetStartedQuestionnaire(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.get_started_questionnaire)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.get_started_questionnaire)
        }
    }
    
    // Questionnaire Questions
    @Composable
    fun getQuestionGender(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_gender)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_gender)
        }
    }
    
    @Composable
    fun getQuestionRelationshipStatus(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_relationship_status)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_relationship_status)
        }
    }
    
    @Composable
    fun getQuestionMedications(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_medications)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_medications)
        }
    }
    
    @Composable
    fun getQuestionAge(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_age)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_age)
        }
    }
    
    @Composable
    fun getQuestionTherapyExperience(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_therapy_experience)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_therapy_experience)
        }
    }
    
    @Composable
    fun getQuestionChronicPain(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_chronic_pain)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_chronic_pain)
        }
    }
    
    @Composable
    fun getQuestionSelfHarmThoughts(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_self_harm_thoughts)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_self_harm_thoughts)
        }
    }
    
    @Composable
    fun getQuestionLastTherapyAttempt(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_last_therapy_attempt)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_last_therapy_attempt)
        }
    }
    
    @Composable
    fun getQuestionThinkingFactors(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.question_thinking_factors)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_thinking_factors)
        }
    }
    
    // Questionnaire Options
    @Composable
    fun getOptionFemale(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_female)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_female)
        }
    }
    
    @Composable
    fun getOptionMale(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_male)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_male)
        }
    }
    
    @Composable
    fun getOptionDiverse(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_diverse)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_diverse)
        }
    }
    
    @Composable
    fun getOptionPleaseSpecify(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_please_specify)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_please_specify)
        }
    }
    
    @Composable
    fun getOptionSingle(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_single)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_single)
        }
    }
    
    @Composable
    fun getOptionInRelationship(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_in_relationship)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_in_relationship)
        }
    }
    
    @Composable
    fun getOptionMarried(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_married)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_married)
        }
    }
    
    @Composable
    fun getOptionDivorced(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_divorced)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_divorced)
        }
    }
    
    @Composable
    fun getOptionWidowed(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_widowed)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_widowed)
        }
    }
    
    @Composable
    fun getOptionComplicated(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_complicated)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_complicated)
        }
    }
    
    @Composable
    fun getOptionYes(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_yes)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_yes)
        }
    }
    
    @Composable
    fun getOptionNo(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_no)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_no)
        }
    }
    
    @Composable
    fun getOption24Hours(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_24_hours)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_24_hours)
        }
    }
    
    @Composable
    fun getOptionWeek(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_week)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_week)
        }
    }
    
    @Composable
    fun getOptionMonth(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_month)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_month)
        }
    }
    
    @Composable
    fun getOptionNever(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_never)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_never)
        }
    }
    
    @Composable
    fun getOptionFeelingDepressed(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_feeling_depressed)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_feeling_depressed)
        }
    }
    
    @Composable
    fun getOptionAnxiousWorried(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_anxious_worried)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_anxious_worried)
        }
    }
    
    @Composable
    fun getOptionPanicAttacks(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_panic_attacks)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_panic_attacks)
        }
    }
    
    @Composable
    fun getOptionTroubleFocusing(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_trouble_focusing)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_trouble_focusing)
        }
    }
    
    @Composable
    fun getOptionConflictRelationships(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_conflict_relationships)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_conflict_relationships)
        }
    }
    
    @Composable
    fun getOptionSelfDiscovery(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_self_discovery)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_self_discovery)
        }
    }
    
    @Composable
    fun getOptionOther(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.option_other)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_other)
        }
    }
    
    @Composable
    fun getPlaceholderSpecify(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Please specify..."
            Platform.ANDROID, Platform.IOS -> "Please specify..."
        }
    }
    
    @Composable
    fun getPlaceholderSelectAge(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Select your age"
            Platform.ANDROID, Platform.IOS -> "Select your age"
        }
    }
    

    
    @Composable
    fun getClientOnboarding1Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.client_onboarding_1_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_1_title)
        }
    }
    
    @Composable
    fun getClientOnboarding1Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.client_onboarding_1_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_1_description)
        }
    }
    
    @Composable
    fun getClientOnboarding2Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.client_onboarding_2_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_2_title)
        }
    }
    
    @Composable
    fun getClientOnboarding2Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.client_onboarding_2_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_2_description)
        }
    }
    
    @Composable
    fun getClientOnboarding3Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.client_onboarding_3_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_3_title)
        }
    }
    
    @Composable
    fun getClientOnboarding3Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.client_onboarding_3_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_3_description)
        }
    }
    
    @Composable
    fun getTherapistOnboarding1Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapist_onboarding_1_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_1_title)
        }
    }
    
    @Composable
    fun getTherapistOnboarding1Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapist_onboarding_1_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_1_description)
        }
    }
    
    @Composable
    fun getTherapistOnboarding2Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapist_onboarding_2_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_2_title)
        }
    }
    
    @Composable
    fun getTherapistOnboarding2Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapist_onboarding_2_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_2_description)
        }
    }
    
    @Composable
    fun getTherapistOnboarding3Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapist_onboarding_3_title)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_3_title)
        }
    }
    
    @Composable
    fun getTherapistOnboarding3Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.therapist_onboarding_3_description)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_3_description)
        }
    }

    @Composable
    fun getPhonePlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Enter your phone number"
            Platform.ANDROID, Platform.IOS -> "Enter your phone number"
        }
    }
    
    @Composable
    fun getConfirmPasswordLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Confirm Password"
            Platform.ANDROID, Platform.IOS -> "Confirm Password"
        }
    }
    
    @Composable
    fun getTermsConditionsText(): String {
        return when (getPlatform()) {
            Platform.WEB -> "By signing up, you agree to our Terms and Conditions"
            Platform.ANDROID, Platform.IOS -> "By signing up, you agree to our Terms and Conditions"
        }
    }
    
    @Composable
    fun getSignupTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Create Account"
            Platform.ANDROID, Platform.IOS -> "Create Account"
        }
    }
    
    @Composable
    fun getAlreadyHaveAccountText(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Already have an account? Sign in"
            Platform.ANDROID, Platform.IOS -> "Already have an account? Sign in"
        }
    }
    
    @Composable
    fun getSignupErrorTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Signup Error"
            Platform.ANDROID, Platform.IOS -> "Signup Error"
        }
    }
    
    @Composable
    fun getNameLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Name"
            Platform.ANDROID, Platform.IOS -> "Name"
        }
    }
    
    @Composable
    fun getNamePlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> "Enter your full name"
            Platform.ANDROID, Platform.IOS -> "Enter your full name"
        }
    }
    
    // Gender Selection
    @Composable
    fun getGenderLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.gender_label)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.gender_label)
        }
    }
    
    @Composable
    fun getGenderMale(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.gender_male)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.gender_male)
        }
    }
    
    @Composable
    fun getGenderFemale(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.gender_female)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.gender_female)
        }
    }
    
    @Composable
    fun getGenderOther(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.gender_other)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.gender_other)
        }
    }
    
    @Composable
    fun getGenderOtherSpecify(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.gender_other_specify)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.gender_other_specify)
        }
    }
    
    @Composable
    fun getGenderOtherPlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> WebStringFactory.getString(Res.string.gender_other_placeholder)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.gender_other_placeholder)
        }
    }
}