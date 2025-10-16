package org.psy.psy.presentation.components.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.ic_calendar
import psycmp.composeapp.generated.resources.ic_home
import psycmp.composeapp.generated.resources.ic_message
import psycmp.composeapp.generated.resources.ic_notification

@Composable
fun PatientBottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val navigationItems = listOf(
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.PATIENT_HOME.route, "Home",
            Res.drawable.ic_home
        ),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.PATIENT_CALENDAR.route, "Calendar",
            Res.drawable.ic_calendar),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.CONSULTATION_ROOM.route, "Chat",
            Res.drawable.ic_message),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.PATIENT_NOTIFICATION.route, "Notification",
            Res.drawable.ic_notification)
    )

    CustomBottomNavigation(
        items = navigationItems,
        currentRoute = currentRoute,
        onNavigate = onNavigate,
        modifier = modifier
    )
}
