package org.psy.psy

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavArgument
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.koin.compose.koinInject
import org.psy.psy.presentation.screens.auth.LoginScreen
import org.psy.psy.presentation.screens.auth.SignUpScreen
import org.psy.psy.presentation.screens.intro.IntroScreen
import org.psy.psy.presentation.screens.role.RoleSelectionScreen
import org.psy.psy.presentation.screens.email_verification.EmailVerificationScreen
import org.psy.psy.presentation.screens.questionnaire.OnboardingQuestionnaireScreen
import org.psy.psy.ui.theme.PsyCMpTheme
import org.psy.psy.data.models.UserRole
import org.psy.psy.presentation.screens.dashboard.AdminDashboard
import org.psy.psy.presentation.screens.dashboard.ClientDashboard
import org.psy.psy.presentation.screens.dashboard.TherapistDashboard
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.onboarding.OnboardingScreen
import org.psy.psy.session.UserSession
import org.psy.psy.utils.LanguageManager
import org.psy.psy.utils.AppEnvironment

@Composable
fun App() {
    AppEnvironment {
        PsyCMpTheme {
        val navController = rememberNavController()
        val authViewModel: AuthViewModel = koinInject()
        val uiState by authViewModel.uiState.collectAsState()
        val currentUser by authViewModel.currentUser.collectAsState()

        // Language is now initialized automatically when LanguageManager is first accessed

        LaunchedEffect(uiState.isSignInSuccess, currentUser) {
            if (uiState.isSignInSuccess && currentUser != null) {
                when (currentUser!!.role) {
                    UserRole.THERAPIST -> navController.navigate("therapist_dashboard") {
                        popUpTo("intro") { inclusive = true }
                    }

                    UserRole.PATIENT -> {
                        UserSession.userRole.value = UserRole.PATIENT
                        navController.navigate("onboarding_questionnaire") {
                            popUpTo("intro") { inclusive = true }
                        }
                    }

                    UserRole.ADMIN -> {
                        UserSession.userRole.value = UserRole.ADMIN
                        navController.navigate("admin_dashboard") {
                            popUpTo("intro") { inclusive = true }
                        }
                    }
                }
                authViewModel.clearSuccessStates()
            }
        }

        NavHost(navController = navController, startDestination = "intro") {
            composable("intro") {
                IntroScreen(
                    onGetStartedClick = {
                        navController.navigate("roleSelection") {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable("roleSelection") {
                RoleSelectionScreen(
                    onSelectRole = { role ->
                        UserSession.userRole.value = role
                        navController.navigate("onboarding") {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable(
                route = "login",
            ) { backStackEntry ->


                LoginScreen(
                    userRole = UserSession.userRole.value,
                    authViewModel = authViewModel,
                    onLoginClick = { email, password ->
                        authViewModel.signIn(email, password)
                    },
                    onSignUpClick = {
                        navController.navigate("signup") {
                            launchSingleTop = true
                        }
                    },
                    onSocialLoginClick = { provider ->
                        println("Social login clicked: $provider")
                    },
                )
            }

            composable(
                route = "signup",
            ) { backStackEntry ->
                // Handle email verification navigation
                LaunchedEffect(uiState.showEmailVerificationMessage, currentUser) {
                    if (uiState.showEmailVerificationMessage && currentUser != null) {
                        navController.navigate("email_verification/${currentUser!!.email}/${UserSession.userRole.value}") {
                            launchSingleTop = true
                        }
                    }
                }

                SignUpScreen(
                    userRole = UserSession.userRole.value,
                    authViewModel = authViewModel,
                    onSignUpClick = { name, email, phone, password, confirmPassword ->
                        authViewModel.signUp(
                            name = name,
                            email = email,
                            phoneNumber = phone.takeIf { it.isNotBlank() },
                            password = password,
                            confirmPassword = confirmPassword,
                            role = UserSession.userRole.value
                        )
                    },
                    onLoginClick = {
                        navController.navigate("login") {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable(
                route = "email_verification/{email}/{role}",
                arguments = listOf(
                    navArgument("email") { type = NavType.StringType },
                    navArgument("role") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val routeParts = backStackEntry.destination.route?.split("/") ?: emptyList()
                val email = routeParts.getOrNull(1) ?: ""
                val roleString = routeParts.getOrNull(2) ?: UserRole.PATIENT.name
                val userRole = try {
                    UserRole.valueOf(roleString)
                } catch (e: IllegalArgumentException) {
                    UserRole.PATIENT
                }
                UserSession.userRole.value = userRole

                EmailVerificationScreen(
                    userEmail = email,
                    onOkClick = {
                        authViewModel.dismissEmailVerificationMessage()
                        navController.navigate("login/${userRole.name}") {
                            popUpTo("signup/${userRole.name}") { inclusive = true }
                        }
                    }
                )
            }

            // Onboarding Questionnaire for clients
            composable("onboarding_questionnaire") {

                OnboardingQuestionnaireScreen(
                    onComplete = { answers ->
                        navController.navigate("client_dashboard") {
                            popUpTo("onboarding_questionnaire") { inclusive = true }
                        }
                    },
                    onBack = {
                        navController.navigate("login") {
                            popUpTo("onboarding_questionnaire") { inclusive = true }
                        }
                    }
                )
            }

            // Dashboard screens (empty templates for now)
            composable("therapist_dashboard") {
                TherapistDashboard(
                    authViewModel = authViewModel,
                    onNavigateToLogin = {
                        navController.navigate("role_selection") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable("client_dashboard") {
                ClientDashboard(
                    authViewModel = authViewModel,
                    onNavigateToLogin = {
                        navController.navigate("role_selection") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable("admin_dashboard") {
                AdminDashboard(
                    authViewModel = authViewModel,
                    onNavigateToLogin = {
                        navController.navigate("role_selection") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
            composable(
                "onboarding") { backStackEntry ->


                OnboardingScreen(
                    userRole = UserSession.userRole.value,
                    onSkip = { navController.navigate("login") },
                    onFinish = { navController.navigate("login") }
                )
            }
        }
        }
    }
}
