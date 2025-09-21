package org.psy.psy.navigation

/**
 * Enum class representing all navigation screens in the application
 * Provides better readability and type safety for navigation routes
 */
enum class NavigationScreen(val route: String) {
    // Authentication Screens

    ROLE_SELECTION("role_selection"),

    INTRO("intro"),

    GET_TO_KNOW_SCREEN("get_to_know_screen"),

    THERAPY_FOR("therapy_for"),
    LOGIN("login"),
    SIGNUP("signup"),
    EMAIL_VERIFICATION("email_verification"),
    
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
        /**
         * Creates a route with parameters for screens that require them
         */
        fun createRouteWithParams(screen: NavigationScreen, vararg params: String): String {
            return when (screen) {
                LOGIN -> "${screen.route}/${params.getOrNull(0) ?: ""}"
                SIGNUP -> "${screen.route}/${params.getOrNull(0) ?: ""}"
                EMAIL_VERIFICATION -> "${screen.route}/${params.getOrNull(0) ?: ""}/${params.getOrNull(1) ?: ""}"
                else -> screen.route
            }
        }
        
        /**
         * Gets the base route without parameters
         */
        fun getBaseRoute(screen: NavigationScreen): String {
            return screen.route
        }
        
        /**
         * Creates parameterized route patterns for navigation graph
         */
        fun createRoutePattern(screen: NavigationScreen): String {
            return when (screen) {
                LOGIN -> "${screen.route}/{role}"
                SIGNUP -> "${screen.route}/{role}"
                EMAIL_VERIFICATION -> "${screen.route}/{email}/{role}"
                else -> screen.route
            }
        }
    }
}