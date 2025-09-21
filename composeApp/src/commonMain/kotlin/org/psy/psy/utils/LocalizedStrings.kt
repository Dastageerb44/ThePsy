package org.psy.psy.utils

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import psycmp.composeapp.generated.resources.*

@Composable
fun localizedString(stringResource: StringResource): String {
    // According to JetBrains documentation, stringResource() automatically 
    // retrieves the correct text based on the user's current locale
    return stringResource(stringResource)
}

object LocalizedStrings {
    // Intro Screen
    val introTitle = Res.string.intro_title
    val introSubtitle = Res.string.intro_subtitle
    val getStartedButton = Res.string.get_started_button
    val languageSelection = Res.string.language_selection
    val english = Res.string.english
    val german = Res.string.german
    
    // Role Selection Screen
    val roleSelectionTitle = Res.string.role_selection_title
    val therapistRoleLabel = Res.string.therapist_role_label
    val clientRoleLabel = Res.string.client_role_label
    
    // Content Descriptions
    val logoDescription = Res.string.logo_description
    val introIllustrationDescription = Res.string.intro_illustration_description
    val chooseScreenTopIllustration = Res.string.choose_screen_top_illustration
    val appLogoDescription = Res.string.app_logo_description
    val therapistIllustration = Res.string.therapist_illustration
    val clientIllustration = Res.string.client_illustration
}