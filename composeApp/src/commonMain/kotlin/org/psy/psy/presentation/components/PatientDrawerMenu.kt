package org.psy.psy.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.PrivacyTip
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.psy.psy.navigation.NavigationScreen
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.logo

@Composable
fun PatientDrawerMenu(
    onDismiss: () -> Unit,
    navigateTo: (String) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .clickable { onDismiss() }
    ) {
        // Drawer content - slides from right
        Surface(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(280.dp)
                .clip(RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp))
                .clickable(enabled = false) { },
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(0.dp)
            ) {
                // Header with close button and logo
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(modifier = Modifier.weight(1f))
                    
                    // Logo
                    Image(
                        painter = painterResource(Res.drawable.logo),
                        contentDescription = "ThePsy Logo",
                        modifier = Modifier.size(48.dp)
                    )
                    
                    Spacer(modifier = Modifier.weight(1f))
                    
                    // Close button
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .background(
                                Color(0xFFF3F4F6),
                                shape = androidx.compose.foundation.shape.CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Close,
                            contentDescription = "Close",
                            tint = Color(0xFF6B7280),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                
                // Divider after header
                Divider(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    color = Color(0xFFE5E7EB)
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Menu options
                DrawerMenuItem(
                    icon = Icons.Outlined.Person,
                    title = "Profile",
                    onClick = {
                        navigateTo(NavigationScreen.PROFILE.route)
                        onDismiss()
                    }
                )

                Divider(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    color = Color(0xFFE5E7EB)
                )

                DrawerMenuItem(
                    icon = Icons.Outlined.Person,
                    title = "Therapists",
                    onClick = {
                        navigateTo(NavigationScreen.THERAPIST_APPLICATION.route)
                        onDismiss()
                    }
                )
                
                Divider(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    color = Color(0xFFE5E7EB)
                )
                
                DrawerMenuItem(
                    icon = Icons.Outlined.Description,
                    title = "Terms and Conditions",
                    onClick = {
                        navigateTo(NavigationScreen.TERMS_AND_CONDITIONS.route)
                        onDismiss()
                    }
                )
                
                Divider(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    color = Color(0xFFE5E7EB)
                )
                
                DrawerMenuItem(
                    icon = Icons.Outlined.PrivacyTip,
                    title = "Privacy Policy",
                    onClick = {
                        navigateTo(NavigationScreen.PRIVACY_POLICY.route)
                        onDismiss()
                    }
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Logout button at bottom
                Button(
                    onClick = {
                        onLogout()
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryColor
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Log Out",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
            }
        }
    }
}

@Composable
private fun DrawerMenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 16.dp, horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = PrimaryColor,
            modifier = Modifier.size(24.dp)
        )
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1F2937),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
    }
}




