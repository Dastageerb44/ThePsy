package org.psy.psy.utils

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.DrawableResource
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.intro_title
import psycmp.composeapp.generated.resources.intro_subtitle
import psycmp.composeapp.generated.resources.get_started_button
import psycmp.composeapp.generated.resources.role_selection_title
import psycmp.composeapp.generated.resources.therapist_role_label
import psycmp.composeapp.generated.resources.client_role_label
import psycmp.composeapp.generated.resources.language_selection
import psycmp.composeapp.generated.resources.english
import psycmp.composeapp.generated.resources.german
import psycmp.composeapp.generated.resources.login_title
import psycmp.composeapp.generated.resources.email_label
import psycmp.composeapp.generated.resources.email_placeholder
import psycmp.composeapp.generated.resources.password_label
import psycmp.composeapp.generated.resources.password_placeholder
import psycmp.composeapp.generated.resources.login_button
import psycmp.composeapp.generated.resources.no_account_text
import psycmp.composeapp.generated.resources.signup_link
import psycmp.composeapp.generated.resources.login_error_title
import psycmp.composeapp.generated.resources.ok_button
import psycmp.composeapp.generated.resources.show_password
import psycmp.composeapp.generated.resources.hide_password
import psycmp.composeapp.generated.resources.logo_content_description
import psycmp.composeapp.generated.resources.therapist_onboarding_1_title
import psycmp.composeapp.generated.resources.therapist_onboarding_1_description
import psycmp.composeapp.generated.resources.therapist_onboarding_2_title
import psycmp.composeapp.generated.resources.therapist_onboarding_2_description
import psycmp.composeapp.generated.resources.therapist_onboarding_3_title
import psycmp.composeapp.generated.resources.therapist_onboarding_3_description
import psycmp.composeapp.generated.resources.client_onboarding_1_title
import psycmp.composeapp.generated.resources.client_onboarding_1_description
import psycmp.composeapp.generated.resources.client_onboarding_2_title
import psycmp.composeapp.generated.resources.client_onboarding_2_description
import psycmp.composeapp.generated.resources.client_onboarding_3_title
import psycmp.composeapp.generated.resources.client_onboarding_3_description
import psycmp.composeapp.generated.resources.signup_title
import psycmp.composeapp.generated.resources.name_label
import psycmp.composeapp.generated.resources.name_placeholder
import psycmp.composeapp.generated.resources.phone_label
import psycmp.composeapp.generated.resources.phone_placeholder
import psycmp.composeapp.generated.resources.confirm_password_label
import psycmp.composeapp.generated.resources.terms_conditions_text
import psycmp.composeapp.generated.resources.already_have_account_text
import psycmp.composeapp.generated.resources.signup_error_title
import psycmp.composeapp.generated.resources.name_content_description
import psycmp.composeapp.generated.resources.email_content_description
import psycmp.composeapp.generated.resources.phone_content_description
import psycmp.composeapp.generated.resources.back_button
import psycmp.composeapp.generated.resources.couple_therapy_description
import psycmp.composeapp.generated.resources.couple_therapy_illustration
import psycmp.composeapp.generated.resources.couple_therapy_label
import psycmp.composeapp.generated.resources.questionnaire_title
import psycmp.composeapp.generated.resources.question_counter
import psycmp.composeapp.generated.resources.submit_button
import psycmp.composeapp.generated.resources.placeholder_specify
import psycmp.composeapp.generated.resources.placeholder_select_age
import psycmp.composeapp.generated.resources.dropdown_content_description
import psycmp.composeapp.generated.resources.individual_therapy_description
import psycmp.composeapp.generated.resources.individual_therapy_illustration
import psycmp.composeapp.generated.resources.individual_therapy_label
import psycmp.composeapp.generated.resources.question_gender
import psycmp.composeapp.generated.resources.question_relationship_status
import psycmp.composeapp.generated.resources.question_medications
import psycmp.composeapp.generated.resources.question_age
import psycmp.composeapp.generated.resources.question_therapy_experience
import psycmp.composeapp.generated.resources.question_chronic_pain
import psycmp.composeapp.generated.resources.question_last_therapy_attempt
import psycmp.composeapp.generated.resources.question_thinking_factors
import psycmp.composeapp.generated.resources.option_female
import psycmp.composeapp.generated.resources.option_male
import psycmp.composeapp.generated.resources.option_diverse
import psycmp.composeapp.generated.resources.option_please_specify
import psycmp.composeapp.generated.resources.option_single
import psycmp.composeapp.generated.resources.option_in_relationship
import psycmp.composeapp.generated.resources.option_married
import psycmp.composeapp.generated.resources.option_divorced
import psycmp.composeapp.generated.resources.option_widowed
import psycmp.composeapp.generated.resources.option_complicated
import psycmp.composeapp.generated.resources.option_yes
import psycmp.composeapp.generated.resources.option_no
import psycmp.composeapp.generated.resources.option_24_hours
import psycmp.composeapp.generated.resources.option_week
import psycmp.composeapp.generated.resources.option_month
import psycmp.composeapp.generated.resources.option_never
import psycmp.composeapp.generated.resources.option_feeling_depressed
import psycmp.composeapp.generated.resources.option_anxious_worried
import psycmp.composeapp.generated.resources.option_panic_attacks
import psycmp.composeapp.generated.resources.option_trouble_focusing
import psycmp.composeapp.generated.resources.option_conflict_relationships
import psycmp.composeapp.generated.resources.option_self_discovery
import psycmp.composeapp.generated.resources.option_other
import psycmp.composeapp.generated.resources.therapy_couple
import psycmp.composeapp.generated.resources.therapy_for_individual
import psycmp.composeapp.generated.resources.therapy_for_title

