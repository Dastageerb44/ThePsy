

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.koinInject
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.animation.core.tween
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.presentation.screens.patient.phq.PHQViewModel
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.get_started_button


// --- Composable for the entire screen ---
@Composable
fun PHQScreen(onSubmissionSuccess: () -> Unit) {
    val viewModel: PHQViewModel = koinInject()
    val uiState by viewModel.uiState.collectAsState()
    val currentQuestion = uiState.currentQuestion
    val pagerState =
        rememberPagerState(initialPage = uiState.currentQuestionIndex) { uiState.questions.size }
    val scope = rememberCoroutineScope()

    LaunchedEffect(pagerState.currentPage) {
        viewModel.onQuestionChanged(pagerState.currentPage)
    }

    LaunchedEffect(uiState.isSubmittedSuccessfully) {
        if (uiState.isSubmittedSuccessfully) {
            onSubmissionSuccess()
        }
    }

    Surface(
        color = Color.White,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- Header Section ---
            Box(modifier = Modifier.fillMaxWidth()) {
                IconButton(
                    onClick = { onSubmissionSuccess() },
                    modifier = Modifier.align(Alignment.TopStart)
                ) {
                    Icon(
                        Icons.AutoMirrored.Default.ArrowBackIos,
                        contentDescription = "Close",
                        tint = Color.Gray
                    )
                }
            }
            Text(
                "PHQ- Patient Health Questionnaire",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF595555)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "How often have you had to deal with the following problems in the past two weeks?",
                fontSize = 14.sp,
                color = Color(0xFF999393),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFFF0F0F0))
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                modifier = Modifier.fillMaxWidth(0.95f)
                    .fillMaxHeight(0.7f)
            ) {
                HorizontalPager(state = pagerState, userScrollEnabled = true) {
                    if (uiState.questions.isNotEmpty()) {
                        val question = uiState.questions[it]
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(top = 24.dp, start = 16.dp, end = 16.dp)
                                .fillMaxWidth()
                        ) {
                            Text(
                                text = question.text,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF595555),
                                textAlign = TextAlign.Start,
                                modifier = Modifier.fillMaxWidth()
                                    .align(Alignment.TopCenter)
                            )

                            // --- Radio Button Options ---

                            Column(
                                modifier = Modifier
                                    .align(Alignment.Center)
                            ) {
                                question.options.forEach { option ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp)
                                            .selectable(
                                                selected = (uiState.selectedAnswer == option.value),
                                                onClick = { viewModel.onAnswerSelected(option.value) }
                                            )
                                    ) {
                                        RadioButton(
                                            selected = (uiState.selectedAnswer == option.value),
                                            onClick = { viewModel.onAnswerSelected(option.value) },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = Color(0xFF92C7CF),
                                                unselectedColor = Color.Gray
                                            )
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(text = option.label, color = Color(0xFF827D7D))
                                    }
                                }
                            }


                            Row(
                                modifier = Modifier.align(Alignment.BottomCenter)

                            ) {

                                IconButton(
                                    onClick = {
                                        scope.launch {
                                            pagerState.animateScrollToPage(
                                                page = pagerState.currentPage - 1,
                                                animationSpec = tween(durationMillis = 1000)
                                            )
                                        }
                                    },
                                    enabled = pagerState.currentPage > 0
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Default.ArrowBackIos,
                                        contentDescription = "Previous",
                                        tint = if (pagerState.currentPage > 0) Color.Gray else Color.LightGray
                                    )
                                }


                                IconButton(
                                    onClick = {
                                        scope.launch {
                                            pagerState.animateScrollToPage(
                                                page = pagerState.currentPage + 1,
                                                animationSpec = tween(durationMillis = 1000)
                                            )
                                        }
                                    },
                                    enabled = pagerState.currentPage < pagerState.pageCount - 1 && uiState.selectedAnswer != null
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Default.ArrowForwardIos,
                                        contentDescription = "Next",
                                        tint = if (pagerState.currentPage < pagerState.pageCount - 1 && uiState.selectedAnswer != null) Color.Gray else Color.LightGray
                                    )
                                }

                            }

                        }
                    }
                }

            }
            if (uiState.isLastQuestion) {
                if (uiState.isLoading) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Spacer(modifier = Modifier.height(36.dp))
                        CircularProgressIndicator(color = Color(0xFF82CFCF))
                    }
                } else {
                    Spacer(modifier = Modifier.height(36.dp))
                    RoundCornerButton(
                        isEnabled = uiState.areAllQuestionsAnswered,
                        text = "Submit",
                        onClick = viewModel::onSubmit,
                        width = 145,
                    )
                }
            }
        }
    }
}
