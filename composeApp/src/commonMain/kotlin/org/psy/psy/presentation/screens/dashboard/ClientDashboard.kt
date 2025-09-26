package org.psy.psy.presentation.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.presentation.components.UserProfileCircle
import org.psy.psy.presentation.components.navigation.AdaptiveNavigation
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.patient.*
import org.psy.psy.presentation.screens.patient.mood_tracker.PatientMoodTrackerScreen
import org.psy.psy.presentation.screens.patient.mood_tracker.MoodTrackerViewModel
import org.koin.compose.koinInject
import org.psy.psy.presentation.screens.patient.PatientMoreOptionsScreen
import org.psy.psy.ui.theme.PsyCMpTheme
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientDashboard(
    authViewModel: AuthViewModel,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentRoute by remember { mutableStateOf("home") }
    var showProfile by remember { mutableStateOf(false) }
    var showMoodTracker by remember { mutableStateOf(false) }
    val currentUser by authViewModel.currentUser.collectAsState()

    PsyCMpTheme {
        Surface(
            modifier = modifier.fillMaxSize(),
            color = Color(0xFFF9FAFB)
        ) {
            AdaptiveNavigation(
                currentRoute = currentRoute,
                onNavigate = { route -> currentRoute = route }
            ) {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Modern Top App Bar
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        shadowElevation = 1.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(64.dp)
                                .padding(horizontal = 20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Title section
                            Column {
                                Text(
                                    text = when (currentRoute) {
                                        "home" -> "Home"
                                        "calendar" -> "Calendar"
                                        "message" -> "Messages"
                                        "notification" -> "Notifications"
                                        "mood_tracker" -> "Mood Tracker"
                                        "more" -> "More Options"
                                        else -> "Dashboard"
                                    },
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1F2937),
                                    fontFamily = FontFamily(Font(Res.font.Inter))
                                )
                                Text(
                                    text = "Welcome back, ${currentUser?.displayName ?: "User"}",
                                    fontSize = 14.sp,
                                    color = Color(0xFF6B7280),
                                    fontFamily = FontFamily(Font(Res.font.Inter))
                                )
                            }
                            
                            // Actions section
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                UserProfileCircle(
                                    user = currentUser,
                                    onClick = { showProfile = true },
                                    size = 36
                                )
                                
                                Spacer(modifier = Modifier.width(12.dp))
                                
                                IconButton(
                                    onClick = {
                                        authViewModel.logout()
                                        onNavigateToLogin()
                                    },
                                    modifier = Modifier
                                        .size(40.dp)
                                        .background(
                                            Color(0xFFF3F4F6),
                                            shape = androidx.compose.foundation.shape.CircleShape
                                        )
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Logout,
                                        contentDescription = "Logout",
                                        tint = Color(0xFF6B7280),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                    
                    // Main Content Area
                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        when (currentRoute) {
                            "home" -> PatientHomeScreen()
                            "calendar" -> PatientCalendarScreen()
                            "message" -> PatientMessageScreen()
                            "notification" -> PatientNotificationScreen()
                            "mood_tracker" -> PatientMoodTrackerScreen()
                            "more" -> PatientMoreOptionsScreen(
                                onNavigateToProfile = { showProfile = true },
                                onNavigateToMoodTracker = { showMoodTracker = true },
                                onNavigateToSettings = { /* TODO: Implement settings */ },
                                onNavigateToHelp = { /* TODO: Implement help */ },
                                onNavigateToAbout = { /* TODO: Implement about */ },
                                onLogout = {
                                    authViewModel.logout()
                                    onNavigateToLogin()
                                }
                            )
                            else -> PatientHomeScreen()
                        }
                    }
                }
            }
        }
    }
    
    // Profile Screen Dialog
    if (showProfile) {
        AlertDialog(
            onDismissRequest = { showProfile = false },
            title = {
                Text(
                    text = "Profile",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            },
            text = {
                PatientProfileScreen(
                    user = currentUser,
                    onEditProfile = {
                        // TODO: Implement edit profile functionality
                        showProfile = false
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { showProfile = false }
                ) {
                    Text(
                        text = "Close",
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
            }
        )
    }
    
    // Mood Tracker Dialog
    if (showMoodTracker) {
        AlertDialog(
            onDismissRequest = { showMoodTracker = false },
            title = {
                Text(
                    text = "Mood Tracker",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            },
            text = {
                PatientMoodTrackerScreen()
            },
            confirmButton = {
                TextButton(
                    onClick = { showMoodTracker = false }
                ) {
                    Text(
                        text = "Close",
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
            }
        )
    }
}