/**
 * Platform-agnostic string helper that provides a unified interface
 * for getting localized strings across all platforms
 */
object PlatformStringHelper {
    
    @Composable
    fun getIntroTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getIntroTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.intro_title)
        }
    }
    
    @Composable
    fun getIntroSubtitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getIntroSubtitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.intro_subtitle)
        }
    }
    
    @Composable
    fun getGetStartedButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getGetStartedButton()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.get_started_button)
        }
    }

    
    @Composable
    fun getRoleSelectionTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getRoleSelectionTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.role_selection_title)
        }
    }
    
    @Composable
    fun getTherapistRoleLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapistRoleLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_role_label)
        }
    }
    
    @Composable
    fun getClientRoleLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getClientRoleLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_role_label)
        }
    }
    
    @Composable
    fun getLanguageSelection(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getLanguageSelection()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.language_selection)
        }
    }
    
    @Composable
    fun getEnglish(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getEnglish()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.english)
        }
    }
    
    @Composable
    fun getGerman(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getGerman()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.german)
        }
    }
    
    // Sign-in Screen
    @Composable
    fun getLoginTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getLoginTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.login_title)
        }
    }
    
    @Composable
    fun getEmailLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getEmailLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.email_label)
        }
    }
    
    @Composable
    fun getEmailPlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getEmailPlaceholder()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.email_placeholder)
        }
    }
    
    @Composable
    fun getPasswordLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getPasswordLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.password_label)
        }
    }
    
    @Composable
    fun getPasswordPlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getPasswordPlaceholder()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.password_placeholder)
        }
    }
    
    @Composable
    fun getLoginButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getLoginButton()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.login_button)
        }
    }
    
    @Composable
    fun getNoAccountText(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getNoAccountText()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.no_account_text)
        }
    }
    
    @Composable
    fun getSignupLink(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getSignupLink()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.signup_link)
        }
    }
    
    @Composable
    fun getLoginErrorTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getLoginErrorTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.login_error_title)
        }
    }
    
    @Composable
    fun getOkButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOkButton()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.ok_button)
        }
    }
    
    @Composable
    fun getShowPassword(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getShowPassword()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.show_password)
        }
    }
    
    @Composable
    fun getHidePassword(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getHidePassword()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.hide_password)
        }
    }
    
    @Composable
    fun getLogoContentDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getLogoContentDescription()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.logo_content_description)
        }
    }
    
    // Onboarding Screen - Therapist
    @Composable
    fun getTherapistOnboarding1Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapistOnboarding1Title()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_1_title)
        }
    }
    
    @Composable
    fun getTherapistOnboarding1Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapistOnboarding1Description()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_1_description)
        }
    }
    
    @Composable
    fun getTherapistOnboarding2Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapistOnboarding2Title()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_2_title)
        }
    }
    
    @Composable
    fun getTherapistOnboarding2Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapistOnboarding2Description()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_2_description)
        }
    }
    
    @Composable
    fun getTherapistOnboarding3Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapistOnboarding3Title()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_3_title)
        }
    }
    
    @Composable
    fun getTherapistOnboarding3Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapistOnboarding3Description()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapist_onboarding_3_description)
        }
    }
    
    // Onboarding Screen - Client
    @Composable
    fun getClientOnboarding1Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getClientOnboarding1Title()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_1_title)
        }
    }
    
    @Composable
    fun getClientOnboarding1Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getClientOnboarding1Description()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_1_description)
        }
    }
    
    @Composable
    fun getClientOnboarding2Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getClientOnboarding2Title()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_2_title)
        }
    }
    
    @Composable
    fun getClientOnboarding2Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getClientOnboarding2Description()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_2_description)
        }
    }
    
    @Composable
    fun getClientOnboarding3Title(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getClientOnboarding3Title()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_3_title)
        }
    }
    
    @Composable
    fun getClientOnboarding3Description(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getClientOnboarding3Description()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.client_onboarding_3_description)
        }
    }
    
    // Sign-up Screen
    @Composable
    fun getSignupTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getSignupTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.signup_title)
        }
    }
    
    @Composable
    fun getNameLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getNameLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.name_label)
        }
    }
    
    @Composable
    fun getNamePlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getNamePlaceholder()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.name_placeholder)
        }
    }
    
    @Composable
    fun getPhoneLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getPhoneLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.phone_label)
        }
    }
    
    @Composable
    fun getPhonePlaceholder(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getPhonePlaceholder()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.phone_placeholder)
        }
    }
    
    @Composable
    fun getConfirmPasswordLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getConfirmPasswordLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.confirm_password_label)
        }
    }
    
    @Composable
    fun getTermsConditionsText(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTermsConditionsText()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.terms_conditions_text)
        }
    }
    
    @Composable
    fun getAlreadyHaveAccountText(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getAlreadyHaveAccountText()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.already_have_account_text)
        }
    }
    
    @Composable
    fun getSignupErrorTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getSignupErrorTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.signup_error_title)
        }
    }
    
    @Composable
    fun getNameContentDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getNameContentDescription()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.name_content_description)
        }
    }
    
    @Composable
    fun getEmailContentDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getEmailContentDescription()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.email_content_description)
        }
    }
    
    @Composable
    fun getPhoneContentDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getPhoneContentDescription()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.phone_content_description)
        }
    }
    
    // Questionnaire UI
    @Composable
    fun getBackButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getBackButton()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.back_button)
        }
    }
    
    @Composable
    fun getQuestionnaireTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionnaireTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.questionnaire_title)
        }
    }
    
    @Composable
    fun getQuestionCounter(current: Int, total: Int): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionCounter(current, total)
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_counter, current, total)
        }
    }

    @Composable
    fun getSubmitButton(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getSubmitButton()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.submit_button)
        }
    }

    @Composable
    fun getPlaceholderSpecify(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getPlaceholderSpecify()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.placeholder_specify)
        }
    }
    
    @Composable
    fun getPlaceholderSelectAge(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getPlaceholderSelectAge()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.placeholder_select_age)
        }
    }
    
    @Composable
    fun getDropdownContentDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getDropdownContentDescription()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.dropdown_content_description)
        }
    }
    
    // Questionnaire Questions
    @Composable
    fun getQuestionGender(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionGender()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_gender)
        }
    }
    
    @Composable
    fun getQuestionRelationshipStatus(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionRelationshipStatus()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_relationship_status)
        }
    }
    
    @Composable
    fun getQuestionMedications(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionMedications()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_medications)
        }
    }
    
    @Composable
    fun getQuestionAge(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionAge()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_age)
        }
    }
    
    @Composable
    fun getQuestionTherapyExperience(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionTherapyExperience()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_therapy_experience)
        }
    }
    
    @Composable
    fun getQuestionChronicPain(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionChronicPain()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_chronic_pain)
        }
    }
    
    @Composable
    fun getQuestionLastTherapyAttempt(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionLastTherapyAttempt()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_last_therapy_attempt)
        }
    }
    
    @Composable
    fun getQuestionThinkingFactors(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getQuestionThinkingFactors()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.question_thinking_factors)
        }
    }
    
    // Questionnaire Options
    @Composable
    fun getOptionFemale(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionFemale()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_female)
        }
    }
    
    @Composable
    fun getOptionMale(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionMale()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_male)
        }
    }
    
    @Composable
    fun getOptionDiverse(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionDiverse()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_diverse)
        }
    }
    
    @Composable
    fun getOptionPleaseSpecify(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionPleaseSpecify()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_please_specify)
        }
    }
    
    @Composable
    fun getOptionSingle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionSingle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_single)
        }
    }
    
    @Composable
    fun getOptionInRelationship(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionInRelationship()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_in_relationship)
        }
    }
    
    @Composable
    fun getOptionMarried(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionMarried()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_married)
        }
    }
    
    @Composable
    fun getOptionDivorced(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionDivorced()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_divorced)
        }
    }
    
    @Composable
    fun getOptionWidowed(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionWidowed()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_widowed)
        }
    }
    
    @Composable
    fun getOptionComplicated(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionComplicated()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_complicated)
        }
    }
    
    @Composable
    fun getOptionYes(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionYes()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_yes)
        }
    }
    
    @Composable
    fun getOptionNo(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionNo()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_no)
        }
    }
    
    @Composable
    fun getOption24Hours(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOption24Hours()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_24_hours)
        }
    }
    
    @Composable
    fun getOptionWeek(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionWeek()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_week)
        }
    }
    
    @Composable
    fun getOptionMonth(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionMonth()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_month)
        }
    }
    
    @Composable
    fun getOptionNever(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionNever()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_never)
        }
    }
    
    @Composable
    fun getOptionFeelingDepressed(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionFeelingDepressed()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_feeling_depressed)
        }
    }
    
    @Composable
    fun getOptionAnxiousWorried(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionAnxiousWorried()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_anxious_worried)
        }
    }
    
    @Composable
    fun getOptionPanicAttacks(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionPanicAttacks()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_panic_attacks)
        }
    }
    
    @Composable
    fun getOptionTroubleFocusing(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionTroubleFocusing()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_trouble_focusing)
        }
    }
    
    @Composable
    fun getOptionConflictRelationships(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionConflictRelationships()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_conflict_relationships)
        }
    }
    
    @Composable
    fun getOptionSelfDiscovery(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionSelfDiscovery()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_self_discovery)
        }
    }
    
    @Composable
    fun getOptionOther(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getOptionOther()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.option_other)
        }
    }
    
    // Therapy For Screen
    @Composable
    fun getTherapyForTitle(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getTherapyForTitle()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.therapy_for_title)
        }
    }
    
    @Composable
    fun getIndividualTherapyLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getIndividualTherapyLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.individual_therapy_label)
        }
    }
    
    @Composable
    fun getIndividualTherapyDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getIndividualTherapyDescription()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.individual_therapy_description)
        }
    }
    
    @Composable
    fun getCoupleTherapyLabel(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getCoupleTherapyLabel()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.couple_therapy_label)
        }
    }
    
    @Composable
    fun getCoupleTherapyDescription(): String {
        return when (getPlatform()) {
            Platform.WEB -> PlatformStringFactory.getCoupleTherapyDescription()
            Platform.ANDROID, Platform.IOS -> stringResource(Res.string.couple_therapy_description)
        }
    }
    
    @Composable
    fun getIndividualTherapyIllustration(): DrawableResource {
        return when (getPlatform()) {
            Platform.WEB -> Res.drawable.therapy_for_individual
            Platform.ANDROID, Platform.IOS -> Res.drawable.therapy_for_individual
        }
    }
    
    @Composable
    fun getCoupleTherapyIllustration(): DrawableResource {
        return when (getPlatform()) {
            Platform.WEB -> Res.drawable.therapy_couple
            Platform.ANDROID, Platform.IOS -> Res.drawable.therapy_couple
        }
    }
}

enum class Platform {
    WEB, ANDROID, IOS
}

expect fun getPlatform(): Platform