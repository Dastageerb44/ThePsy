package org.psy.psy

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
import org.psy.psy.presentation.screens.intro.IntroScreen
import org.psy.psy.presentation.screens.role.RoleSelectionScreen
import org.psy.psy.presentation.screens.therapy.TherapyForScreen
import org.psy.psy.presentation.screens.email_verification.EmailVerificationScreen
import org.psy.psy.presentation.screens.questionnaire.OnboardingQuestionnaireScreen
import org.psy.psy.ui.theme.PsyCMpTheme
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.data.models.UserRole
import org.psy.psy.data.models.QuestionnaireData
import org.psy.psy.data.models.Question
import org.psy.psy.data.models.QuestionAnswer
import org.psy.psy.data.models.QuestionType
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.domain.model.User
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.get_to_know.GetToKnowScreen
import org.psy.psy.presentation.screens.onboarding.OnboardingScreen
import org.psy.psy.presentation.screens.patient.*
import org.psy.psy.presentation.screens.therapist.*
import org.psy.psy.presentation.screens.admin.*
import org.psy.psy.presentation.screens.chat.ConsultationRoomScreen
import org.psy.psy.presentation.screens.matching.TherapistMatchingScreen
import org.psy.psy.presentation.screens.TermsScreen
import org.psy.psy.presentation.screens.PrivacyScreen
import org.psy.psy.presentation.components.navigation.*
import org.psy.psy.session.UserSession
// Removed platform-specific imports - using mobile-only navigation

