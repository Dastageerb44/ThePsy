package org.psy.psy.presentation.screens.patient.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import org.psy.psy.ui.theme.PrimaryColor
import coil3.compose.AsyncImage
import org.jetbrains.compose.resources.Font
import org.psy.psy.navigation.NavigationScreen
import org.psy.psy.ui.theme.SecondaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import org.koin.compose.koinInject
import org.psy.psy.utils.TimeProvider
val colorTextSlightlyFaded = Color(0xFF59A2AC)
val colorPhqTitle = Color(0xFF3A8F9B)

val gradientStart = Color(0xFF92C7CF)
val gradientEnd = Color(0xFFAAD7D9)

val cardBackgroundLight = Color(0xFFFCF9F2)
val cardBackgroundMedium = Color(0xFFAAD7D9)

val textOnDark = Color.White
val textOnDarkFaded = Color.White.copy(alpha = 0.8f)



@Composable
fun PatientHomeScreen(
    modifier: Modifier = Modifier,
    navigateTo: (String) -> Unit,
    showDrawer: () -> Unit = {},
) {
    val viewModel: PatientHomeViewModel = koinInject()
    val uiState  = viewModel.uiState.collectAsState().value

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                // --- Top Gradient Section ---
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color(0xff66AAD7D9),
                            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                        )
                        .padding(start = 24.dp, end = 24.dp, top = 32.dp, bottom = 90.dp)
                ) {
                    // --- Header ---
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text("Matched therapist",
                                fontFamily = FontFamily(Font(Res.font.Inter)),
                                color = SecondaryColor, fontSize = 14.sp)
                            Text(
                                "Dr. ${uiState.therapist?.displayName}",
                                color = SecondaryColor,
                                fontSize = 24.sp,
                                fontFamily = FontFamily(Font(Res.font.Inter)),
                                fontWeight = FontWeight.Bold
                            )
                            Text("Anxiety & Depression",
                                fontFamily = FontFamily(Font(Res.font.Inter)),
                                color = SecondaryColor, fontSize = 14.sp)
                        }
//                        IconButton(onClick = { /*TODO*/ }) {
//                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = textOnDark)
//                        }
//

                        IconButton(
                            onClick = { showDrawer() },
                            modifier = Modifier
                                .padding(top = 8.dp, end = 8.dp)
                                .size(48.dp)
                                .background(
                                    Color.White,
                                    shape = CircleShape
                                )
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Menu,
                                contentDescription = "Menu",
                                tint = Color(0xFF1F2937),
                                modifier = Modifier.size(24.dp)
                            )
                        }

                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // --- Rating ---
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "4.5",
                            color = SecondaryColor,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily(Font(Res.font.Inter)),
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = "Rating",

                            tint = Color(0xFFFFCE31),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("(238)", color = SecondaryColor, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // --- View Profile Button ---

                    Row(modifier = Modifier
                        .width(80.dp)
                        .height(50.dp)
                        .background(color = Color.White,
                        shape = CircleShape)
                        .border(color = PrimaryColor, shape = CircleShape, width = 1.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text("View Profile", color = PrimaryColor,
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(Res.font.Inter)),
                            fontWeight = FontWeight.Medium)
                        Spacer(modifier = Modifier.width(12.dp))
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(PrimaryColor, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowForwardIos,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))

                    }

                }

                // --- Doctor Image ---
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
                    contentDescription = "Dr. Emily Smith",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 100.dp, end = 24.dp)
                        .size(128.dp)
                        .clip(CircleShape)
                        .border(4.dp, Color.White, CircleShape)
                )

                // --- Bottom Content Card ---
                Column(
                    modifier = Modifier
                        .padding(top = 280.dp) // Pushes card down
                        .background(
                            Color.White,
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(horizontal = 24.dp, vertical = 16.dp)
                    // .shadow(elevation = 16.dp, shape = RoundedCornerShape(24.dp))
                    // .padding(24.dp)
                ) {
                    GreetingSection()
                    Spacer(modifier = Modifier.height(24.dp))
                   // UpcomingAppointmentCard()
                   // Spacer(modifier = Modifier.height(24.dp))
                    ActionCards(navigateTo)
                    Spacer(modifier = Modifier.height(16.dp))
                    SelfCareCard(navigateTo)
                    Spacer(modifier = Modifier.height(16.dp))
                    val showPhqCard = uiState.currentUser?.patientDetails?.lastPhqTaken?.let { it.seconds < TimeProvider.currentTimeMillis() / 1000 - 2592000 } ?: true
                    if (showPhqCard) {
                        PhqCard(navigateTo)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    TodaysTipCard()
                }
            }
        }
    }
}


