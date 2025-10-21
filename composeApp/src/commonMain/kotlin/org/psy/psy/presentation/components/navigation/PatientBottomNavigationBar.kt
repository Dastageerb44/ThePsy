package org.psy.psy.presentation.components.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.ic_calendar
import psycmp.composeapp.generated.resources.ic_home
import psycmp.composeapp.generated.resources.ic_message
import psycmp.composeapp.generated.resources.ic_notification
import psycmp.composeapp.generated.resources.ic_people

data class BottomNavigationItem(
    val route: String,
    val label: String,
    val icon: DrawableResource
)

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
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.NOTIFICATION.route, "Notification",
            Res.drawable.ic_notification)
    )

    CustomBottomNavigation(
        items = navigationItems,
        currentRoute = currentRoute,
        onNavigate = onNavigate,
        modifier = modifier
    )
}


@Composable
fun TherapistBottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val navigationItems = listOf(
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_HOME_SCREEN.route, "Home", Res.drawable.ic_home),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_SESSIONS.route, "Sessions", Res.drawable.ic_people),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.THERAPIST_CHATS.route, "Chats", Res.drawable.ic_message),
        BottomNavigationItem(org.psy.psy.navigation.NavigationScreen.NOTIFICATION.route, "Notification", Res.drawable.ic_notification)
    )

    CustomBottomNavigation(
        items = navigationItems,
        currentRoute = currentRoute,
        onNavigate = onNavigate,
        modifier = modifier
    )
}


@Composable
fun CustomBottomNavigation(
    items: List<BottomNavigationItem>,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .shadow(elevation = 12.dp)
            .background(Color.White),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->
            val isSelected = currentRoute == item.route
            val backgroundColor = if (isSelected) PrimaryColor else Color.White
            val iconColor = if (isSelected) Color.White else Color(0xff827D7D)

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(backgroundColor)
                    .clickable { onNavigate(item.route) },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(item.icon),
                    contentDescription = item.label,
                    colorFilter = ColorFilter.tint(iconColor),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
