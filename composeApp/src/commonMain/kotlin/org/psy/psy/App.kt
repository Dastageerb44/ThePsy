package org.psy.psy

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.psy.psy.presentation.screens.auth.LoginScreen
import org.psy.psy.presentation.screens.auth.SignUpScreen
import org.psy.psy.presentation.screens.intro.IntroScreen
import org.psy.psy.presentation.screens.role.RoleSelectionScreen
import org.psy.psy.ui.theme.PsyCMpTheme

@Composable
fun App() {
    PsyCMpTheme {
        val navController = rememberNavController()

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
                        navController.navigate("login") {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable("login") {
                LoginScreen(
                    onLoginClick = { email, password ->
                        // Handle login logic here
                        println("Login clicked with email: $email")
                        // Navigate to main app after successful login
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

            composable("signup") {
                SignUpScreen(
                    onSignUpClick = { name, email, phone, password, confirmPassword ->
                        // Handle signup logic here
                        println("Sign up clicked with name: $name, email: $email")
                        // Navigate to main app after successful signup
                    },
                    onLoginClick = {
                        navController.navigate("login") {
                            launchSingleTop = true
                        }
                    },
                )
            }
        }
    }
}
