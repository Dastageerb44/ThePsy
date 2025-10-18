package org.psy.psy.presentation.screens.patient.matching

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.koin.compose.koinInject
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun TherapistMatchingScreen(
    onMatchingComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val authViewModel: AuthViewModel = koinInject()
    val currentUser by authViewModel.currentUser.collectAsState()
    val uiState by authViewModel.uiState.collectAsState()
    
    // Heartbeat animation
    val infiniteTransition = rememberInfiniteTransition(label = "heartbeat")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )
    
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )
    
    // Start matching process when screen loads
    LaunchedEffect(Unit) {
        // Start the actual matching process
        authViewModel.matchTherapist()
    }
    
    // Listen for matching completion
    LaunchedEffect(uiState.isSignInSuccess) {
        if (uiState.isSignInSuccess) {
            onMatchingComplete()
        }
    }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Heartbeat animation circle
        Box(
            modifier = Modifier
                .size(120.dp)
                .scale(scale)
                .alpha(alpha)
                .background(
                    Color(0xFFE3F2FD),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        PrimaryColor,
                        shape = CircleShape
                    )
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Title
        Text(
            text = "Finding Your Perfect Match",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Subtitle
        Text(
            text = "We're carefully selecting a therapist who best fits your needs and preferences.",
            fontSize = 16.sp,
            color = Color(0xFF6B7280),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            lineHeight = 24.sp
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        // Progress indicator
        if (uiState.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(32.dp),
                color = PrimaryColor
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Status text
        Text(
            text = if (uiState.isLoading) "Matching in progress..." else "Match found!",
            fontSize = 14.sp,
            color = SecondaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
    }
}
