package org.psy.psy.presentation.screens.patient

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun PatientNotificationScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Notifications",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Stay updated with your therapy journey",
            fontSize = 16.sp,
            color = Color(0xFF6B7280),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB))
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Recent Notifications",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1F2937),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "No notifications yet",
                    fontSize = 14.sp,
                    color = Color(0xFF6B7280),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
    }
}
