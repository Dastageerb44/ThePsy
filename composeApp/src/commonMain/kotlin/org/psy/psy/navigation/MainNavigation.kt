package org.psy.psy.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import org.koin.compose.koinInject
import org.psy.psy.data.models.UserRole
import org.psy.psy.presentation.components.navigation.*
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.patient.*
import org.psy.psy.presentation.screens.therapist.*
import org.psy.psy.presentation.screens.admin.*
import org.psy.psy.presentation.screens.chat.ConsultationRoomScreen
import org.psy.psy.presentation.screens.TermsScreen
import org.psy.psy.presentation.screens.PrivacyScreen
import org.psy.psy.domain.model.User
import org.psy.psy.ui.theme.PsyCMpTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val authViewModel: AuthViewModel = koinInject()
    val currentUser by authViewModel.currentUser.collectAsState()
    val currentRole = currentUser?.role
    
    // Get current route for bottom navigation
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ""
    
    PsyCMpTheme {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            bottomBar = {
                // Show bottom navigation based on role and current route
                when {
                    currentRole == UserRole.PATIENT && shouldShowPatientBottomNav(currentRoute) -> {
                        PatientBottomNavigationBar(
                            currentRoute = currentRoute,
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                    currentRole == UserRole.THERAPIST && shouldShowTherapistBottomNav(currentRoute) -> {
                        TherapistBottomNavigationBar(
                            currentRoute = currentRoute,
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                    currentRole == UserRole.ADMIN && shouldShowAdminBottomNav(currentRoute) -> {
                        AdminBottomNavigationBar(
                            currentRoute = currentRoute,
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                }
            }
        ) { paddingValues ->
            // Determine start destination based on user role
            val startDestination = when (currentRole) {
                UserRole.PATIENT -> NavigationScreen.PATIENT_HOME.route
                UserRole.THERAPIST -> NavigationScreen.THERAPIST_DASHBOARD.route
                UserRole.ADMIN -> NavigationScreen.ADMIN_DASHBOARD.route
                null -> NavigationScreen.PATIENT_HOME.route // Default fallback
            }
            
            NavHost(
                navController = navController,
                startDestination = startDestination,
                modifier = Modifier.padding(paddingValues)
            ) {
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
                    // Navigate directly to chat room for patients
                    val assignedTherapist = currentUser?.assignedTherapist
                    if (assignedTherapist != null) {
                        ConsultationRoomScreen(
                            chatRoomId = "room_${currentUser?.uid}_$assignedTherapist",
                            otherParticipant = User(
                                uid = assignedTherapist,
                                email = "therapist@example.com",
                                displayName = "Dr. Emily Smith",
                                role = UserRole.THERAPIST
                            ),
                            onBackClick = { navController.navigate(NavigationScreen.PATIENT_HOME.route) }
                        )
                    } else {
                        // Show no therapist assigned message
                        PatientHomeScreenWithDrawer() // Fallback
                    }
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
            }
        }
    }
}

// Bottom navigation visibility logic
private fun shouldShowPatientBottomNav(currentRoute: String): Boolean {
    return currentRoute in listOf(
        NavigationScreen.PATIENT_HOME.route,
        NavigationScreen.PATIENT_CALENDAR.route,
        NavigationScreen.PATIENT_CHAT.route,
        NavigationScreen.PATIENT_NOTIFICATION.route
    )
}

private fun shouldShowTherapistBottomNav(currentRoute: String): Boolean {
    return currentRoute in listOf(
        NavigationScreen.THERAPIST_DASHBOARD.route,
        NavigationScreen.THERAPIST_SESSIONS.route,
        NavigationScreen.THERAPIST_CHATS.route,
        NavigationScreen.THERAPIST_NOTIFICATION.route
    )
}

private fun shouldShowAdminBottomNav(currentRoute: String): Boolean {
    return currentRoute in listOf(
        NavigationScreen.ADMIN_DASHBOARD.route,
        NavigationScreen.ADMIN_USERS.route,
        NavigationScreen.ADMIN_ANALYTICS.route,
        NavigationScreen.ADMIN_SETTINGS.route
    )
}
