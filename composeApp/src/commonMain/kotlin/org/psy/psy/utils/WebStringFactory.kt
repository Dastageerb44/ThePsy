package org.psy.psy.utils

import org.jetbrains.compose.resources.StringResource
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.already_have_account_text
import psycmp.composeapp.generated.resources.app_description
import psycmp.composeapp.generated.resources.app_logo_description
import psycmp.composeapp.generated.resources.app_name
import psycmp.composeapp.generated.resources.back_button
import psycmp.composeapp.generated.resources.choose_screen_top_illustration
import psycmp.composeapp.generated.resources.client_illustration
import psycmp.composeapp.generated.resources.client_onboarding_1_description
import psycmp.composeapp.generated.resources.client_onboarding_1_title
import psycmp.composeapp.generated.resources.client_onboarding_2_description
import psycmp.composeapp.generated.resources.client_onboarding_2_title
import psycmp.composeapp.generated.resources.client_onboarding_3_description
import psycmp.composeapp.generated.resources.client_onboarding_3_title
import psycmp.composeapp.generated.resources.client_role_label
import psycmp.composeapp.generated.resources.complete_button
import psycmp.composeapp.generated.resources.completion_message
import psycmp.composeapp.generated.resources.completion_title
import psycmp.composeapp.generated.resources.confirm_password_label
import psycmp.composeapp.generated.resources.couple_therapy_label
import psycmp.composeapp.generated.resources.couple_therapy_subheading
import psycmp.composeapp.generated.resources.dropdown_content_description
import psycmp.composeapp.generated.resources.email_content_description
import psycmp.composeapp.generated.resources.email_label
import psycmp.composeapp.generated.resources.email_placeholder
import psycmp.composeapp.generated.resources.english
import psycmp.composeapp.generated.resources.gender_female
import psycmp.composeapp.generated.resources.gender_label
import psycmp.composeapp.generated.resources.gender_male
import psycmp.composeapp.generated.resources.gender_other
import psycmp.composeapp.generated.resources.gender_other_placeholder
import psycmp.composeapp.generated.resources.gender_other_specify
import psycmp.composeapp.generated.resources.german
import psycmp.composeapp.generated.resources.get_started_button
import psycmp.composeapp.generated.resources.get_started_questionnaire
import psycmp.composeapp.generated.resources.get_to_know_description
import psycmp.composeapp.generated.resources.get_to_know_title
import psycmp.composeapp.generated.resources.hide_password
import psycmp.composeapp.generated.resources.individual_therapy_label
import psycmp.composeapp.generated.resources.individual_therapy_subheading
import psycmp.composeapp.generated.resources.intro_illustration_description
import psycmp.composeapp.generated.resources.intro_subtitle
import psycmp.composeapp.generated.resources.intro_title
import psycmp.composeapp.generated.resources.language_selection
import psycmp.composeapp.generated.resources.lets_begin_button
import psycmp.composeapp.generated.resources.login_button
import psycmp.composeapp.generated.resources.login_error_title
import psycmp.composeapp.generated.resources.login_title
import psycmp.composeapp.generated.resources.logo_content_description
import psycmp.composeapp.generated.resources.logo_description
import psycmp.composeapp.generated.resources.name_content_description
import psycmp.composeapp.generated.resources.name_label
import psycmp.composeapp.generated.resources.name_placeholder
import psycmp.composeapp.generated.resources.next_button
import psycmp.composeapp.generated.resources.no_account_text
import psycmp.composeapp.generated.resources.ok_button
import psycmp.composeapp.generated.resources.option_24_hours
import psycmp.composeapp.generated.resources.option_anxious_worried
import psycmp.composeapp.generated.resources.option_complicated
import psycmp.composeapp.generated.resources.option_conflict_relationships
import psycmp.composeapp.generated.resources.option_diverse
import psycmp.composeapp.generated.resources.option_divorced
import psycmp.composeapp.generated.resources.option_feeling_depressed
import psycmp.composeapp.generated.resources.option_female
import psycmp.composeapp.generated.resources.option_in_relationship
import psycmp.composeapp.generated.resources.option_male
import psycmp.composeapp.generated.resources.option_married
import psycmp.composeapp.generated.resources.option_month
import psycmp.composeapp.generated.resources.option_never
import psycmp.composeapp.generated.resources.option_no
import psycmp.composeapp.generated.resources.option_other
import psycmp.composeapp.generated.resources.option_panic_attacks
import psycmp.composeapp.generated.resources.option_please_specify
import psycmp.composeapp.generated.resources.option_self_discovery
import psycmp.composeapp.generated.resources.option_single
import psycmp.composeapp.generated.resources.option_trouble_focusing
import psycmp.composeapp.generated.resources.option_week
import psycmp.composeapp.generated.resources.option_widowed
import psycmp.composeapp.generated.resources.option_yes
import psycmp.composeapp.generated.resources.password_label
import psycmp.composeapp.generated.resources.password_placeholder
import psycmp.composeapp.generated.resources.phone_content_description
import psycmp.composeapp.generated.resources.phone_label
import psycmp.composeapp.generated.resources.question_age
import psycmp.composeapp.generated.resources.question_chronic_pain
import psycmp.composeapp.generated.resources.question_gender
import psycmp.composeapp.generated.resources.question_last_therapy_attempt
import psycmp.composeapp.generated.resources.question_medications
import psycmp.composeapp.generated.resources.question_relationship_status
import psycmp.composeapp.generated.resources.question_self_harm_thoughts
import psycmp.composeapp.generated.resources.question_therapy_experience
import psycmp.composeapp.generated.resources.question_thinking_factors
import psycmp.composeapp.generated.resources.questionnaire_title
import psycmp.composeapp.generated.resources.role_selection_title
import psycmp.composeapp.generated.resources.show_password
import psycmp.composeapp.generated.resources.signup_error_title
import psycmp.composeapp.generated.resources.signup_link
import psycmp.composeapp.generated.resources.signup_title
import psycmp.composeapp.generated.resources.submit_button
import psycmp.composeapp.generated.resources.terms_conditions_text
import psycmp.composeapp.generated.resources.therapist_illustration
import psycmp.composeapp.generated.resources.therapist_onboarding_1_description
import psycmp.composeapp.generated.resources.therapist_onboarding_1_title
import psycmp.composeapp.generated.resources.therapist_onboarding_2_description
import psycmp.composeapp.generated.resources.therapist_onboarding_2_title
import psycmp.composeapp.generated.resources.therapist_onboarding_3_description
import psycmp.composeapp.generated.resources.therapist_onboarding_3_title
import psycmp.composeapp.generated.resources.therapist_role_label
import psycmp.composeapp.generated.resources.therapy_for_title