@Composable
fun App() {
    PsyCMpTheme {
            val navController = rememberNavController()
            val authViewModel: AuthViewModel = koinInject()
            val uiState by authViewModel.uiState.collectAsState()
            val currentUser by authViewModel.currentUser.collectAsState()
            
            // Get current route for bottom navigation
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route ?: ""

            // Handle logout - navigate to intro when currentUser becomes null
            LaunchedEffect(currentUser) {
                if (currentUser == null && !uiState.isInitializing) {
                    // User has logged out, navigate to intro screen
                    navController.navigate(NavigationScreen.INTRO.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            // Handle initial user check on app startup
            LaunchedEffect(currentUser, uiState.isInitializing) {
                if (!uiState.isInitializing && currentUser != null && !uiState.isSignInSuccess) {
                    // User is already logged in from previous session
                    when (currentUser!!.role) {
                        UserRole.THERAPIST -> {
                            UserSession.userRole.value = UserRole.THERAPIST
                            navController.navigate(NavigationScreen.THERAPIST_DASHBOARD.route) {
                                popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                            }
                        }

                        UserRole.PATIENT -> {
                            UserSession.userRole.value = UserRole.PATIENT
                            // Sequential checks: questionnaire → therapist → conversation → home
                            val hasCompletedQuestionnaire = currentUser!!.questionnaireAnswers != null
                            val hasTherapyType = !currentUser!!.therapyType.isNullOrEmpty()
                            val hasAssignedTherapist = !currentUser!!.assignedTherapist.isNullOrEmpty()
                            val hasConversationId = !currentUser!!.conversationId.isNullOrEmpty()
                            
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
                                    // User completed questionnaire and therapy type but no therapist, go to matching
                                    navController.navigate(NavigationScreen.THERAPIST_MATCHING.route) {
                                        popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                    }
                                }
                                !hasConversationId -> {
                                    // User has therapist but no conversation, create one and go to home
                                    // This will be handled by the matching screen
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
                    }
                }
            }

            // Handle new sign in success
            LaunchedEffect(uiState.isSignInSuccess, currentUser) {
                if (uiState.isSignInSuccess && currentUser != null) {
                    when (currentUser!!.role) {
                        UserRole.THERAPIST -> {
                            UserSession.userRole.value = UserRole.THERAPIST
                            navController.navigate(NavigationScreen.THERAPIST_DASHBOARD.route) {
                                popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                            }
                        }

                        UserRole.PATIENT -> {
                            UserSession.userRole.value = UserRole.PATIENT
                            // Sequential checks: questionnaire → therapist → conversation → home
                            val hasCompletedQuestionnaire = currentUser!!.questionnaireAnswers != null
                            val hasTherapyType = !currentUser!!.therapyType.isNullOrEmpty()
                            val hasAssignedTherapist = !currentUser!!.assignedTherapist.isNullOrEmpty()
                            val hasConversationId = !currentUser!!.conversationId.isNullOrEmpty()
                            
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
                                    // User completed questionnaire and therapy type but no therapist, go to matching
                                    navController.navigate(NavigationScreen.THERAPIST_MATCHING.route) {
                                        popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                    }
                                }
                                !hasConversationId -> {
                                    // User has therapist but no conversation, create one and go to home
                                    // This will be handled by the matching screen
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
                    }
                    authViewModel.clearSuccessStates()
                }
            }

            // Show loading screen while checking for existing user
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
                                    // Show bottom navigation based on role and current route
                                    // Hide bottom navigation on questionnaire, matching, and chat screens
                                    when {
                                        currentUser?.role == UserRole.PATIENT && currentRoute in listOf(
                                            NavigationScreen.PATIENT_HOME.route,
                                            NavigationScreen.PATIENT_CALENDAR.route,
                                            NavigationScreen.PATIENT_NOTIFICATION.route
                                        ) -> {
                                PatientBottomNavigationBar(
                                    currentRoute = currentRoute,
                                    onNavigate = { route -> navController.navigate(route) }
                                )
                            }
                                        currentUser?.role == UserRole.THERAPIST && currentRoute in listOf(
                                            NavigationScreen.THERAPIST_DASHBOARD.route,
                                            NavigationScreen.THERAPIST_SESSIONS.route,
                                            NavigationScreen.THERAPIST_NOTIFICATION.route
                                        ) -> {
                                TherapistBottomNavigationBar(
                                    currentRoute = currentRoute,
                                    onNavigate = { route -> navController.navigate(route) }
                                )
                            }
                            currentUser?.role == UserRole.ADMIN && currentRoute in listOf(
                                NavigationScreen.ADMIN_DASHBOARD.route,
                                NavigationScreen.ADMIN_USERS.route,
                                NavigationScreen.ADMIN_ANALYTICS.route,
                                NavigationScreen.ADMIN_SETTINGS.route
                            ) -> {
                                AdminBottomNavigationBar(
                                    currentRoute = currentRoute,
                                    onNavigate = { route -> navController.navigate(route) }
                                )
                            }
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

                    LaunchedEffect(
                        uiState.showEmailVerificationMessage,
                        UserSession.userEmail.value
                    ) {
                        if (uiState.showEmailVerificationMessage && UserSession.userEmail.value.isNotEmpty()) {
                            navController.navigate(NavigationScreen.EMAIL_VERIFICATION.route)
                            {
                                launchSingleTop = true
                            }
                        }
                    }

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
                                therapyType = UserSession.therapyFor.value?.name?.lowercase(),
                                role = UserSession.userRole.value
                            )
                        },
                        clearError = authViewModel::clearError,
                        onLoginClick = {
                            navController.navigate(NavigationScreen.LOGIN.route) {
                                launchSingleTop = true
                            }
                        },
                    )
                }

                composable(
                    route = NavigationScreen.EMAIL_VERIFICATION.route,
                ) { backStackEntry ->

                    EmailVerificationScreen(
                        userEmail = UserSession.userEmail.value ?: "",
                        onOkClick = {
                            authViewModel.dismissEmailVerificationMessage()
                            navController.navigate(NavigationScreen.LOGIN.route) {
                                {
                                    launchSingleTop = true
                                }
                            }
                        }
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

                // Patient Routes
                composable(NavigationScreen.PATIENT_HOME.route) {
                    PatientHomeScreenWithDrawer(
                        onNavigateToMoodTracker = {
                            navController.navigate(NavigationScreen.PATIENT_MOOD_TRACKER.route)
                        },
                        onNavigateToProfile = {
                            navController.navigate(NavigationScreen.PROFILE.route)
                        },
                        onNavigateToTerms = {
                            navController.navigate(NavigationScreen.TERMS.route)
                        },
                        onNavigateToPrivacy = {
                            navController.navigate(NavigationScreen.PRIVACY.route)
                        }
                    )
                }
                
                composable(NavigationScreen.PATIENT_CALENDAR.route) {
                    PatientCalendarScreen()
                }
                
                                composable(NavigationScreen.PATIENT_CHAT.route) {
                                    // Patient chat will be handled by the matching flow
                                    // This will be updated to use the new conversation system
                                    ConsultationRoomScreen(
                                        chatRoomId = UserSession.chatRoomId.value ?: "",
                                        otherParticipant = User(
                                            uid = currentUser?.assignedTherapist ?: "",
                                            email = "therapist@example.com",
                                            displayName = "Dr. Emily Smith",
                                            role = UserRole.THERAPIST
                                        ),
                                        onBackClick = { navController.navigate(NavigationScreen.PATIENT_HOME.route) }
                                    )
                                }
                
                composable(NavigationScreen.PATIENT_NOTIFICATION.route) {
                    PatientNotificationScreen()
                }
                
                composable(NavigationScreen.PATIENT_MOOD_TRACKER.route) {
                    PatientMoodTrackerScreen()
                }
                
                // Therapist Routes
                composable(NavigationScreen.THERAPIST_DASHBOARD.route) {
                    TherapistDashboardScreen()
                }
                
                composable(NavigationScreen.THERAPIST_SESSIONS.route) {
                    TherapistUpcomingSessionsScreen()
                }
                
                composable(NavigationScreen.THERAPIST_CHATS.route) {
                    TherapistChatsScreen(
                        onNavigateToChat = { chatRoomId ->
                            navController.navigate("${NavigationScreen.THERAPIST_CONSULTATION_ROOM.route}/$chatRoomId")
                        }
                    )
                }
                
                composable(NavigationScreen.THERAPIST_NOTIFICATION.route) {
                    TherapistNotificationScreen()
                }
                
                composable("${NavigationScreen.THERAPIST_CONSULTATION_ROOM.route}/{chatRoomId}") { backStackEntry ->
                    val chatRoomId = backStackEntry.arguments?.getString("chatRoomId") ?: ""
                    ConsultationRoomScreen(
                        chatRoomId = chatRoomId,
                        otherParticipant = User(
                            uid = "patient-1",
                            email = "patient@example.com",
                            displayName = "Mary Johnson",
                            role = UserRole.PATIENT
                        ),
                        onBackClick = { navController.navigate(NavigationScreen.THERAPIST_CHATS.route) }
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
                
                composable(NavigationScreen.TERMS.route) {
                    TermsScreen()
                }
                
                composable(NavigationScreen.PRIVACY.route) {
                    PrivacyScreen()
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
                    }
                }
            }
        }
    }

