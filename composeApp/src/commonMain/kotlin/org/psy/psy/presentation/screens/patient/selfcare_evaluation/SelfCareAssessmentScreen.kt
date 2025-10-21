package org.psy.psy.presentation.screens.patient.selfcare_evaluation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font

import org.koin.compose.koinInject
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.presentation.components.TabSelector
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun SelfCareAssessmentScreen(onBackPress: () -> Unit) {

    val viewModel: SelfCareViewModel = koinInject()
    val uiState by viewModel.uiState.collectAsState()
    val showInfoLayout = remember { mutableStateOf(false) }


    Scaffold(
        modifier = Modifier.fillMaxSize().background(color = Color.White),
        topBar = {
            Surface(
                shadowElevation = 0.dp,
                color = Color.White
            ) {
                IconButton(
                    onClick = onBackPress,
                    modifier = Modifier
                ) {
                    Icon(
                        Icons.AutoMirrored.Default.ArrowBackIos,
                        contentDescription = "Close",
                        tint = Color.Gray
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .background(Color.White)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Self-Care Assessment",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xff827D7D),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )

                IconButton(
                    onClick = {
                        showInfoLayout.value = !showInfoLayout.value
                    },
                    modifier = Modifier
                ) {
                    Icon(
                        Icons.Outlined.Info,
                        contentDescription = "Close",
                        tint = PrimaryColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))


            // Legend Box
            AnimatedVisibility(visible = showInfoLayout.value) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Understand your self-care habits and identify areas for improvement.",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xff827D7D),
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xffAAD7D9).copy(alpha = 0.2f),RoundedCornerShape(16.dp))
                            .padding(16.dp),
                    ) {
                        Text(
                            text = "1. I don't do this well",
                            fontSize = 14.sp,
                            color = Color(0xFF4B5563),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "2. I do this quite well",
                            fontSize = 14.sp,
                            color = Color(0xFF4B5563),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "3. I often do this",
                            fontSize = 14.sp,
                            color = Color(0xFF4B5563),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color(0xFFFBBF24),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "I would like to improve this",
                                fontSize = 14.sp,
                                color = Color(0xFF4B5563),
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )
                        }
                }}
            }

            // Tab Navigation
            TabSelector(
                selectedTab = uiState.selectedTab,
                onTabSelected = { viewModel.onTabSelected(it) },
                tabTitles = listOf("Physical", "Emotional", "Social")
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Questions Table
            Surface(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Column {
                    // Table Header
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFF9FAFB))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Self-Care Activity",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF374151),
                            modifier = Modifier.weight(1f),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Text(
                            text = "1",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF374151),
                            modifier = Modifier.width(48.dp),
                            textAlign = TextAlign.Center,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Text(
                            text = "2",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF374151),
                            modifier = Modifier.width(48.dp),
                            textAlign = TextAlign.Center,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Text(
                            text = "3",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF374151),
                            modifier = Modifier.width(48.dp),
                            textAlign = TextAlign.Center,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFFBBF24),
                            modifier = Modifier
                                .width(48.dp)
                                .size(16.dp)
                        )
                    }

                    // Table Rows
                    val currentQuestions = when (uiState.selectedTab) {
                        0 -> physicalQuestions
                        1 -> emotionalQuestions
                        else -> socialQuestions
                    }
                    val tabName = when (uiState.selectedTab) {
                        0 -> "physical"
                        1 -> "emotional"
                        else -> "social"
                    }

                    currentQuestions.forEachIndexed { index, question ->
                        val response =
                            viewModel.responses.find { it.category == tabName && it.questionIndex == index }
                        val isError = uiState.validationErrors.contains("$tabName-$index")

                        Divider(color = Color(0xFFF3F4F6), thickness = 1.dp)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = question,
                                fontSize = 14.sp,
                                color = if (isError) Color.Red else Color(0xFF374151),
                                modifier = Modifier.weight(1f),
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )

                            Checkbox(
                                checked = response?.rating == 1,
                                onCheckedChange = {
                                    viewModel.onResponseChanged(tabName, index, 1)
                                },
                                modifier = Modifier.width(48.dp),
                                colors = CheckboxDefaults.colors(
                                    checkedColor = MaterialTheme.colorScheme.primary
                                )
                            )
                            Checkbox(
                                checked = response?.rating == 2,
                                onCheckedChange = {
                                    viewModel.onResponseChanged(tabName, index, 2)
                                },
                                modifier = Modifier.width(48.dp),
                                colors = CheckboxDefaults.colors(
                                    checkedColor = MaterialTheme.colorScheme.primary
                                )
                            )
                            Checkbox(
                                checked = response?.rating == 3,
                                onCheckedChange = {
                                    viewModel.onResponseChanged(tabName, index, 3)
                                },
                                modifier = Modifier.width(48.dp),
                                colors = CheckboxDefaults.colors(
                                    checkedColor = MaterialTheme.colorScheme.primary
                                )
                            )

                            IconButton(
                                onClick = {
                                    viewModel.onImproveFlagChanged(tabName, index)
                                },
                                modifier = Modifier.width(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Improve",
                                    tint = if (response?.wantsToImprove == true)
                                        Color(0xFFFBBF24)
                                    else
                                        Color(0xFFD1D5DB),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))


            LaunchedEffect(uiState.submitted) {
                if (uiState.submitted) {
                    onBackPress()
                }
            }

            if (uiState.isLoading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFF82CFCF))
                }
            } else {
                RoundCornerButton(
                    text = "Submit",
                    onClick = viewModel::validateAndSubmit,
                    modifier = Modifier,
                    width = 145
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

        }
    }
}