/**
 * Web-specific string factory implementation with translations
 * Provides localized strings based on current language preference
 */
object WebStringFactory {
    
    private val englishStrings = mapOf(
        // Intro Screen
        Res.string.intro_title to "Your Psyche Companion",
        Res.string.intro_subtitle to "Discover a safe space to talk, heal, and grow.",
        Res.string.get_started_button to "Get Started",
        Res.string.language_selection to "Language Selection",
        Res.string.english to "English",
        Res.string.german to "German",
        
        // Role Selection Screen
        Res.string.role_selection_title to "Choose Your Role",
        Res.string.therapist_role_label to "Therapist",
        Res.string.client_role_label to "Client",
        
        // Therapy For Screen
        Res.string.therapy_for_title to "Who is the Therapy For?",
        Res.string.individual_therapy_label to "Individual Therapy",
        Res.string.couple_therapy_label to "Couple Therapy",
        Res.string.individual_therapy_subheading to "For myself & other",
        Res.string.couple_therapy_subheading to "For me and my partner",
        
        // Get To Know Screen
        Res.string.get_to_know_title to "Let's Get to Know You",
        Res.string.get_to_know_description to "We'll ask you a few quick questions to understand you better. Your answers will help us personalize the therapist.",
        Res.string.lets_begin_button to "Let's Begin",
        
        // Onboarding Screen - Client
        Res.string.client_onboarding_1_title to "Our Vision",
        Res.string.client_onboarding_1_description to "Our vision is to make therapy accessible to as many people as possible during challenging times.",
        Res.string.client_onboarding_2_title to "Your Psyche Companion",
        Res.string.client_onboarding_2_description to "Discover a safe space to talk, heal, and grow. We're here to support your journey—one step at a time.",
        Res.string.client_onboarding_3_title to "Support for your mental health, right at your fingertips",
        Res.string.client_onboarding_3_description to "Choose between video, phone, or chat sessions\nResponse from a therapist within 24 hours\nRisk and emotional check-ins before every session\nSecure and GDPR-compliant\nThree different subscription plans for various clients.",
        
        // Onboarding Screen - Therapist
        Res.string.therapist_onboarding_1_title to "Stay Connected, Your Way",
        Res.string.therapist_onboarding_1_description to "Chat, voice, or video — choose how you communicate with clients. Seamless, secure, and flexible support at your fingertips.",
        Res.string.therapist_onboarding_2_title to "Your convenience matters",
        Res.string.therapist_onboarding_2_description to "Update your availability effortlessly using our smart calendar. Manage your time the way it works best for you.",
        Res.string.therapist_onboarding_3_title to "Never miss what matters",
        Res.string.therapist_onboarding_3_description to "Get gentle reminders for upcoming sessions, reschedules, and important updates — all in real time.",
        
        // Content Descriptions
        Res.string.logo_description to "PsyCMp Logo",
        Res.string.intro_illustration_description to "Welcome illustration",
        Res.string.choose_screen_top_illustration to "Choose screen top illustration",
        Res.string.app_logo_description to "App logo",
        Res.string.therapist_illustration to "Therapist illustration",
        Res.string.client_illustration to "Client illustration",
        
        // Sign-in Screen
        Res.string.login_title to "Log in",
        Res.string.email_label to "Email",
        Res.string.email_placeholder to "example@gmail.com",
        Res.string.password_label to "Password",
        Res.string.password_placeholder to "••••••••••",
        Res.string.login_button to "Log in",
        Res.string.no_account_text to "Don't have an account? ",
        Res.string.signup_link to "Sign up",
        Res.string.login_error_title to "Login Error",
        Res.string.ok_button to "OK",
        Res.string.show_password to "Show password",
        Res.string.hide_password to "Hide password",
        Res.string.logo_content_description to "ThePsy Logo",
        
        // Sign-up Screen
        Res.string.name_label to "Name",
        Res.string.name_placeholder to "e.g. John Smith",
        Res.string.name_content_description to "Name",
        Res.string.email_content_description to "Email",
        Res.string.phone_label to "Phone number",
        Res.string.phone_content_description to "Phone",
        Res.string.gender_label to "Gender",
        Res.string.gender_male to "Male",
        Res.string.gender_female to "Female",
        Res.string.gender_other to "Other",
        Res.string.gender_other_specify to "Please specify",
        Res.string.gender_other_placeholder to "Please specify your gender",
        Res.string.confirm_password_label to "Confirm Password",
        Res.string.signup_title to "Sign up",
        Res.string.signup_error_title to "Signup Error",
        Res.string.already_have_account_text to "Already have an account? ",
        Res.string.terms_conditions_text to "By signing up, you agree to our Terms and Conditions",
        

        // App Information
        Res.string.app_name to "PsyCMp",
        Res.string.app_description to "Mental Health Appointment Booking",
        
        // Questionnaire Screen
        Res.string.questionnaire_title to "Let us find the right therapist for you",
        Res.string.back_button to "Back",
        Res.string.submit_button to "Submit",
        Res.string.next_button to "Next",
        Res.string.complete_button to "Complete",
        Res.string.completion_title to "Thank you!",
        Res.string.completion_message to "Your responses have been recorded. We'll use this information to match you with the right therapist.",
        Res.string.get_started_questionnaire to "Get Started",
        Res.string.dropdown_content_description to "Dropdown",
        
        // Questionnaire Questions
        Res.string.question_gender to "Which gender do you identify with?",
        Res.string.question_relationship_status to "What is your relationship status?",
        Res.string.question_medications to "Do you take any medications?",
        Res.string.question_age to "How old are you?",
        Res.string.question_therapy_experience to "Have you ever taken therapy before?",
        Res.string.question_chronic_pain to "Do you experience chronic pain?",
        Res.string.question_self_harm_thoughts to "Do you have thoughts of wanting to harm yourself?",
        Res.string.question_last_therapy_attempt to "When was the last time you attempted to harm yourself?",
        Res.string.question_thinking_factors to "What prompted you to think about therapy?",
        
        // Questionnaire Options
        Res.string.option_female to "Female",
        Res.string.option_male to "Male",
        Res.string.option_diverse to "Diverse",
        Res.string.option_please_specify to "Please Specify",
        Res.string.option_single to "Single",
        Res.string.option_in_relationship to "In a relationship",
        Res.string.option_married to "Married",
        Res.string.option_divorced to "Divorced",
        Res.string.option_widowed to "Widowed",
        Res.string.option_complicated to "It's Complicated",
        Res.string.option_yes to "Yes",
        Res.string.option_no to "No",
        Res.string.option_24_hours to "Less than 24 hours",
        Res.string.option_week to "A week ago",
        Res.string.option_month to "One month ago",
        Res.string.option_never to "Never",
        Res.string.option_feeling_depressed to "I have been feeling depressed for long",
        Res.string.option_anxious_worried to "I feel very anxious and worried",
        Res.string.option_panic_attacks to "I feel facing panic attacks",
        Res.string.option_trouble_focusing to "I'm having trouble focusing and making decisions",
        Res.string.option_conflict_relationships to "Conflict with partner/spouse",
        Res.string.option_self_discovery to "Self discovery or self improvement",
        Res.string.option_other to "Other"
    )
    
