package org.psy.psy.utils

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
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
}

enum class Platform {
    WEB, ANDROID, IOS
}

expect fun getPlatform(): Platform