package org.psy.psy

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.koin.compose.koinInject
import org.psy.psy.presentation.screens.auth.LoginScreen
import org.psy.psy.presentation.screens.auth.SignUpScreen
import org.psy.psy.presentation.screens.intro.IntroScreen
import org.psy.psy.presentation.screens.role.RoleSelectionScreen
import org.psy.psy.presentation.screen.EmailVerificationScreen
import org.psy.psy.ui.theme.PsyCMpTheme
import org.psy.psy.data.models.UserRole
import org.psy.psy.presentation.screen.dashboard.AdminDashboard
import org.psy.psy.presentation.screen.dashboard.ClientDashboard
import org.psy.psy.presentation.screen.dashboard.TherapistDashboard
import org.psy.psy.presentation.viewmodel.AuthViewModel

@Composable
fun App() {
    PsyCMpTheme {
        val navController = rememberNavController()
        val authViewModel: AuthViewModel = koinInject()
        
        val uiState by authViewModel.uiState.collectAsState()
        val currentUser by authViewModel.currentUser.collectAsState()

        // Handle navigation based on authentication state
        LaunchedEffect(uiState.isSignInSuccess, currentUser) {
            if (uiState.isSignInSuccess && currentUser != null) {
                // Navigate to appropriate dashboard based on user role
                when (currentUser!!.role) {
                    UserRole.THERAPIST -> navController.navigate("therapist_dashboard") {
                        popUpTo("intro") { inclusive = true }
                    }
                    UserRole.PATIENT -> navController.navigate("client_dashboard") {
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
                        navController.navigate("login/${role.name}") {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable("login/{role}") { backStackEntry ->
                val roleString = backStackEntry.arguments?.getString("role") ?: UserRole.PATIENT.name
                val userRole = UserRole.valueOf(roleString)
                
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

            composable("signup/{role}") { backStackEntry ->
                val roleString = backStackEntry.arguments?.getString("role") ?: UserRole.PATIENT.name
                val userRole = UserRole.valueOf(roleString)
                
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
            
            composable("email_verification/{email}/{role}") { backStackEntry ->
                val email = backStackEntry.arguments?.getString("email") ?: ""
                val roleString = backStackEntry.arguments?.getString("role") ?: UserRole.PATIENT.name
                val userRole = UserRole.valueOf(roleString)
                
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

            // Dashboard screens (empty templates for now)
            composable("therapist_dashboard") {
                TherapistDashboard()
            }
            
            composable("client_dashboard") {
                ClientDashboard()
            }
            
            composable("admin_dashboard") {
                AdminDashboard()
            }
        }
    }
}
