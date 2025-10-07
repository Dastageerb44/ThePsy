package org.psy.psy.presentation.screens.patient.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.psy.psy.presentation.components.PatientDrawerMenu
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientHomeScreenWithDrawer(
    onNavigateToMoodTracker: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToTerms: () -> Unit = {},
    onNavigateToPrivacy: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val authViewModel: AuthViewModel = koinInject()
    var showDrawer by remember { mutableStateOf(false) }
    
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Main content
        PatientHomeScreen(onNavigateToMoodTracker = onNavigateToMoodTracker)
        
        // Hamburger menu button - positioned at top right
        IconButton(
            onClick = { showDrawer = true },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .size(48.dp)
                .background(
                    Color.White,
                    shape = CircleShape
                )
        ) {
            Icon(
                imageVector = Icons.Outlined.Menu,
                contentDescription = "Menu",
                tint = Color(0xFF1F2937),
                modifier = Modifier.size(24.dp)
            )
        }
    }
    
    // Drawer Menu
    if (showDrawer) {
        PatientDrawerMenu(
            onDismiss = { showDrawer = false },
            onNavigateToProfile = onNavigateToProfile,
            onNavigateToTerms = onNavigateToTerms,
            onNavigateToPrivacy = onNavigateToPrivacy,
            onLogout = {
                authViewModel.logout()
                // Navigation is handled automatically in App.kt when currentUser becomes null
            }
        )
    }
}
