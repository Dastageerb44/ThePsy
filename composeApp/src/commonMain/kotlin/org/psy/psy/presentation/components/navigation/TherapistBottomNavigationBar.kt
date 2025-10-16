package org.psy.psy.presentation.components.navigation


import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.ic_home
import psycmp.composeapp.generated.resources.ic_message
import psycmp.composeapp.generated.resources.ic_notification
import psycmp.composeapp.generated.resources.ic_people


@Composable
fun TherapistBottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val navigationItems = listOf(
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_DASHBOARD.route, "Dashboard", Res.drawable.ic_home),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_SESSIONS.route, "Sessions", Res.drawable.ic_people),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_CHATS.route, "Chats", Res.drawable.ic_message),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_NOTIFICATION.route, "Notification", Res.drawable.ic_notification)
    )

    CustomBottomNavigation(
        items = navigationItems,
        currentRoute = currentRoute,
        onNavigate = onNavigate,
        modifier = modifier
    )
}
