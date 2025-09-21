package org.psy.psy.utils

/**
 * Web-specific string factory implementation with hardcoded strings
 * Uses language preference from local storage to return appropriate text
 */
actual object PlatformStringFactory : StringFactory {
    
    private val englishStrings = mapOf(
        // Intro Screen
        "intro_title" to "Welcome to PsyCMp",
        "intro_subtitle" to "Your mental health companion",
        "get_started_button" to "Get Started",
        "language_selection" to "Language Selection",
        "english" to "English",
        "german" to "German",
        
        // Role Selection Screen
        "role_selection_title" to "Choose Your Role",
        "therapist_role_label" to "Therapist",
        "client_role_label" to "Client",
        
        // Content Descriptions
        "logo_description" to "PsyCMp Logo",
        "intro_illustration_description" to "Welcome illustration",
        "choose_screen_top_illustration" to "Choose screen top illustration",
        "app_logo_description" to "App logo",
        "therapist_illustration" to "Therapist illustration",
        "client_illustration" to "Client illustration",
        
        // Sign-in Screen
        "login_title" to "Log in",
        "email_label" to "Email",
        "email_placeholder" to "example@gmail.com",
        "password_label" to "Password",
        "password_placeholder" to "••••••••••",
        "login_button" to "Log in",
        "no_account_text" to "Don't have an account? ",
        "signup_link" to "Sign up",
        "login_error_title" to "Login Error",
        "ok_button" to "OK",
        "show_password" to "Show password",
        "hide_password" to "Hide password",
        "logo_content_description" to "PsyCMp Logo"
    )
    
    private val germanStrings = mapOf(
        // Intro Screen
        "intro_title" to "Willkommen bei PsyCMp",
        "intro_subtitle" to "Ihr Begleiter für psychische Gesundheit",
        "get_started_button" to "Loslegen",
        "language_selection" to "Sprachauswahl",
        "english" to "Englisch",
        "german" to "Deutsch",
        
        // Role Selection Screen
        "role_selection_title" to "Wählen Sie Ihre Rolle",
        "therapist_role_label" to "Therapeut",
        "client_role_label" to "Klient",
        
        // Content Descriptions
        "logo_description" to "PsyCMp Logo",
        "intro_illustration_description" to "Willkommens-Illustration",
        "choose_screen_top_illustration" to "Bildschirm-Illustration oben auswählen",
        "app_logo_description" to "App-Logo",
        "therapist_illustration" to "Therapeuten-Illustration",
        "client_illustration" to "Klienten-Illustration",
        
        // Sign-in Screen
        "login_title" to "Anmelden",
        "email_label" to "E-Mail",
        "email_placeholder" to "beispiel@gmail.com",
        "password_label" to "Passwort",
        "password_placeholder" to "••••••••••",
        "login_button" to "Anmelden",
        "no_account_text" to "Noch kein Konto? ",
        "signup_link" to "Registrieren",
        "login_error_title" to "Anmeldefehler",
        "ok_button" to "OK",
        "show_password" to "Passwort anzeigen",
        "hide_password" to "Passwort verbergen",
        "logo_content_description" to "PsyCMp Logo"
    )
    
    private fun getCurrentLanguage(): String {
        return LanguagePreferences.getLanguage() ?: "en"
    }
    
    private fun getString(key: String): String {
        val currentLang = getCurrentLanguage()
        return when (currentLang) {
            "de" -> germanStrings[key] ?: englishStrings[key] ?: key
            else -> englishStrings[key] ?: key
        }
    }
    
    // Intro Screen
    override fun getIntroTitle(): String = getString("intro_title")
    override fun getIntroSubtitle(): String = getString("intro_subtitle")
    override fun getGetStartedButton(): String = getString("get_started_button")
    override fun getLanguageSelection(): String = getString("language_selection")
    override fun getEnglish(): String = getString("english")
    override fun getGerman(): String = getString("german")
    
    // Role Selection Screen
    override fun getRoleSelectionTitle(): String = getString("role_selection_title")
    override fun getTherapistRoleLabel(): String = getString("therapist_role_label")
    override fun getClientRoleLabel(): String = getString("client_role_label")
    
    // Content Descriptions
    override fun getLogoDescription(): String = getString("logo_description")
    override fun getIntroIllustrationDescription(): String = getString("intro_illustration_description")
    override fun getChooseScreenTopIllustration(): String = getString("choose_screen_top_illustration")
    override fun getAppLogoDescription(): String = getString("app_logo_description")
    override fun getTherapistIllustration(): String = getString("therapist_illustration")
    override fun getClientIllustration(): String = getString("client_illustration")
    
    // Sign-in Screen
    override fun getLoginTitle(): String = getString("login_title")
    override fun getEmailLabel(): String = getString("email_label")
    override fun getEmailPlaceholder(): String = getString("email_placeholder")
    override fun getPasswordLabel(): String = getString("password_label")
    override fun getPasswordPlaceholder(): String = getString("password_placeholder")
    override fun getLoginButton(): String = getString("login_button")
    override fun getNoAccountText(): String = getString("no_account_text")
    override fun getSignupLink(): String = getString("signup_link")
    override fun getLoginErrorTitle(): String = getString("login_error_title")
    override fun getOkButton(): String = getString("ok_button")
    override fun getShowPassword(): String = getString("show_password")
    override fun getHidePassword(): String = getString("hide_password")
    override fun getLogoContentDescription(): String = getString("logo_content_description")
}