package org.psy.psy


import PHQScreen
import PatientJournalTrackerScreen
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import org.psy.psy.navigation.NavigationScreen
import org.koin.compose.koinInject
import org.psy.psy.presentation.screens.auth.LoginScreen
import org.psy.psy.presentation.screens.auth.SignUpScreen
import org.psy.psy.presentation.screens.auth.intro.IntroScreen
import org.psy.psy.presentation.screens.auth.role.RoleSelectionScreen
import org.psy.psy.presentation.screens.patient.therapy.TherapyForScreen
import org.psy.psy.presentation.screens.patient.questionnaire.OnboardingQuestionnaireScreen
import org.psy.psy.ui.theme.PsyCMpTheme
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.data.models.UserRole
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.patient.get_to_know.GetToKnowScreen
import org.psy.psy.presentation.screens.patient.onboarding.OnboardingScreen
import org.psy.psy.presentation.screens.therapist.*
import org.psy.psy.presentation.screens.admin.*
import org.psy.psy.presentation.screens.chat.ConsultationRoomScreen
import org.psy.psy.presentation.screens.patient.matching.TherapistMatchingScreen
import org.psy.psy.presentation.screens.privancy_terms.PrivacyPolicyScreen
import org.psy.psy.presentation.components.navigation.*
import org.psy.psy.presentation.screens.patient.therapist_application.TherapistApplicationScreen
import org.psy.psy.presentation.screens.patient.home.PatientHomeScreenWithDrawer
import org.psy.psy.presentation.screens.patient.home.PatientHomeViewModel
import org.psy.psy.presentation.screens.patient.PatientCalendarScreen

import org.psy.psy.presentation.screens.patient.PatientProfileScreen
import org.psy.psy.presentation.screens.notification.NotificationScreen
import org.psy.psy.presentation.screens.patient.mood_tracker.PatientMoodTrackerScreen
import org.psy.psy.presentation.screens.therapist.complete_profile_form.ApplicationForm
import org.psy.psy.presentation.screens.therapist.complete_profile_form.TherapistApplicationViewModel
import org.psy.psy.session.UserSession

import org.psy.psy.presentation.screens.patient.selfcare_evaluation.SelfCareAssessmentScreen
import org.psy.psy.presentation.screens.privancy_terms.GtcScreen
import org.psy.psy.presentation.screens.therapist.home.TherapistHomeScreenWithDrawer
import org.psy.psy.presentation.screens.therapist.complete_profile_form.CountrySelectionScreen

