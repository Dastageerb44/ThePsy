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
}

enum class Platform {
    WEB, ANDROID, IOS
}

expect fun getPlatform(): Platform