@Composable
fun GreetingSection() {
    Column {
        Text("Hi, Mary", color = PrimaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Text("Hope you are doing great!",
            fontFamily = FontFamily(Font(Res.font.Inter)),
            color = PrimaryColor, fontSize = 16.sp)
    }
}

@Composable
fun UpcomingAppointmentCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundMedium),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text("Upcoming Appointment",
                    color = textOnDark,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                    fontWeight = FontWeight.SemiBold)
                Icon(
                    Icons.Default.Notifications,
                    contentDescription = "Reminder Bell",
                    tint = textOnDark
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                InfoIcon(icon = Icons.Default.CalendarToday)
                Spacer(modifier = Modifier.width(12.dp))
                Text("Wed, 7 June 2025", color = textOnDark, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InfoIcon(icon = Icons.Default.AccessTime)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("10:30 am - 11:30 am", color = textOnDark, fontSize = 14.sp)
                }
                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    border = BorderStroke(1.dp, cardBackgroundMedium),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        "Consultation Room",
                        color = cardBackgroundMedium,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ActionCards(navigateTo:(String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ActionCard(
            title = "Daily\nMood\nCheck-In",
            subtitle = "Log how you feel today with fun given emojis",
            modifier = Modifier
                .clickable {
                    navigateTo(NavigationScreen.PATIENT_MOOD_TRACKER.route)
                }
                .weight(1f)
        )
                    ActionCard(
                        title = "Daily\nJournaling\nPractice",
                        subtitle = "Everyday journaling Small steps, deep impact",
                        modifier = Modifier
                            .clickable {
                                navigateTo(NavigationScreen.PATIENT_JOURNAL_TRACKER.route)
                            }
                            .weight(1f)
                    )    }
}

@Composable
fun ActionCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundLight),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    title,
                    color = PrimaryColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    lineHeight = 18.sp
                )
                Icon(
                    Icons.AutoMirrored.Filled.ArrowForwardIos,
                    contentDescription = null,
                    tint = Color.LightGray,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(subtitle, color = Color.Gray, fontSize = 12.sp, lineHeight = 16.sp)
        }
    }
}

@Composable
fun SelfCareCard(navigateTo: (String) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundMedium),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                "Self-Care Evaluation",
                color = textOnDark,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Assess your daily routines and emotional balance to support healthier habits",
                color = textOnDark,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = {
                    navigateTo(NavigationScreen.SELF_CARE_ASSESSMENT.route)
                },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                border = BorderStroke(1.dp, cardBackgroundMedium),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
            ) {
                Text(
                    "Start Questionnaire",
                    color = cardBackgroundMedium,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun PhqCard(navigateTo: (String) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundLight)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                "PHQ- Patient Health Questionarie",
                color = colorPhqTitle,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Take a short questionarie to help you reflect and let us support you better.",
                color = colorTextSlightlyFaded,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = { navigateTo(NavigationScreen.PHQ_SCREEN.route) },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = cardBackgroundMedium),
                border = BorderStroke(1.dp, Color.White),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    "Start Questionarie",
                    color = textOnDark,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun TodaysTipCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundMedium),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    "Today's Tip",
                    color = textOnDark,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Icon(
                    Icons.Outlined.Lightbulb,
                    contentDescription = "Tip",
                    tint = textOnDark,
                    modifier = Modifier.size(32.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Take a 10-minute break. Breathe deeply, unplug, and reset. Even small pauses help calm the mind.",
                color = textOnDark,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
        }
    }
}


@Composable
private fun InfoIcon(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .background(Color.White.copy(alpha = 0.2f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = textOnDark, modifier = Modifier.size(16.dp))
    }
}

