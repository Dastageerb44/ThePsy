package org.psy.psy.presentation.screens.patient

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Schedule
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
import org.jetbrains.compose.resources.Font
import org.psy.psy.domain.model.User
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.therapist_img

@Composable
fun PatientHomeScreen(
    onNavigateToMoodTracker: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val authViewModel: AuthViewModel = koinInject()
    val currentUser by authViewModel.currentUser.collectAsState()
    var assignedTherapist by remember { mutableStateOf<User?>(null) }
    
    // Load assigned therapist data
    LaunchedEffect(currentUser?.assignedTherapist) {
        currentUser?.assignedTherapist?.let { therapistId ->
            // TODO: Load therapist data from Firestore and cache locally
            // For now, we'll use mock data
            assignedTherapist = User(
                uid = therapistId,
                email = "emily.smith@therapy.com",
                displayName = "Dr. Emily Smith",
                role = org.psy.psy.data.models.UserRole.THERAPIST,
                phoneNumber = "+1-555-0123",
                gender = "Female"
            )
        }
    }
    
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Main content with gradient background
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top gradient section with therapist info
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFCCFBF1), // teal-100
                                Color(0xFFB2F5EA), // teal-200
                                Color(0xFFBFDBFE)  // blue-200
                            )
                        )
                    )
                    .padding(24.dp)
            ) {
                Column {
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    // Therapist info section
                    Column {
                        Text(
                            text = "Matched therapist",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF0F766E), // teal-700
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        Text(
                            text = assignedTherapist?.displayName ?: "Dr. Emily Smith",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1F2937), // gray-800
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        Text(
                            text = "Anxiety & Depression",
                            fontSize = 14.sp,
                            color = Color(0xFF0F766E), // teal-700
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Rating section
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "4.5",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF374151), // gray-700
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        Spacer(modifier = Modifier.width(4.dp))
                        
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "Star rating",
                            tint = Color(0xFFFCD34D), // yellow-400
                            modifier = Modifier.size(16.dp)
                        )
                        
                        Spacer(modifier = Modifier.width(4.dp))
                        
                        Text(
                            text = "(238)",
                            fontSize = 14.sp,
                            color = Color(0xFF6B7280), // gray-600
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Doctor avatar
                    Image(
                        painter = painterResource(Res.drawable.therapist_img),
                        contentDescription = "Therapist",
                        modifier = Modifier
                            .size(144.dp)
                            .align(Alignment.End)
                            .clip(RoundedCornerShape(72.dp)),
                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // View Profile button
                    Button(
                        onClick = { /* TODO: Navigate to therapist profile */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(20.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Text(
                            text = "View Profile",
                            color = Color(0xFF0F766E), // teal-600
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        Spacer(modifier = Modifier.width(8.dp))
                        
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowRight,
                            contentDescription = "Arrow",
                            tint = Color(0xFF0F766E),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(96.dp)) // Space for overlapping card
                }
            }
            
            // Bottom white card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-96).dp)
                    .padding(horizontal = 24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Spacer(modifier = Modifier.height(96.dp)) // Account for overlap
                    
                    // Greeting section
                    Column {
                        Text(
                            text = "Hi, ${currentUser?.displayName?.split(" ")?.get(0) ?: "Mary"}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1F2937), // gray-800
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        Text(
                            text = "Hope you are doing great!",
                            fontSize = 14.sp,
                            color = Color(0xFF6B7280), // gray-600
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Upcoming appointment card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFB2F5EA) // teal-200
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Upcoming Appointment",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF1F2937), // gray-800
                                    fontFamily = FontFamily(Font(Res.font.Inter))
                                )
                                
                                Icon(
                                    imageVector = Icons.Outlined.Notifications,
                                    contentDescription = "Notification",
                                    tint = Color(0xFF374151), // gray-700
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CalendarToday,
                                    contentDescription = "Calendar",
                                    tint = Color(0xFF374151),
                                    modifier = Modifier.size(16.dp)
                                )
                                
                                Spacer(modifier = Modifier.width(8.dp))
                                
                                Text(
                                    text = "Wed, 7 June 2025",
                                    fontSize = 14.sp,
                                    color = Color(0xFF374151),
                                    fontFamily = FontFamily(Font(Res.font.Inter))
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Schedule,
                                        contentDescription = "Time",
                                        tint = Color(0xFF374151),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    
                                    Spacer(modifier = Modifier.width(8.dp))
                                    
                                    Text(
                                        text = "10:30 am - 11:30 am",
                                        fontSize = 14.sp,
                                        color = Color(0xFF374151),
                                        fontFamily = FontFamily(Font(Res.font.Inter))
                                    )
                                }
                                
                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color.White.copy(alpha = 0.7f)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = "Consultation Room",
                                        fontSize = 12.sp,
                                        color = Color(0xFF374151),
                                        fontWeight = FontWeight.Medium,
                                        fontFamily = FontFamily(Font(Res.font.Inter)),
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Action cards grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Daily Mood Check-In card
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onNavigateToMoodTracker() },
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFCF9F2) // amber-50
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "Daily\nMood\nCheck-In",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF374151), // gray-700
                                        fontFamily = FontFamily(Font(Res.font.Inter))
                                    )
                                    
                                    Icon(
                                        imageVector = Icons.Filled.KeyboardArrowRight,
                                        contentDescription = "Arrow",
                                        tint = Color(0xFF9CA3AF), // gray-400
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                Text(
                                    text = "Log how you feel today with fun given emojis",
                                    fontSize = 12.sp,
                                    color = Color(0xFF9CA3AF), // gray-400
                                    lineHeight = 16.sp,
                                    fontFamily = FontFamily(Font(Res.font.Inter))
                                )
                            }
                        }
                        
                        // Daily Journaling Practice card
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { /* TODO: Navigate to journaling */ },
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFCF9F2) // amber-50
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "Daily\nJournaling\nPractice",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF374151), // gray-700
                                        fontFamily = FontFamily(Font(Res.font.Inter))
                                    )
                                    
                                    Icon(
                                        imageVector = Icons.Filled.KeyboardArrowRight,
                                        contentDescription = "Arrow",
                                        tint = Color(0xFF9CA3AF), // gray-400
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                Text(
                                    text = "Everyday journaling Small steps, deep impact",
                                    fontSize = 12.sp,
                                    color = Color(0xFF9CA3AF), // gray-400
                                    lineHeight = 16.sp,
                                    fontFamily = FontFamily(Font(Res.font.Inter))
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}