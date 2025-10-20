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
    
    // Onboarding Screens
    ONBOARDING("onboarding"),
    ONBOARDING_QUESTIONNAIRE("onboarding_questionnaire"),
    
    // Dashboard Screens (Main entry points for each role)
    THERAPIST_HOME_SCREEN("therapist_home_screen"),
    ADMIN_DASHBOARD("admin_dashboard"),
    
    // Patient Bottom Navigation Routes
    PATIENT_HOME("patient_home"),
    PATIENT_CALENDAR("patient_calendar"),
    CONSULTATION_ROOM("consultation_room"),

    PATIENT_MOOD_TRACKER("patient_mood_tracker"),
    PATIENT_JOURNAL_TRACKER("patient_journal_tracker"),
    
    // Matching Route
    THERAPIST_MATCHING("therapist_matching"),
    
    // Therapist Bottom Navigation Routes
    THERAPIST_SESSIONS("therapist_sessions"),
    THERAPIST_CHATS("therapist_chats"),

    
    // Admin Bottom Navigation Routes
    ADMIN_USERS("admin_users"),
    ADMIN_ANALYTICS("admin_analytics"),
    ADMIN_SETTINGS("admin_settings"),
    
    // Profile and Settings
    PROFILE("profile"),
    SETTINGS("settings"),

    PHQ_SCREEN("phq_screen"),

    THERAPIST_APPLICATION("therapist_application"),

    COMPLETE_THERAPIST_PROFILE("complete_therapist_profile"),

    NOTIFICATION("notification"),

    SELF_CARE_ASSESSMENT("self_care_assessment"),

    TERMS_AND_CONDITIONS("terms_and_conditions"),

    PRIVACY_POLICY("privacy_policy"),
    COUNTRY_SELECTION("country_selection")

}