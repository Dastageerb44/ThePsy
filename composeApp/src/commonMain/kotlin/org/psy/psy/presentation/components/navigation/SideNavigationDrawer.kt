package org.psy.psy.presentation.components.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun SideNavigationDrawer(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val navigationItems = listOf(
        NavigationItem("home", "Home", Icons.Outlined.Home),
        NavigationItem("calendar", "Calendar", Icons.Outlined.DateRange),
        NavigationItem("message", "Message", Icons.Outlined.Message),
        NavigationItem("notification", "Notification", Icons.Outlined.Notifications),
        NavigationItem("mood_tracker", "Mood Tracker", Icons.Outlined.Mood)
    )

    Column(
        modifier = modifier
            .width(260.dp)
            .fillMaxHeight()
            .background(Color.White)
            .padding(0.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Modern header with subtle border
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Logo with modern styling
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            PrimaryColor,
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "P",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Text(
                    text = "PsyCMp",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1F2937),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
        
        // Divider
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color(0xFFE5E7EB))
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Navigation items with modern design
        Column(
            modifier = Modifier.padding(horizontal = 12.dp)
        ) {
            navigationItems.forEach { item ->
                val isSelected = currentRoute == item.route
                
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigate(item.route) }
                        .background(
                            color = if (isSelected) Color(0xFFF3F4F6) else Color.Transparent,
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = "",
                            tint = if (isSelected) PrimaryColor else Color(0xFF6B7280),
                            modifier = Modifier.size(22.dp)
                        )
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Text(
                            text = item.title,
                            fontSize = 15.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            color = if (isSelected) PrimaryColor else Color(0xFF6B7280),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        if (isSelected) {
                            Spacer(modifier = Modifier.weight(1f))
                            
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(
                                        PrimaryColor,
                                        shape = androidx.compose.foundation.shape.CircleShape
                                    )
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Modern footer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = "v1.0.0",
                fontSize = 12.sp,
                color = Color(0xFF9CA3AF),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
        }
    }
}
