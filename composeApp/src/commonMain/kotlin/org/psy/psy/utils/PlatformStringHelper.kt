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
}

enum class Platform {
    WEB, ANDROID, IOS
}

expect fun getPlatform(): Platform