@Composable
fun App() {
    PsyCMpTheme {
        val navController = rememberNavController()
        val authViewModel: AuthViewModel = koinInject()
        val patientHomeViewModel: PatientHomeViewModel = koinInject()
        val uiState by authViewModel.uiState.collectAsState()
        val currentUser by authViewModel.currentUser.collectAsState()

        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route ?: ""

        // Handle logout - navigate to intro when currentUser becomes null
        LaunchedEffect(currentUser) {
            if (currentUser == null && !uiState.isInitializing) {
                navController.navigate(NavigationScreen.INTRO.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }

        LaunchedEffect(currentUser, uiState.isInitializing) {
            val user = currentUser
            if (!uiState.isInitializing && user != null && !uiState.isSignInSuccess) {
                when (user.getRole()) {
                    UserRole.THERAPIST -> {
                        UserSession.userRole.value = UserRole.THERAPIST
                        if (user.isTherapistProfileComplete() == false) {
                            navController.navigate(NavigationScreen.COMPLETE_THERAPIST_PROFILE.route) {
                                popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                            }
                        } else {
                            navController.navigate(NavigationScreen.THERAPIST_HOME_SCREEN.route) {
                                popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                            }
                        }
                    }

                    UserRole.PATIENT -> {
                        UserSession.userRole.value = UserRole.PATIENT
                        val hasCompletedQuestionnaire = user.patientDetails?.questionnaireAnswers != null
                        val hasTherapyType = !user.patientDetails?.therapyType.isNullOrEmpty()
                        val hasAssignedTherapist = !user.patientDetails?.assignedTherapist.isNullOrEmpty()
                        val hasConversationId = !user.patientDetails?.conversationId.isNullOrEmpty()
                        when {
                            !hasCompletedQuestionnaire -> {
                                // User hasn't completed questionnaire, go to questionnaire
                                navController.navigate(NavigationScreen.GET_TO_KNOW_SCREEN.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }

                            !hasTherapyType -> {
                                // User completed questionnaire but no therapy type, go to therapy selection
                                navController.navigate(NavigationScreen.THERAPY_FOR.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }

                            !hasAssignedTherapist -> {
                                navController.navigate(NavigationScreen.THERAPIST_MATCHING.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }

                            !hasConversationId -> {
                                navController.navigate(NavigationScreen.THERAPIST_MATCHING.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }

                            else -> {
                                // All checks passed, go to home
                                navController.navigate(NavigationScreen.PATIENT_HOME.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }
                        }
                    }

                    UserRole.ADMIN -> {
                        UserSession.userRole.value = UserRole.ADMIN
                        navController.navigate(NavigationScreen.ADMIN_DASHBOARD.route) {
                            popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                        }
                    }

                    null -> TODO()
                }
            }
        }

        // Handle new sign in success
        LaunchedEffect(uiState.isSignInSuccess, currentUser) {
            val user = currentUser
            if (uiState.isSignInSuccess && user != null) {
                when (user.getRole()) {
                    UserRole.THERAPIST -> {
                        UserSession.userRole.value = UserRole.THERAPIST
                        if (user.isTherapistProfileComplete() == false) {
                            navController.navigate(NavigationScreen.COMPLETE_THERAPIST_PROFILE.route) {
                                popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                            }
                        } else {
                            navController.navigate(NavigationScreen.THERAPIST_HOME_SCREEN.route) {
                                popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                            }
                        }
                    }
                    UserRole.PATIENT -> {
                        UserSession.userRole.value = UserRole.PATIENT
                        val hasCompletedQuestionnaire = user.patientDetails?.questionnaireAnswers != null
                        val hasTherapyType = !user.patientDetails?.therapyType.isNullOrEmpty()
                        val hasAssignedTherapist = !user.patientDetails?.assignedTherapist.isNullOrEmpty()
                        val hasConversationId = !user.patientDetails?.conversationId.isNullOrEmpty()

                        when {
                            !hasCompletedQuestionnaire || !hasTherapyType -> {
                              navController.navigate(NavigationScreen.GET_TO_KNOW_SCREEN.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }

                            !hasAssignedTherapist || !hasConversationId -> {
                                // User completed questionnaire and therapy type but no therapist, go to matching
                                navController.navigate(NavigationScreen.THERAPIST_MATCHING.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }

                            else -> {
                                // All checks passed, go to home
                                navController.navigate(NavigationScreen.PATIENT_HOME.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            }
                        }
                    }

                    UserRole.ADMIN -> {
                        UserSession.userRole.value = UserRole.ADMIN
                        navController.navigate(NavigationScreen.ADMIN_DASHBOARD.route) {
                            popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                        }
                    }

                    null -> TODO()
                }
                authViewModel.clearSuccessStates()
            }
        }


        if (uiState.isInitializing) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(40.dp),
                        color = PrimaryColor
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Loading...",
                        fontSize = 16.sp,
                        color = Color(0xFF6B7280)
                    )
                }
            }
        } else {
            Scaffold(
                bottomBar = {
                    when {
                        currentUser?.getRole() == UserRole.PATIENT && currentRoute in listOf(
                            NavigationScreen.PATIENT_HOME.route,
                            NavigationScreen.PATIENT_CALENDAR.route,
                            NavigationScreen.NOTIFICATION.route
                        ) -> {
                            PatientBottomNavigationBar(
                                currentRoute = currentRoute,
                                onNavigate = { route -> navController.navigate(route) }
                            )
                        }

                        currentUser?.getRole() == UserRole.THERAPIST && currentRoute in listOf(
                            NavigationScreen.THERAPIST_HOME_SCREEN.route,
                            NavigationScreen.THERAPIST_SESSIONS.route,
                            NavigationScreen.THERAPIST_CHATS.route,
                            NavigationScreen.NOTIFICATION.route
                        ) -> {
                            TherapistBottomNavigationBar(
                                currentRoute = currentRoute,
                                onNavigate = { route -> navController.navigate(route) }
                            )
                        }

//                        currentUser?.getRole() == UserRole.ADMIN && currentRoute in listOf(
//                            NavigationScreen.ADMIN_DASHBOARD.route,
//                            NavigationScreen.ADMIN_USERS.route,
//                            NavigationScreen.ADMIN_ANALYTICS.route,
//                            NavigationScreen.ADMIN_SETTINGS.route
//                        ) -> {
//                            AdminBottomNavigationBar(
//                                currentRoute = currentRoute,
//                                onNavigate = { route -> navController.navigate(route) }
//                            )
//                        }
                    }
                }
            ) { paddingValues ->
                NavHost(
                    navController = navController,
                    startDestination = NavigationScreen.INTRO.route,
                    modifier = Modifier.padding(paddingValues)
                ) {
                    composable(NavigationScreen.INTRO.route) {
                        IntroScreen(
                            onGetStartedClick = {
                                navController.navigate(NavigationScreen.ROLE_SELECTION.route) {
                                    launchSingleTop = true
                                }
                            },
                        )
                    }

                    composable(NavigationScreen.GET_TO_KNOW_SCREEN.route) {
                        GetToKnowScreen(
                            onGetStartedClick = {
                                navController.navigate(NavigationScreen.THERAPY_FOR.route) {
                                    launchSingleTop = true
                                }
                            },
                        )
                    }

                    composable(NavigationScreen.ROLE_SELECTION.route) {
                        RoleSelectionScreen(
                            onSelectRole = { role ->
                                UserSession.userRole.value = role
                                val route = NavigationScreen.ONBOARDING.route
                                navController.navigate(route) {
                                    launchSingleTop = true
                                }
                            },
                        )
                    }

                    composable(NavigationScreen.THERAPY_FOR.route) { // NavigationScreen.THERAPY_FOR.route
                        TherapyForScreen(
                            onSelectTherapyFor = { selectedTherapyFor ->
                                UserSession.therapyFor.value = selectedTherapyFor
                                navController.navigate(NavigationScreen.ONBOARDING_QUESTIONNAIRE.route) {
                                    launchSingleTop = true
                                }
                            },
                        )
                    }

                    composable(
                        route = NavigationScreen.LOGIN.route,
                    ) { backStackEntry ->


                        LoginScreen(
                            uiState = uiState,
                            onLoginClick = { email, password ->
                                authViewModel.signIn(email, password)
                            },
                            onSignUpClick = {
                                navController.navigate(NavigationScreen.SIGNUP.route) {
                                    launchSingleTop = true
                                }
                            },
                            onClearError = {
                                authViewModel.clearError()
                            },
                        )
                    }

                    composable(
                        route = NavigationScreen.SIGNUP.route,
                    ) { backStackEntry ->
                        SignUpScreen(
                            uiState = uiState,
                            onSignUpClick = { name, email, phone, password, gender, genderOther ->
                                UserSession.userEmail.value = email
                                authViewModel.signUp(
                                    name = name,
                                    email = email,
                                    phoneNumber = phone.takeIf { it.isNotBlank() },
                                    password = password,
                                    gender = gender,
                                    genderOther = genderOther,
                                    role = UserSession.userRole.value
                                )
                            },
                            clearError = authViewModel::clearError,
                            onLoginClick = {
                                navController.navigate(NavigationScreen.LOGIN.route) {
                                    popUpTo(NavigationScreen.SIGNUP.route) { inclusive = true }
                                }
                                authViewModel.clearSuccessStates()
                            },
                        )
                    }

                    composable(NavigationScreen.ONBOARDING_QUESTIONNAIRE.route) {

                        OnboardingQuestionnaireScreen(
                            onComplete = { answers ->
                                // Complete questionnaire and save to user profile
                                authViewModel.completeQuestionnaire(answers)
                                navController.navigate(NavigationScreen.THERAPIST_MATCHING.route) {
                                    popUpTo(NavigationScreen.ONBOARDING_QUESTIONNAIRE.route) {
                                        inclusive = true
                                    }
                                }
                            },
                            onBack = {
                                navController.navigate(NavigationScreen.LOGIN.route) {
                                    popUpTo(NavigationScreen.ONBOARDING_QUESTIONNAIRE.route) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }

                    composable(NavigationScreen.THERAPIST_MATCHING.route) {
                        TherapistMatchingScreen(
                            onMatchingComplete = {
                                navController.navigate(NavigationScreen.PATIENT_HOME.route) {
                                    popUpTo(NavigationScreen.THERAPIST_MATCHING.route) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }

                    composable(NavigationScreen.PATIENT_HOME.route) {
                        PatientHomeScreenWithDrawer(
                            navigateTo = {
                                navController.navigate(it)
                            })
                    }

                    composable(NavigationScreen.PATIENT_CALENDAR.route) {
                        PatientCalendarScreen()
                    }

                    composable(NavigationScreen.CONSULTATION_ROOM.route) {
                        ConsultationRoomScreen(
                            patient = UserSession.user.value,
                            onBackClick = { navController.navigate(NavigationScreen.PATIENT_HOME.route) }
                        )
                    }

                    composable(NavigationScreen.NOTIFICATION.route) {
                        NotificationScreen()
                    }



                    composable(NavigationScreen.PATIENT_MOOD_TRACKER.route) {
                        PatientMoodTrackerScreen() {
                            navController.popBackStack()
                        }
                    }

                    composable(NavigationScreen.PATIENT_JOURNAL_TRACKER.route) {
                        PatientJournalTrackerScreen() {
                            navController.popBackStack()
                        }
                    }

                    // Therapist Routes
                    composable(NavigationScreen.THERAPIST_HOME_SCREEN.route) {
                        TherapistHomeScreenWithDrawer() {
                            navController.navigate(it)
                        }
                    }

                    composable(NavigationScreen.THERAPIST_SESSIONS.route) {
                        TherapistUpcomingSessionsScreen()
                    }

                    composable(NavigationScreen.THERAPIST_CHATS.route) {
                        TherapistChatsScreen(
                            onNavigateToChat = { user ->
                                UserSession.user.value = user
                                navController.navigate("${NavigationScreen.CONSULTATION_ROOM.route}")
                            }
                        )
                    }

                    // Admin Routes
                    composable(NavigationScreen.ADMIN_DASHBOARD.route) {
                        AdminDashboardScreen()
                    }

                    composable(NavigationScreen.ADMIN_USERS.route) {
                        AdminUsersScreen()
                    }

                    composable(NavigationScreen.ADMIN_ANALYTICS.route) {
                        AdminAnalyticsScreen()
                    }

                    composable(NavigationScreen.ADMIN_SETTINGS.route) {
                        AdminSettingsScreen()
                    }

                    // Profile and Settings Routes
                    composable(NavigationScreen.PROFILE.route) {
                        PatientProfileScreen(
                            user = currentUser,
                            onEditProfile = { /* TODO: Navigate to edit profile */ }
                        )
                    }


                    composable(
                        NavigationScreen.ONBOARDING.route
                    ) { backStackEntry ->

                        OnboardingScreen(
                            userRole = UserSession.userRole.value,
                            onSkip = { navController.navigate(NavigationScreen.LOGIN.route) },
                            onFinish = { navController.navigate(NavigationScreen.LOGIN.route) }
                        )
                    }
                    composable(NavigationScreen.PHQ_SCREEN.route) {
                        PHQScreen(
                            onSubmissionSuccess = {
                                navController.navigate(NavigationScreen.PATIENT_HOME.route) {
                                    popUpTo(NavigationScreen.PHQ_SCREEN.route) { inclusive = true }
                                }
                                patientHomeViewModel.refreshCurrentUser()
                            }
                        )
                    }
                    composable(NavigationScreen.THERAPIST_APPLICATION.route) {
                        TherapistApplicationScreen()
                    }
                    composable(NavigationScreen.SELF_CARE_ASSESSMENT.route) {
                        SelfCareAssessmentScreen() {
                            navController.popBackStack()
                        }
                    }


                    composable(NavigationScreen.TERMS_AND_CONDITIONS.route) {
                        GtcScreen()
                    }
                    composable(NavigationScreen.PRIVACY_POLICY.route) {
                        PrivacyPolicyScreen()
                    }

                    composable(NavigationScreen.NOTIFICATION.route) {
                        NotificationScreen()
                    }
                    composable(NavigationScreen.COMPLETE_THERAPIST_PROFILE.route) {
                        val viewModel: TherapistApplicationViewModel = koinInject()
                        val state by viewModel.uiState.collectAsState()
                        ApplicationForm(
                            state = state,
                            viewModel = viewModel,
                            onNavigateToDashboard = {
                                navController.navigate(NavigationScreen.THERAPIST_HOME_SCREEN.route) {
                                    popUpTo(NavigationScreen.COMPLETE_THERAPIST_PROFILE.route) {
                                        inclusive = true
                                    }
                                }
                            },
                            onNavigateToCountrySelection = {
                                navController.navigate(NavigationScreen.COUNTRY_SELECTION.route)
                            }
                        )
                    }

                    composable(NavigationScreen.COUNTRY_SELECTION.route) {
                        val viewModel: TherapistApplicationViewModel = koinInject()
                        val state by viewModel.uiState.collectAsState()
                        CountrySelectionScreen(
                            state = state,
                            onQueryChange = viewModel::onCountrySearchQueryChange,
                            onCountrySelected = { country ->
                                viewModel.onCountryChange(country)
                                navController.popBackStack()
                            },
                            onNavigateUp = { navController.popBackStack() },
                            onLoadMore = viewModel::loadMoreCountries
                        )
                    }
                }
            }
        }
    }
}


