package org.psy.psy.presentation.screens.therapist.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.filled.CalendarViewDay
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.rememberAsyncImagePainter
import org.koin.compose.koinInject
import org.psy.psy.presentation.components.ProfileImage
import org.psy.psy.ui.theme.BackgroundColor
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor

import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.draw.shadow
import org.psy.psy.navigation.NavigationScreen
import androidx.compose.ui.text.font.FontFamily
import org.jetbrains.compose.resources.Font
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun TherapistHomeScreen(
    navigateTo: (String) -> Unit,
    onDrawerOpen: () -> Unit
) {

    val viewModel: TherapistHomeViewModel = koinInject()
    val uiState by viewModel.uiState.collectAsState()

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(PrimaryColor, BackgroundColor)
    )

    LaunchedEffect(Unit) {
        viewModel.getCurrentUser()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xF8F6ED).copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header Section
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(0.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Transparent
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = PrimaryColor
                        )
                        .padding(16.dp)
                ) {
                    Column {
                        // Top Row with Profile and Icons
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            // Profile Image
                            ProfileImage(
                                imageUrl = uiState.currentUser?.profilePicture,
                                fullName = "Dr. "+uiState.currentUser?.displayName?:"",
                                size = 35.dp,
                                modifier = Modifier
                                    .background(Color.White, CircleShape)
                                    .padding(4.dp)
                                    .clip(CircleShape)
                            )

                            // Action Icons
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {


                                IconButton(
                                    onClick = { onDrawerOpen() },
                                    modifier = Modifier
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = "Menu",
                                        tint = Color.White
                                    )
                                }
                            }
                        }

                        // Greeting
                        Text(
                            text = "Hi, ${"Dr. "+uiState.currentUser?.displayName?:""}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Text(
                            text = "Hope you are doing well.",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.9f),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Upcoming Appointment Card
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    // Patient Image

                                    ProfileImage("", "Mary Smith", modifier = Modifier, 64.dp, PrimaryColor)

                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "Mary Smith",
                                                fontWeight = FontWeight.SemiBold,
                                                fontSize = 16.sp,
                                                fontFamily = FontFamily(Font(Res.font.Inter))
                                            )
                                            Surface(
                                                shape = RoundedCornerShape(12.dp),
                                                color = Color(0xff66AAD7D9)
                                            ) {
                                                Text(
                                                    text = "UPCOMING",
                                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                                    fontSize = 11.sp,
                                                    color = SecondaryColor,
                                                    fontWeight = FontWeight.Medium,
                                                    fontFamily = FontFamily(Font(Res.font.Inter))
                                                )
                                            }
                                        }
                                        Text(
                                            text = "Anxiety, Depression",
                                            fontSize = 13.sp,
                                            color = Color.Gray,
                                            modifier = Modifier.padding(top = 4.dp),
                                            fontFamily = FontFamily(Font(Res.font.Inter))
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedButton(
                                        onClick = { },
                                        shape = RoundedCornerShape(24.dp),
                                        colors = ButtonDefaults.outlinedButtonColors(
                                            containerColor = Color(0xff66AAD7D9),
                                            contentColor = SecondaryColor
                                        ),
                                        border = ButtonDefaults.outlinedButtonBorder.copy(
                                            brush = Brush.linearGradient(listOf(PrimaryColor, PrimaryColor))
                                        )
                                    ) {
                                        Text("Consultation Room", fontSize = 13.sp, fontFamily = FontFamily(Font(Res.font.Inter)))
                                    }

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Schedule,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp),
                                            tint = Color.Gray
                                        )
                                        Text(
                                            text = "10:30 am",
                                            fontSize = 13.sp,
                                            color = Color.Gray,
                                            fontFamily = FontFamily(Font(Res.font.Inter))
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Column(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .shadow(elevation = 4.dp, shape = RoundedCornerShape(30f))
                .background(color = Color.White, RoundedCornerShape(3f))
                ) {

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Today's Overview",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OverviewCard(
                        number = uiState.currentUser?.therapistDetails?.upcomingSessions.toString(),
                        label = "Upcoming",
                        icon = Icons.Default.CalendarToday,
                        modifier = Modifier.weight(1f)
                    )
                    OverviewCard(
                        number =  uiState.currentUser?.therapistDetails?.completedSessions.toString(),
                        label = "Completed",
                        icon = Icons.Outlined.CheckBox,
                        modifier = Modifier.weight(1f)
                    )
                    OverviewCard(
                        number =  uiState.currentUser?.therapistDetails?.rescheduledSessions.toString(),
                        label = "Rescheduled",
                        icon = Icons.Default.Schedule,
                        modifier = Modifier.weight(1f)
                    )
                }
            }


            Spacer(modifier = Modifier.height(8.dp))

            // Today's Sessions
            Text(
                text = "Today's Sessions",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )

            LazyRow(
                state = rememberLazyListState(),
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(5) { // Placeholder for 5 items, will replace with actual data
                    SessionCard(
                        name = "Patient Name $it",
                        imageUrl = "",
                        modifier = Modifier.width(160.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun OverviewCard(
    number: String,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(90.dp)
            .background(color = Color(0xff66AAD7D9), shape = RoundedCornerShape(30f)).clip(
                RoundedCornerShape(30f))
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier
                .size(30.dp)
                .padding(end = 8.dp, top = 8.dp)
                .align(Alignment.TopEnd),
            tint = PrimaryColor
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = number,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = SecondaryColor,
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
            Text(
                text = label,
                fontSize = 11.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
        }
    }
}

@Composable
fun SessionCard(
    name: String,
    imageUrl: String,
    modifier: Modifier = Modifier
) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .shadow(elevation = 4.dp, shape = RoundedCornerShape(30f))
                .background(color = Color.White, RoundedCornerShape(3f))
            ,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            ProfileImage(imageUrl, "Mary Smith", modifier = Modifier, 50.dp, PrimaryColor)

            Text(
                text = name,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                modifier = Modifier.padding(top = 12.dp),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )

            Text(
                text = "😀",
                fontSize = 24.sp,
                modifier = Modifier.padding(vertical = 8.dp),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )

            OutlinedButton(
                onClick = { },
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White,
                    contentColor = PrimaryColor,

                ),
                border = ButtonDefaults.outlinedButtonBorder.copy(
                    brush = Brush.linearGradient(listOf(PrimaryColor, PrimaryColor))
                )
            ) {
                Text("View Profile", fontSize = 13.sp, fontFamily = FontFamily(Font(Res.font.Inter)))
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
