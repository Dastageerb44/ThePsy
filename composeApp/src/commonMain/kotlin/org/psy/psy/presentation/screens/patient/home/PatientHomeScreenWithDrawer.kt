package org.psy.psy.presentation.screens.patient.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PrivacyTip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import org.koin.compose.koinInject
import org.psy.psy.navigation.NavigationScreen
import org.psy.psy.presentation.components.DrawerMenu
import org.psy.psy.presentation.components.DrawerMenuItemData
import org.psy.psy.presentation.screens.auth.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientHomeScreenWithDrawer(
    modifier: Modifier = Modifier,
    navigateTo:(String) -> Unit
) {
    val authViewModel: AuthViewModel = koinInject()
    var showDrawer = remember { mutableStateOf(false) }

    val patientMenuItems = listOf(
        DrawerMenuItemData("Profile", Icons.Outlined.Person, NavigationScreen.PROFILE.route),
        DrawerMenuItemData("Therapists", Icons.Outlined.Person, NavigationScreen.THERAPIST_APPLICATION.route),
        DrawerMenuItemData("Terms & Conditions", Icons.Outlined.Description, NavigationScreen.TERMS_AND_CONDITIONS.route),
        DrawerMenuItemData("Privacy Policy", Icons.Outlined.PrivacyTip, NavigationScreen.PRIVACY_POLICY.route)
    )
    
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Main content
        PatientHomeScreen(navigateTo = navigateTo) {
            showDrawer.value = true
        }
        
        // Hamburger menu button - positioned at top right

    }
    
    // Drawer Menu
    if (showDrawer.value) {
        DrawerMenu(
            onDismiss = { showDrawer.value = false },
            navigateTo = navigateTo,
            onLogout = {
                authViewModel.logout()
            },
            menuItems = patientMenuItems
        )
    }
}
