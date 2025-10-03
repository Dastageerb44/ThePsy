package org.psy.psy.presentation.components.navigation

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
import org.psy.psy.ui.theme.PrimaryColor

data class TherapistNavigationItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

@Composable
fun TherapistBottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val navigationItems = listOf(
        TherapistNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_DASHBOARD.route, "Dashboard", Icons.Outlined.Dashboard),
        TherapistNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_SESSIONS.route, "Sessions", Icons.Outlined.Event),
        TherapistNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_CHATS.route, "Chats", Icons.Filled.Chat),
        TherapistNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_NOTIFICATION.route, "Notification", Icons.Outlined.Notifications)
    )

    NavigationBar(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp),
        containerColor = Color.White,
        tonalElevation = 4.dp
    ) {
        navigationItems.forEach { item ->
            val isSelected = currentRoute == item.route
            
            NavigationBarItem(
                icon = {
                    if (isSelected) {
                        // Active state - white icon on colored background
                        Box(
                            modifier = Modifier
                                .size(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = "",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    } else {
                        // Inactive state - outlined icon
                        Icon(
                            imageVector = item.icon,
                            contentDescription = "",
                            tint = Color(0xFF6B7280),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                label = null, // No labels for cleaner look
                selected = isSelected,
                onClick = { onNavigate(item.route) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = Color(0xFF6B7280),
                    indicatorColor = PrimaryColor
                )
            )
        }
    }
}
