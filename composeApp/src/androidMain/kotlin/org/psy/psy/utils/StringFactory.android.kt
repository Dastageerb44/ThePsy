package org.psy.psy.utils

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import psycmp.composeapp.generated.resources.*

/**
 * Android-specific string factory implementation using Compose resources
 * This maintains the existing localization system for Android
 */
actual object PlatformStringFactory : StringFactory {
    
    // Note: These methods cannot be @Composable in the interface, so we'll need a different approach
    // For Android, we'll use the existing localizedString function approach
    
    // Intro Screen
    override fun getIntroTitle(): String = "Welcome to PsyCMp" // Fallback, should use localizedString in composables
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
    override fun getLogoContentDescription(): String = "PsyCMp Logo"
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