    /**
     * German translations map
     * Maps StringResource to their German translations
     */
    private val germanStrings = mapOf(
        // Intro Screen
        Res.string.intro_title to "Ihr Psyche-Begleiter",
        Res.string.intro_subtitle to "Entdecken Sie einen sicheren Raum zum Sprechen, Heilen und Wachsen.",
        Res.string.get_started_button to "Loslegen",
        Res.string.language_selection to "Sprache",
        Res.string.english to "English",
        Res.string.german to "Deutsch",
        
        // Role Selection Screen
        Res.string.role_selection_title to "Wählen Sie Ihre Rolle",
        Res.string.therapist_role_label to "Therapeut",
        Res.string.client_role_label to "Patient",
        
        // Therapy For Screen
        Res.string.therapy_for_title to "Therapie für",
        Res.string.individual_therapy_label to "Einzeltherapie",
        Res.string.couple_therapy_label to "Paartherapie",
        Res.string.individual_therapy_subheading to "Für mich & andere",
        Res.string.couple_therapy_subheading to "Für mich und meinen Partner",
        
        // Get To Know Screen
        Res.string.get_to_know_title to "Lernen wir uns kennen",
        Res.string.get_to_know_description to "Wir stellen Ihnen ein paar schnelle Fragen, um Sie besser zu verstehen. Ihre Antworten helfen uns, den Therapeuten zu personalisieren.",
        Res.string.lets_begin_button to "Los geht's",
        
        // Onboarding Screen - Client
        Res.string.client_onboarding_1_title to "Unsere Vision",
        Res.string.client_onboarding_1_description to "Unsere Vision ist es, Therapie für so viele Menschen wie möglich in schwierigen Zeiten zugänglich zu machen.",
        Res.string.client_onboarding_2_title to "Ihr Psyche-Begleiter",
        Res.string.client_onboarding_2_description to "Entdecken Sie einen sicheren Raum zum Sprechen, Heilen und Wachsen. Wir sind hier, um Ihre Reise zu unterstützen — einen Schritt nach dem anderen.",
        Res.string.client_onboarding_3_title to "Unterstützung für Ihre psychische Gesundheit, direkt zur Hand",
        Res.string.client_onboarding_3_description to "Wählen Sie zwischen Video-, Telefon- oder Chat-Sitzungen\nAntwort von einem Therapeuten innerhalb von 24 Stunden\nRisiko- und emotionale Check-ins vor jeder Sitzung\nSicher und DSGVO-konform\nDrei verschiedene Abonnement-Pläne für verschiedene Klienten.",
        
        // Onboarding Screen - Therapist
        Res.string.therapist_onboarding_1_title to "Bleiben Sie auf Ihre Weise verbunden",
        Res.string.therapist_onboarding_1_description to "Chat, Sprache oder Video — wählen Sie, wie Sie mit Klienten kommunizieren. Nahtlose, sichere und flexible Unterstützung zur Hand.",
        Res.string.therapist_onboarding_2_title to "Ihre Bequemlichkeit ist wichtig",
        Res.string.therapist_onboarding_2_description to "Aktualisieren Sie Ihre Verfügbarkeit mühelos mit unserem intelligenten Kalender. Verwalten Sie Ihre Zeit so, wie es für Sie am besten funktioniert.",
        Res.string.therapist_onboarding_3_title to "Verpassen Sie nie, was wichtig ist",
        Res.string.therapist_onboarding_3_description to "Erhalten Sie sanfte Erinnerungen für bevorstehende Sitzungen, Terminverschiebungen und wichtige Updates — alles in Echtzeit.",
        
        // Content Descriptions
        Res.string.logo_description to "Logo",
        Res.string.intro_illustration_description to "Intro-Illustration",
        Res.string.choose_screen_top_illustration to "Bildschirm-Auswahl obere Illustration",
        Res.string.app_logo_description to "App-Logo",
        Res.string.therapist_illustration to "Therapeuten-Illustration",
        Res.string.client_illustration to "Patienten-Illustration",
        
        // Sign-in Screen
        Res.string.login_title to "Anmelden",
        Res.string.email_label to "E-Mail",
        Res.string.email_placeholder to "beispiel@gmail.com",
        Res.string.password_label to "Passwort",
        Res.string.password_placeholder to "••••••••••",
        Res.string.login_button to "Anmelden",
        Res.string.no_account_text to "Noch kein Konto? ",
        Res.string.signup_link to "Registrieren",
        Res.string.login_error_title to "Anmeldefehler",
        Res.string.ok_button to "OK",
        Res.string.show_password to "Passwort anzeigen",
        Res.string.hide_password to "Passwort verbergen",
        Res.string.logo_content_description to "ThePsy Logo",
        
        // Sign-up Screen
        Res.string.name_label to "Name",
        Res.string.name_placeholder to "z.B. Max Mustermann",
        Res.string.name_content_description to "Name",
        Res.string.email_content_description to "E-Mail",
        Res.string.phone_label to "Telefonnummer",
        Res.string.phone_content_description to "Telefon",
        Res.string.gender_label to "Geschlecht",
        Res.string.gender_male to "Männlich",
        Res.string.gender_female to "Weiblich",
        Res.string.gender_other to "Andere",
        Res.string.gender_other_specify to "Bitte angeben",
        Res.string.gender_other_placeholder to "Bitte geben Sie Ihr Geschlecht an",
        Res.string.confirm_password_label to "Passwort bestätigen",
        Res.string.signup_title to "Registrieren",
        Res.string.signup_error_title to "Registrierungsfehler",
        Res.string.already_have_account_text to "Bereits ein Konto? ",
        Res.string.terms_conditions_text to "Allgemeinen Geschäftsbedingungen zustimmen",

        // App Information
        Res.string.app_name to "PsyCMp",
        Res.string.app_description to "Terminbuchung für psychische Gesundheit",
        
        // Questionnaire Screen
        Res.string.questionnaire_title to "Lassen Sie uns den richtigen Therapeuten für Sie finden",
        Res.string.back_button to "Zurück",
        Res.string.submit_button to "Absenden",
        Res.string.next_button to "Weiter",
        Res.string.complete_button to "Abschließen",
        Res.string.completion_title to "Vielen Dank!",
        Res.string.completion_message to "Ihre Antworten wurden aufgezeichnet. Wir werden diese Informationen verwenden, um Sie mit dem richtigen Therapeuten zu verbinden.",
        Res.string.get_started_questionnaire to "Loslegen",
        Res.string.dropdown_content_description to "Dropdown",
        
        // Questionnaire Questions
        Res.string.question_gender to "Mit welchem Geschlecht identifizieren Sie sich?",
        Res.string.question_relationship_status to "Wie ist Ihr Beziehungsstatus?",
        Res.string.question_medications to "Nehmen Sie Medikamente ein?",
        Res.string.question_age to "Wie alt sind Sie?",
        Res.string.question_therapy_experience to "Haben Sie schon einmal eine Therapie gemacht?",
        Res.string.question_chronic_pain to "Leiden Sie unter chronischen Schmerzen?",
        Res.string.question_self_harm_thoughts to "Haben Sie Gedanken, sich selbst verletzen zu wollen?",
        Res.string.question_last_therapy_attempt to "Wann haben Sie das letzte Mal versucht, sich selbst zu verletzen?",
        Res.string.question_thinking_factors to "Was hat Sie dazu gebracht, über eine Therapie nachzudenken?",
        
        // Questionnaire Options
        Res.string.option_female to "Weiblich",
        Res.string.option_male to "Männlich",
        Res.string.option_diverse to "Divers",
        Res.string.option_please_specify to "Bitte angeben",
        Res.string.option_single to "Single",
        Res.string.option_in_relationship to "In einer Beziehung",
        Res.string.option_married to "Verheiratet",
        Res.string.option_divorced to "Geschieden",
        Res.string.option_widowed to "Verwitwet",
        Res.string.option_complicated to "Es ist kompliziert",
        Res.string.option_yes to "Ja",
        Res.string.option_no to "Nein",
        Res.string.option_24_hours to "Weniger als 24 Stunden",
        Res.string.option_week to "Vor einer Woche",
        Res.string.option_month to "Vor einem Monat",
        Res.string.option_never to "Niemals",
        Res.string.option_feeling_depressed to "Ich fühle mich schon lange deprimiert",
        Res.string.option_anxious_worried to "Ich fühle mich sehr ängstlich und besorgt",
        Res.string.option_panic_attacks to "Ich habe Panikattacken",
        Res.string.option_trouble_focusing to "Ich habe Probleme mich zu konzentrieren und Entscheidungen zu treffen",
        Res.string.option_conflict_relationships to "Konflikt mit Partner/Ehepartner",
        Res.string.option_self_discovery to "Selbstfindung oder Selbstverbesserung",
        Res.string.option_other to "Andere"
    )
    
    /**
     * Get localized string for the given resource
     * @param resource The string resource to get the value for
     * @return Localized string based on current language preference
     */
    fun getString(resource: StringResource): String {
        return when (LanguageManager.currentLanguage.value) {
            Language.GERMAN -> germanStrings[resource] ?: englishStrings[resource] ?: "Missing translation for resource: ${resource.key}"
            Language.ENGLISH -> englishStrings[resource] ?: "Missing translation for resource: ${resource.key}"
        }
    }
}