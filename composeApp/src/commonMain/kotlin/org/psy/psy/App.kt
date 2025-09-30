package org.psy.psy

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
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
import org.psy.psy.presentation.screens.dashboard.AdminDashboard
import org.psy.psy.presentation.screens.dashboard.ClientDashboard
import org.psy.psy.presentation.screens.dashboard.TherapistDashboard
import org.psy.psy.data.models.QuestionnaireData
import org.psy.psy.data.models.Question
import org.psy.psy.data.models.QuestionAnswer
import org.psy.psy.data.models.QuestionType
import org.psy.psy.domain.model.QuestionnaireAnswerPair
import org.psy.psy.domain.model.QuestionnaireAnswers
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.get_to_know.GetToKnowScreen
import org.psy.psy.presentation.screens.onboarding.OnboardingScreen
import org.psy.psy.session.UserSession
// Removed platform-specific imports - using mobile-only navigation

@Composable
fun App() {
    PsyCMpTheme {
            val navController = rememberNavController()
            val authViewModel: AuthViewModel = koinInject()
            val uiState by authViewModel.uiState.collectAsState()
            val currentUser by authViewModel.currentUser.collectAsState()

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
                            // Check if user has completed questionnaire and has therapy type
                            val hasCompletedQuestionnaire = currentUser!!.questionnaireAnswers != null
                            val hasTherapyType = !currentUser!!.therapyType.isNullOrEmpty()
                            
                            if (hasCompletedQuestionnaire && hasTherapyType) {
                                // User has completed questionnaire and has therapy type, go to dashboard
                                navController.navigate(NavigationScreen.CLIENT_DASHBOARD.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            } else {
                                // User hasn't completed questionnaire or missing therapy type, start the flow
                                navController.navigate(NavigationScreen.GET_TO_KNOW_SCREEN.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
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
                            // Check if user has completed questionnaire and has therapy type
                            val hasCompletedQuestionnaire = currentUser!!.questionnaireAnswers != null
                            val hasTherapyType = !currentUser!!.therapyType.isNullOrEmpty()
                            
                            if (hasCompletedQuestionnaire && hasTherapyType) {
                                // User has completed questionnaire and has therapy type, go to dashboard
                                navController.navigate(NavigationScreen.CLIENT_DASHBOARD.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            } else {
                                // User hasn't completed questionnaire or missing therapy type, start the flow
                                navController.navigate(NavigationScreen.GET_TO_KNOW_SCREEN.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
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
                NavHost(
                    navController = navController,
                    startDestination = NavigationScreen.INTRO.route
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
                            
                            navController.navigate(NavigationScreen.CLIENT_DASHBOARD.route) {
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

                composable(NavigationScreen.THERAPIST_DASHBOARD.route) {
                    TherapistDashboard(
                        authViewModel = authViewModel,
                        onNavigateToLogin = {
                            navController.navigate(NavigationScreen.ROLE_SELECTION.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }

                composable(NavigationScreen.CLIENT_DASHBOARD.route) {
                    ClientDashboard(
                        authViewModel = authViewModel,
                        onNavigateToLogin = {
                            navController.navigate(NavigationScreen.ROLE_SELECTION.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }

                composable(NavigationScreen.ADMIN_DASHBOARD.route) {
                    AdminDashboard(
                        authViewModel = authViewModel,
                        onNavigateToLogin = {
                            navController.navigate(NavigationScreen.ROLE_SELECTION.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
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
            }
        }
}}
