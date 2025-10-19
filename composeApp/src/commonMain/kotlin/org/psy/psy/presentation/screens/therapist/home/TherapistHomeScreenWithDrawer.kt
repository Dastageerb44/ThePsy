package org.psy.psy.presentation.screens.therapist.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.koin.compose.koinInject
import org.psy.psy.presentation.components.TherapistDrawerMenu
import org.psy.psy.presentation.screens.auth.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TherapistHomeScreenWithDrawer(
    modifier: Modifier = Modifier,
    navigateTo:(String) -> Unit
) {
    val authViewModel: AuthViewModel = koinInject()
    var showDrawer by remember { mutableStateOf(false) }
    
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Main content
        TherapistHomeScreen(navigateTo = navigateTo) {
            showDrawer = true
        }
        
        // Hamburger menu button - positioned at top right

    }
    
    // Drawer Menu
    if (showDrawer) {
        TherapistDrawerMenu(
            onDismiss = { showDrawer = false },
            navigateTo = navigateTo,
            onLogout = {
                authViewModel.logout()
            }
        )
    }
}