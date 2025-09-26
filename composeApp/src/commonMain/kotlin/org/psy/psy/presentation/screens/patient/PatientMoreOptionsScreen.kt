package org.psy.psy.presentation.screens.patient

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.more_about
import psycmp.composeapp.generated.resources.more_help
import psycmp.composeapp.generated.resources.more_logout
import psycmp.composeapp.generated.resources.more_options_title
import psycmp.composeapp.generated.resources.more_profile
import psycmp.composeapp.generated.resources.more_settings
import psycmp.composeapp.generated.resources.nav_mood_tracker

data class MoreOption(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@Composable
fun PatientMoreOptionsScreen(
    onNavigateToProfile: () -> Unit,
    onNavigateToMoodTracker: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToHelp: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val moreOptions = listOf(
        MoreOption(
            title = stringResource(Res.string.more_profile),
            icon = Icons.Outlined.Person,
            onClick = onNavigateToProfile
        ),
        MoreOption(
            title = stringResource(Res.string.nav_mood_tracker),
            icon = Icons.Outlined.Mood,
            onClick = onNavigateToMoodTracker
        ),
        MoreOption(
            title = stringResource(Res.string.more_settings),
            icon = Icons.Outlined.Settings,
            onClick = onNavigateToSettings
        ),
        MoreOption(
            title = stringResource(Res.string.more_help),
            icon = Icons.Outlined.Help,
            onClick = onNavigateToHelp
        ),
        MoreOption(
            title = stringResource(Res.string.more_about),
            icon = Icons.Outlined.Info,
            onClick = onNavigateToAbout
        ),
        MoreOption(
            title = stringResource(Res.string.more_logout),
            icon = Icons.Outlined.Logout,
            onClick = onLogout
        )
    )
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Header
        Text(
            text = stringResource(Res.string.more_options_title),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Options list
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            moreOptions.forEach { option ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { option.onClick() },
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = option.icon,
                            contentDescription = option.title,
                            tint = if (option.title == stringResource(Res.string.more_logout)) 
                                Color(0xFFDC2626) else PrimaryColor,
                            modifier = Modifier.size(24.dp)
                        )
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Text(
                            text = option.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (option.title == stringResource(Res.string.more_logout)) 
                                Color(0xFFDC2626) else Color(0xFF1F2937),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        Spacer(modifier = Modifier.weight(1f))
                        
                        Icon(
                            imageVector = Icons.Outlined.ChevronRight,
                            contentDescription = "Navigate",
                            tint = Color(0xFF9CA3AF),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // App info
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "PsyCMp",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryColor,
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = "Version 1.0.0",
                    fontSize = 14.sp,
                    color = Color(0xFF6B7280),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Your mental health companion",
                    fontSize = 12.sp,
                    color = Color(0xFF9CA3AF),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
    }
}
