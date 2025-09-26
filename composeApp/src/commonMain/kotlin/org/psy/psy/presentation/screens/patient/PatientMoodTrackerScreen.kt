package org.psy.psy.presentation.screens.patient.mood_tracker

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.angry
import psycmp.composeapp.generated.resources.downcast_face
import psycmp.composeapp.generated.resources.happy
import psycmp.composeapp.generated.resources.mood_tracker_question
import psycmp.composeapp.generated.resources.mood_tracker_today
import psycmp.composeapp.generated.resources.mood_tracker_update
import psycmp.composeapp.generated.resources.mood_tracker_weekly
import psycmp.composeapp.generated.resources.sad
import psycmp.composeapp.generated.resources.sleepy
@Composable
fun PatientMoodTrackerScreen(
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) } // 0 = Today, 1 = Weekly
    var selectedMood by remember { mutableStateOf(0) } // Index of selected mood
    val viewModel: MoodTrackerViewModel = koinInject()
    val uiState = viewModel.uiState
    
    val moodTypes = listOf("happy", "sad", "angry", "downcast", "sleepy")
    val moodImages = listOf(
        Res.drawable.happy,
        Res.drawable.sad,
        Res.drawable.angry,
        Res.drawable.downcast_face,
        Res.drawable.sleepy
    )
    val moodDescriptions = listOf("Happy", "Sad", "Angry", "Downcast", "Sleepy")
    
    // Load data when screen is first displayed
    LaunchedEffect(Unit) {
        viewModel.loadMoodData()
    }
    
    // Update selected mood when current mood changes
    LaunchedEffect(uiState.currentMood) {
        uiState.currentMood?.let { mood ->
            val index = moodTypes.indexOf(mood.moodType)
            if (index >= 0) {
                selectedMood = index
            }
        }
    }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Tab selector with background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFFAAD7D9).copy(alpha = 0.2f),
                    shape = RoundedCornerShape(6.dp)
                )
                .padding(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Today's Mood tab
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedTab = 0 }
                        .background(
                            color = if (selectedTab == 0) Color.White else Color.Transparent,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(Res.string.mood_tracker_today),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (selectedTab == 0) SecondaryColor else Color.White,
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
                
                // Weekly Report tab
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedTab = 1 }
                        .background(
                            color = if (selectedTab == 1) Color.White else Color.Transparent,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(Res.string.mood_tracker_weekly),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (selectedTab == 1) SecondaryColor else Color.White,
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        if (selectedTab == 0) {
            // Today's Mood content
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Question
                Text(
                    text = stringResource(Res.string.mood_tracker_question),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF374151),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Date
                Text(
                    text = "Today",
                    fontSize = 16.sp,
                    color = Color(0xFF6B7280),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(40.dp))
                
                // Large selected mood with shadow effect
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .shadow(
                            elevation = 8.dp,
                            shape = CircleShape,
                            ambientColor = Color(0xFFFFD700).copy(alpha = 0.3f),
                            spotColor = Color(0xFFFFD700).copy(alpha = 0.3f)
                        )
                        .background(
                            color = Color(0xFFFFD700).copy(alpha = 0.1f),
                            shape = CircleShape
                        )
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(moodImages[selectedMood]),
                        contentDescription = moodDescriptions[selectedMood],
                        modifier = Modifier.size(64.dp),
                        contentScale = ContentScale.Fit
                    )
                }
                
                Spacer(modifier = Modifier.height(40.dp))
                
                // Mood selection row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    moodImages.forEachIndexed { index, moodImage ->
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clickable { selectedMood = index }
                                .background(
                                    color = if (selectedMood == index) PrimaryColor.copy(alpha = 0.1f) else Color.Transparent,
                                    shape = CircleShape
                                )
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(moodImage),
                                contentDescription = moodDescriptions[index],
                                modifier = Modifier.size(32.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                }
                
                
                Spacer(modifier = Modifier.height(40.dp))
                
                // Update button
                RoundCornerButton(
                    text = stringResource(Res.string.mood_tracker_update),
                    onClick = { 
                        val currentUserId = viewModel.getCurrentUserId() ?: ""
                        viewModel.saveMood(currentUserId, moodTypes[selectedMood])
                    },
                    width = 145,
                    backgroundColor = PrimaryColor
                )
            }
        } else {
            // Weekly Report content
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Today's mood card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFBF9F1)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Today's Mood",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF374151),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Image(
                            painter = painterResource(moodImages[selectedMood]),
                            contentDescription = moodDescriptions[selectedMood],
                            modifier = Modifier.size(48.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "Mood for last week",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF374151),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Weekly mood history
                val lazyListState = rememberLazyListState()
                val canScrollRight = remember { derivedStateOf { 
                    lazyListState.canScrollForward 
                } }
                
                Box {
                    LazyRow(
                        state = lazyListState,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(uiState.weeklyMoods.size) { index ->
                            val mood = uiState.weeklyMoods[index]
                            val moodIndex = moodTypes.indexOf(mood.moodType)
                            val moodImage = if (moodIndex >= 0) moodImages[moodIndex] else Res.drawable.happy
                            
                            WeeklyMoodItem(
                                moodImage = moodImage,
                                day = "${index + 1}",
                                date = "${index + 1}",
                                month = "Day"
                            )
                        }
                    }
                    
                    // Right arrow indicator
                    if (canScrollRight.value) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .background(
                                    color = Color.White,
                                    shape = CircleShape
                                )
                                .padding(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowRight,
                                contentDescription = "Scroll right",
                                tint = Color(0xFF6B7280),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WeeklyMoodItem(
    moodImage: org.jetbrains.compose.resources.DrawableResource,
    day: String,
    date: String,
    month: String
) {
    Column(
        modifier = Modifier
            .width(65.dp)
            .background(
                color = Color(0xFFAAD7D9).copy(alpha = 0.4f),
                shape = RoundedCornerShape(50f)
            )
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(50f)
            )
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(moodImage),
            contentDescription = day,
            modifier = Modifier.size(32.dp),
            contentScale = ContentScale.Fit
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = date,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
        
        Text(
            text = month,
            fontSize = 10.sp,
            color = Color(0xFF6B7280),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
    }
}
