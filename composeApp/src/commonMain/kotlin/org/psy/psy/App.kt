package org.psy.psy

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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

@Composable
fun App() {
    PsyCMpTheme {
        val navController = rememberNavController()
        val authViewModel: AuthViewModel = koinInject()
        val uiState by authViewModel.uiState.collectAsState()
        val currentUser by authViewModel.currentUser.collectAsState()

        LaunchedEffect(uiState.isSignInSuccess, currentUser) {
            if (uiState.isSignInSuccess && currentUser != null) {
                when (currentUser!!.role) {
                    UserRole.THERAPIST -> navController.navigate("therapist_dashboard") {
                        popUpTo("intro") { inclusive = true }
                    }

                    UserRole.PATIENT -> navController.navigate("onboarding_questionnaire") {
                        popUpTo("intro") { inclusive = true }
                    }

                    UserRole.ADMIN -> navController.navigate("admin_dashboard") {
                        popUpTo("intro") { inclusive = true }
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
                        android.util.Log.d("1234", "App:role "+role)
                        navController.navigate("onboarding/${role.name}") {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable(
                route = "login/{role}",
                arguments = listOf(
                    navArgument("role") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val roleString = backStackEntry.destination.route?.let { route ->
                    route.substringAfterLast("/")
                } ?: UserRole.PATIENT.name
                val userRole = try {
                    UserRole.valueOf(roleString)
                } catch (e: IllegalArgumentException) {
                    UserRole.PATIENT
                }

                LoginScreen(
                    userRole = userRole,
                    authViewModel = authViewModel,
                    onLoginClick = { email, password ->
                        authViewModel.signIn(email, password)
                    },
                    onSignUpClick = {
                        navController.navigate("signup/${userRole.name}") {
                            launchSingleTop = true
                        }
                    },
                    onSocialLoginClick = { provider ->
                        println("Social login clicked: $provider")
                    },
                )
            }

            composable(
                route = "signup/{role}",
                arguments = listOf(
                    navArgument("role") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val roleString = backStackEntry.destination.route?.let { route ->
                    route.substringAfterLast("/")
                } ?: UserRole.PATIENT.name
                val userRole = try {
                    UserRole.valueOf(roleString)
                } catch (e: IllegalArgumentException) {
                    UserRole.PATIENT
                }

                // Handle email verification navigation
                LaunchedEffect(uiState.showEmailVerificationMessage, currentUser) {
                    if (uiState.showEmailVerificationMessage && currentUser != null) {
                        navController.navigate("email_verification/${currentUser!!.email}/${userRole.name}") {
                            launchSingleTop = true
                        }
                    }
                }

                SignUpScreen(
                    userRole = userRole,
                    authViewModel = authViewModel,
                    onSignUpClick = { name, email, phone, password, confirmPassword ->
                        authViewModel.signUp(
                            name = name,
                            email = email,
                            phoneNumber = phone.takeIf { it.isNotBlank() },
                            password = password,
                            confirmPassword = confirmPassword,
                            role = userRole
                        )
                    },
                    onLoginClick = {
                        navController.navigate("login/${userRole.name}") {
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
                val email = if (routeParts.size >= 3) routeParts[2] else ""
                val roleString = if (routeParts.size >= 4) routeParts[3] else UserRole.PATIENT.name
                val userRole = try {
                    UserRole.valueOf(roleString)
                } catch (e: IllegalArgumentException) {
                    UserRole.PATIENT
                }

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
                "onboarding/{role}", arguments = listOf(
                navArgument("role") { type = NavType.StringType }
            )) { backStackEntry ->

                val roleString = backStackEntry.arguments?.getString("role") ?: UserRole.PATIENT.name
                val userRole = try {
                    UserRole.valueOf(roleString)
                } catch (e: IllegalArgumentException) {
                    UserRole.PATIENT
                }
                android.util.Log.d("1234", "App: role argument = $roleString")
                android.util.Log.d("1234", "App: userRole = $userRole")
                OnboardingScreen(
                    userRole = userRole,
                    onSkip = { navController.navigate("login/${userRole.name}") },
                    onFinish = { navController.navigate("login/${userRole.name}") }
                )
            }
        }
    }
}
