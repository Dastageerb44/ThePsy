package org.psy.psy

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import org.psy.psy.utils.AppEnvironment
import org.psy.psy.utils.Platform
import org.psy.psy.utils.getPlatform

@Composable
fun App() {
    AppEnvironment {
        PsyCMpTheme {
            val navController = rememberNavController()
            val authViewModel: AuthViewModel = koinInject()
            val uiState by authViewModel.uiState.collectAsState()
            val currentUser by authViewModel.currentUser.collectAsState()

            LaunchedEffect(uiState.isSignInSuccess, currentUser) {
                if (uiState.isSignInSuccess && currentUser != null) {
                    when (currentUser!!.role) {
                        UserRole.THERAPIST -> navController.navigate(NavigationScreen.THERAPIST_DASHBOARD.route) {
                            popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                        }

                        UserRole.PATIENT -> {
                            UserSession.userRole.value = UserRole.PATIENT
                            // Check if user has completed questionnaire
                            if (currentUser!!.questionnaireAnswers != null) {
                                // User has completed questionnaire, go to dashboard
                                navController.navigate(NavigationScreen.CLIENT_DASHBOARD.route) {
                                    popUpTo(NavigationScreen.INTRO.route) { inclusive = true }
                                }
                            } else {
                                // User hasn't completed questionnaire, start the flow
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
                            val route = if (getPlatform() != Platform.WEB) {
                                NavigationScreen.ONBOARDING.route
                            } else {
                                NavigationScreen.LOGIN.route
                            }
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
                            // Convert answers to array format and save to user profile
                            val arrayFormatAnswers = convertAnswersToArrayFormat(answers, QuestionnaireData.questions)
                            val currentUser = authViewModel.currentUser.value
                            if (currentUser != null) {
                                // Save questionnaire answers to user profile
                                println("Saving questionnaire answers: ${arrayFormatAnswers.answers}")
                                
                                // Call the repository to update user with questionnaire answers
                                authViewModel.updateUserQuestionnaireAnswers(currentUser.uid, arrayFormatAnswers)
                            }
                            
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
    }
}

/**
 * Converts questionnaire answers to array format with pairs (optionId, customValue)
 * - optionId: The ID of the selected option (for localization)
 * - customValue: Custom text for "specify" fields, null for regular options
 * - Multiple answers for multi-choice questions are stored as separate pairs
 */
private fun convertAnswersToArrayFormat(answers: Map<String, QuestionAnswer>, questions: List<Question>): QuestionnaireAnswers {
    val answerPairs = mutableListOf<QuestionnaireAnswerPair>()
    
    questions.forEach { question ->
        val answer = answers[question.id]
        if (answer != null) {
            when (question.type) {
                QuestionType.SINGLE_CHOICE, QuestionType.YES_NO -> {
                    // For single choice, store option ID and custom value if any
                    val selectedOptionId = answer.selectedOptionIds.firstOrNull()
                    if (selectedOptionId != null) {
                        val option = question.options.find { it.id == selectedOptionId }
                        val customValue = if (option?.hasSpecifyField == true && answer.specifyText?.isNotBlank() == true) {
                            answer.specifyText
                        } else {
                            null
                        }
                        answerPairs.add(QuestionnaireAnswerPair(selectedOptionId, customValue))
                    }
                }
                QuestionType.MULTI_CHOICE, QuestionType.MULTI_CHOICE_SPECIFY -> {
                    // For multi-choice, add each selected option as separate pair
                    answer.selectedOptionIds.forEach { selectedOptionId ->
                        val option = question.options.find { it.id == selectedOptionId }
                        val customValue = if (option?.hasSpecifyField == true && answer.specifyText?.isNotBlank() == true) {
                            answer.specifyText
                        } else {
                            null
                        }
                        answerPairs.add(QuestionnaireAnswerPair(selectedOptionId, customValue))
                    }
                }
                QuestionType.DROPDOWN -> {
                    // For dropdown, find option by value and store its ID
                    answer.dropdownValue?.let { value ->
                        val option = question.options.find { it.text == value }
                        if (option != null) {
                            answerPairs.add(QuestionnaireAnswerPair(option.id, null))
                        }
                    }
                }
                QuestionType.YES_NO_SPECIFY -> {
                    // For yes/no with specify
                    val selectedOptionId = answer.selectedOptionIds.firstOrNull()
                    if (selectedOptionId != null) {
                        val option = question.options.find { it.id == selectedOptionId }
                        val customValue = if (option?.hasSpecifyField == true && answer.specifyText?.isNotBlank() == true) {
                            answer.specifyText
                        } else {
                            null
                        }
                        answerPairs.add(QuestionnaireAnswerPair(selectedOptionId, customValue))
                    }
                }
            }
        }
    }
    
    return QuestionnaireAnswers(answerPairs)
}
