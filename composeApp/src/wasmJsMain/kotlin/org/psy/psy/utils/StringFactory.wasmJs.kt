package org.psy.psy.utils

import org.jetbrains.compose.resources.DrawableResource
import psycmp.composeapp.generated.resources.*

/**
 * Web-specific string factory implementation with hardcoded strings
 * Uses language preference from local storage to return appropriate text
 */
actual object PlatformStringFactory : StringFactory {
    
    private val englishStrings = mapOf(
        // Intro Screen
        "intro_title" to "Your Psyche Companion",
        "intro_subtitle" to "Discover a safe space to talk, heal, and grow.",
        "get_started_button" to "Get Started",
        "language_selection" to "Language Selection",
        "english" to "English",
        "german" to "German",
        
        // Role Selection Screen
        "role_selection_title" to "Choose Your Role",
        "therapist_role_label" to "Therapist",
        "client_role_label" to "Client",
        
        // Therapy For Screen
        "therapy_for_title" to "Who is the Therapy For?",
        "individual_therapy_label" to "Individual",
        "individual_therapy_description" to "For myself & other",
        "couple_therapy_label" to "Couple",
        "couple_therapy_description" to "For me and my partner",
        "individual_therapy_illustration" to "Individual therapy illustration",
        "couple_therapy_illustration" to "Couple therapy illustration",
        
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
        "logo_content_description" to "ThePsy Logo",
        
        // Onboarding Screen - Therapist
        "therapist_onboarding_1_title" to "Stay Connected, Your Way",
        "therapist_onboarding_1_description" to "Chat, voice, or video — choose how you communicate with clients. Seamless, secure, and flexible support at your fingertips.",
        "therapist_onboarding_2_title" to "Set your schedule with Ease",
        "therapist_onboarding_2_description" to "Update your availability effortlessly using our smart calendar. Manage your time the way it works best for you.",
        "therapist_onboarding_3_title" to "Never Miss What Matters",
        "therapist_onboarding_3_description" to "Get gentle reminders for upcoming sessions, reschedules, and important updates — all in real time.",
        
        // Onboarding Screen - Client
        "client_onboarding_1_title" to "Our Vision",
        "client_onboarding_1_description" to "Our vision is to make therapy accessible to as many people as possible during challenging times.",
        "client_onboarding_2_title" to "Your Psyche Companion",
        "client_onboarding_2_description" to "Discover a safe space to talk, heal, and grow. We're here to support your journey—one step at a time.",
        "client_onboarding_3_title" to "Support for your mental health, right at your fingertips",
        "client_onboarding_3_description" to "Choose between video, phone, or chat sessions\nResponse from a therapist within 24 hours\nRisk and emotional check-ins before every session\nSecure and GDPR-compliant\nThree different subscription plans for various clients",
        
        // Sign-up Screen
        "signup_title" to "Sign Up",
        "name_label" to "Name",
        "name_placeholder" to "e.g. John Smith",
        "phone_label" to "Phone number",
        "phone_placeholder" to "+49",
        "confirm_password_label" to "Confirm Password",
        "terms_conditions_text" to "Agree to terms & conditions",
        "already_have_account_text" to "Already have an account? ",
        "signup_error_title" to "Sign Up Error",
        "name_content_description" to "Name",
        "email_content_description" to "Email",
        "phone_content_description" to "Phone",
        
        // Questionnaire UI
        "back_button" to "Back",
        "questionnaire_title" to "Let us find the right therapist for you",
        "question_counter" to "Question %1\$d of %2\$d",
        "placeholder_specify" to "Please specify",
        "placeholder_select_age" to "Select your age",
        "dropdown_content_description" to "Dropdown",
        "submit_button" to "Submit",
        
        // Questionnaire Questions
        "question_gender" to "What is your gender?",
        "question_relationship_status" to "What is your relationship status?",
        "question_medications" to "Are you currently taking any medications?",
        "question_age" to "What is your age?",
        "question_therapy_experience" to "Have you ever been to therapy before?",
        "question_chronic_pain" to "Do you experience chronic pain?",
        "question_last_therapy_attempt" to "When was your last therapy attempt?",
        "question_thinking_factors" to "What factors are making you think about therapy?",
        
        // Questionnaire Options
        "option_female" to "Female",
        "option_male" to "Male",
        "option_diverse" to "Diverse",
        "option_please_specify" to "Please specify",
        "option_single" to "Single",
        "option_in_relationship" to "In a relationship",
        "option_married" to "Married",
        "option_divorced" to "Divorced",
        "option_widowed" to "Widowed",
        "option_complicated" to "It's complicated",
        "option_yes" to "Yes",
        "option_no" to "No",
        "option_24_hours" to "24 hours",
        "option_week" to "A week",
        "option_month" to "A month",
        "option_never" to "Never",
        "option_feeling_depressed" to "Feeling depressed",
        "option_anxious_worried" to "Feeling anxious or worried",
        "option_panic_attacks" to "Panic attacks",
        "option_trouble_focusing" to "Trouble focusing",
        "option_conflict_relationships" to "Conflict in relationships",
        "option_self_discovery" to "Self-discovery",
        "option_other" to "Other"
    )
    
    private val germanStrings = mapOf(
        // Intro Screen
        "intro_title" to "Ihr Psyche-Begleiter",
        "intro_subtitle" to "Entdecken Sie einen sicheren Raum zum Sprechen, Heilen und Wachsen.",
        "get_started_button" to "Loslegen",
        "language_selection" to "Sprachauswahl",
        "english" to "Englisch",
        "german" to "Deutsch",
        
        // Role Selection Screen
        "role_selection_title" to "Wählen Sie Ihre Rolle",
        "therapist_role_label" to "Therapeut",
        "client_role_label" to "Klient",
        
        // Therapy For Screen
        "therapy_for_title" to "Für wen ist die Therapie?",
        "individual_therapy_label" to "Einzelperson",
        "individual_therapy_description" to "Für mich & andere",
        "couple_therapy_label" to "Paar",
        "couple_therapy_description" to "Für mich und meinen Partner",
        "individual_therapy_illustration" to "Einzeltherapie-Illustration",
        "couple_therapy_illustration" to "Paartherapie-Illustration",
        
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
        "logo_content_description" to "ThePsy Logo",
        
        // Onboarding Screen - Therapist
        "therapist_onboarding_1_title" to "Bleiben Sie auf Ihre Weise verbunden",
        "therapist_onboarding_1_description" to "Chat, Sprache oder Video — wählen Sie, wie Sie mit Klienten kommunizieren. Nahtlose, sichere und flexible Unterstützung zur Hand.",
        "therapist_onboarding_2_title" to "Planen Sie Ihren Zeitplan mit Leichtigkeit",
        "therapist_onboarding_2_description" to "Aktualisieren Sie Ihre Verfügbarkeit mühelos mit unserem intelligenten Kalender. Verwalten Sie Ihre Zeit so, wie es für Sie am besten funktioniert.",
        "therapist_onboarding_3_title" to "Verpassen Sie nie, was wichtig ist",
        "therapist_onboarding_3_description" to "Erhalten Sie sanfte Erinnerungen für bevorstehende Sitzungen, Terminverschiebungen und wichtige Updates — alles in Echtzeit.",
        
        // Onboarding Screen - Client
        "client_onboarding_1_title" to "Unsere Vision",
        "client_onboarding_1_description" to "Unsere Vision ist es, Therapie für so viele Menschen wie möglich in schwierigen Zeiten zugänglich zu machen.",
        "client_onboarding_2_title" to "Ihr Psyche-Begleiter",
        "client_onboarding_2_description" to "Entdecken Sie einen sicheren Raum zum Sprechen, Heilen und Wachsen. Wir sind hier, um Ihre Reise zu unterstützen — einen Schritt nach dem anderen.",
        "client_onboarding_3_title" to "Unterstützung für Ihre psychische Gesundheit, direkt zur Hand",
        "client_onboarding_3_description" to "Wählen Sie zwischen Video-, Telefon- oder Chat-Sitzungen\nAntwort von einem Therapeuten innerhalb von 24 Stunden\nRisiko- und emotionale Check-ins vor jeder Sitzung\nSicher und DSGVO-konform\nDrei verschiedene Abonnement-Pläne für verschiedene Klienten",
        
        // Sign-up Screen
        "signup_title" to "Registrieren",
        "name_label" to "Name",
        "name_placeholder" to "z.B. Max Mustermann",
        "phone_label" to "Telefonnummer",
        "phone_placeholder" to "+49",
        "confirm_password_label" to "Passwort bestätigen",
        "terms_conditions_text" to "Allgemeinen Geschäftsbedingungen zustimmen",
        "already_have_account_text" to "Bereits ein Konto? ",
        "signup_error_title" to "Registrierungsfehler",
        "name_content_description" to "Name",
        "email_content_description" to "E-Mail",
        "phone_content_description" to "Telefon",
        
        // Questionnaire UI
        "back_button" to "Zurück",
        "questionnaire_title" to "Lassen Sie uns den richtigen Therapeuten für Sie finden",
        "question_counter" to "Frage %1\$d von %2\$d",
        "placeholder_specify" to "Bitte angeben",
        "placeholder_select_age" to "Wählen Sie Ihr Alter",
        "dropdown_content_description" to "Dropdown",
        "submit_button" to "Absenden",
        
        // Questionnaire Questions
        "question_gender" to "Welches Geschlecht haben Sie?",
        "question_relationship_status" to "Wie ist Ihr Beziehungsstatus?",
        "question_medications" to "Nehmen Sie derzeit Medikamente ein?",
        "question_age" to "Wie alt sind Sie?",
        "question_therapy_experience" to "Waren Sie schon einmal in Therapie?",
        "question_chronic_pain" to "Leiden Sie unter chronischen Schmerzen?",
        "question_last_therapy_attempt" to "Wann war Ihr letzter Therapieversuch?",
        "question_thinking_factors" to "Welche Faktoren bringen Sie dazu, über eine Therapie nachzudenken?",
        
        // Questionnaire Options
        "option_female" to "Weiblich",
        "option_male" to "Männlich",
        "option_diverse" to "Divers",
        "option_please_specify" to "Bitte angeben",
        "option_single" to "Single",
        "option_in_relationship" to "In einer Beziehung",
        "option_married" to "Verheiratet",
        "option_divorced" to "Geschieden",
        "option_widowed" to "Verwitwet",
        "option_complicated" to "Es ist kompliziert",
        "option_yes" to "Ja",
        "option_no" to "Nein",
        "option_24_hours" to "24 Stunden",
        "option_week" to "Eine Woche",
        "option_month" to "Ein Monat",
        "option_never" to "Nie",
        "option_feeling_depressed" to "Sich deprimiert fühlen",
        "option_anxious_worried" to "Sich ängstlich oder besorgt fühlen",
        "option_panic_attacks" to "Panikattacken",
        "option_trouble_focusing" to "Konzentrationsschwierigkeiten",
        "option_conflict_relationships" to "Konflikte in Beziehungen",
        "option_self_discovery" to "Selbstfindung",
        "option_other" to "Andere"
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
    
    // Therapy For Screen
    override fun getTherapyForTitle(): String = getString("therapy_for_title")
    override fun getIndividualTherapyLabel(): String = getString("individual_therapy_label")
    override fun getIndividualTherapyDescription(): String = getString("individual_therapy_description")
    override fun getCoupleTherapyLabel(): String = getString("couple_therapy_label")
    override fun getCoupleTherapyDescription(): String = getString("couple_therapy_description")
    override fun getIndividualTherapyIllustration(): DrawableResource = Res.drawable.therapy_for_individual
    override fun getCoupleTherapyIllustration(): DrawableResource = Res.drawable.therapy_couple
    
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
    
    // Onboarding Screen - Therapist
    override fun getTherapistOnboarding1Title(): String = getString("therapist_onboarding_1_title")
    override fun getTherapistOnboarding1Description(): String = getString("therapist_onboarding_1_description")
    override fun getTherapistOnboarding2Title(): String = getString("therapist_onboarding_2_title")
    override fun getTherapistOnboarding2Description(): String = getString("therapist_onboarding_2_description")
    override fun getTherapistOnboarding3Title(): String = getString("therapist_onboarding_3_title")
    override fun getTherapistOnboarding3Description(): String = getString("therapist_onboarding_3_description")
    
    // Onboarding Screen - Client
    override fun getClientOnboarding1Title(): String = getString("client_onboarding_1_title")
    override fun getClientOnboarding1Description(): String = getString("client_onboarding_1_description")
    override fun getClientOnboarding2Title(): String = getString("client_onboarding_2_title")
    override fun getClientOnboarding2Description(): String = getString("client_onboarding_2_description")
    override fun getClientOnboarding3Title(): String = getString("client_onboarding_3_title")
    override fun getClientOnboarding3Description(): String = getString("client_onboarding_3_description")
    
    // Sign-up Screen
    override fun getSignupTitle(): String = getString("signup_title")
    override fun getNameLabel(): String = getString("name_label")
    override fun getNamePlaceholder(): String = getString("name_placeholder")
    override fun getPhoneLabel(): String = getString("phone_label")
    override fun getPhonePlaceholder(): String = getString("phone_placeholder")
    override fun getConfirmPasswordLabel(): String = getString("confirm_password_label")
    override fun getTermsConditionsText(): String = getString("terms_conditions_text")
    override fun getAlreadyHaveAccountText(): String = getString("already_have_account_text")
    override fun getSignupErrorTitle(): String = getString("signup_error_title")
    override fun getNameContentDescription(): String = getString("name_content_description")
    override fun getEmailContentDescription(): String = getString("email_content_description")
    override fun getPhoneContentDescription(): String = getString("phone_content_description")
    
    // Questionnaire UI
    override fun getBackButton(): String = getString("back_button")
    override fun getQuestionnaireTitle(): String = getString("questionnaire_title")
    override fun getQuestionCounter(current: Int, total: Int): String = getString("question_counter").replace("%1\$d", current.toString()).replace("%2\$d", total.toString())
    override fun getPlaceholderSpecify(): String = getString("placeholder_specify")
    override fun getPlaceholderSelectAge(): String = getString("placeholder_select_age")
    override fun getDropdownContentDescription(): String = getString("dropdown_content_description")
    override fun getSubmitButton(): String = getString("submit_button")
    
    // Questionnaire Questions
    override fun getQuestionGender(): String = getString("question_gender")
    override fun getQuestionRelationshipStatus(): String = getString("question_relationship_status")
    override fun getQuestionMedications(): String = getString("question_medications")
    override fun getQuestionAge(): String = getString("question_age")
    override fun getQuestionTherapyExperience(): String = getString("question_therapy_experience")
    override fun getQuestionChronicPain(): String = getString("question_chronic_pain")
    override fun getQuestionLastTherapyAttempt(): String = getString("question_last_therapy_attempt")
    override fun getQuestionThinkingFactors(): String = getString("question_thinking_factors")
    
    // Questionnaire Options
    override fun getOptionFemale(): String = getString("option_female")
    override fun getOptionMale(): String = getString("option_male")
    override fun getOptionDiverse(): String = getString("option_diverse")
    override fun getOptionPleaseSpecify(): String = getString("option_please_specify")
    override fun getOptionSingle(): String = getString("option_single")
    override fun getOptionInRelationship(): String = getString("option_in_relationship")
    override fun getOptionMarried(): String = getString("option_married")
    override fun getOptionDivorced(): String = getString("option_divorced")
    override fun getOptionWidowed(): String = getString("option_widowed")
    override fun getOptionComplicated(): String = getString("option_complicated")
    override fun getOptionYes(): String = getString("option_yes")
    override fun getOptionNo(): String = getString("option_no")
    override fun getOption24Hours(): String = getString("option_24_hours")
    override fun getOptionWeek(): String = getString("option_week")
    override fun getOptionMonth(): String = getString("option_month")
    override fun getOptionNever(): String = getString("option_never")
    override fun getOptionFeelingDepressed(): String = getString("option_feeling_depressed")
    override fun getOptionAnxiousWorried(): String = getString("option_anxious_worried")
    override fun getOptionPanicAttacks(): String = getString("option_panic_attacks")
    override fun getOptionTroubleFocusing(): String = getString("option_trouble_focusing")
    override fun getOptionConflictRelationships(): String = getString("option_conflict_relationships")
    override fun getOptionSelfDiscovery(): String = getString("option_self_discovery")
    override fun getOptionOther(): String = getString("option_other")
}