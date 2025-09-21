package org.psy.psy.navigation

/**
 * Enum class representing all navigation screens in the application
 * Provides better readability and type safety for navigation routes
 */
enum class NavigationScreen(val route: String) {
    // Authentication Screens
    INTRO("intro"),
    LOGIN("login"),
    SIGNUP("signup"),
    EMAIL_VERIFICATION("email_verification"),
    ROLE_SELECTION("role_selection"),
    
    // Onboarding Screens
    ONBOARDING("onboarding"),
    ONBOARDING_QUESTIONNAIRE("onboarding_questionnaire"),
    
    // Dashboard Screens
    THERAPIST_DASHBOARD("therapist_dashboard"),
    CLIENT_DASHBOARD("client_dashboard"),
    ADMIN_DASHBOARD("admin_dashboard"),
    
    // Profile and Settings
    PROFILE("profile"),
    SETTINGS("settings");
    
    companion object {

        fun getBaseRoute(screen: NavigationScreen): String {
            return screen.route
        }

    }
}