
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
    val pagerState = rememberPagerState(initialPage = uiState.currentQuestionIndex) { uiState.questions.size }

    LaunchedEffect(uiState.currentQuestionIndex) {
        pagerState.animateScrollToPage(uiState.currentQuestionIndex)
    }

    LaunchedEffect(uiState.isSubmittedSuccessfully) {
        if (uiState.isSubmittedSuccessfully) {
            onSubmissionSuccess()
        }
    }

    Surface(
        color = Color(0xFFF7F7F7),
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
                IconButton(onClick = { /* Handle close */ }, modifier = Modifier.align(Alignment.TopEnd)) {
                    Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Gray)
                }
            }
            Text("PHQ- Patient Health Questionarie", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF595555))
            Spacer(modifier = Modifier.height(8.dp))
            Text("How often have you had to deal with the following problems in the past two weeks?", fontSize = 14.sp, color = Color(0xFF999393))
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFFF0F0F0))
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                modifier = Modifier.widthIn(max = 400.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {

                    HorizontalPager(state = pagerState, userScrollEnabled = false) {
                        if (uiState.questions.isNotEmpty()) {
                            val question = uiState.questions[it]
                            Column(modifier = Modifier.padding(16.dp)) {
                                // --- Question Text ---
                                Text(
                                    text = question.text,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF595555),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                // --- Radio Button Options ---
                                question.options.forEach { option ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .selectable(
                                                selected = (uiState.selectedAnswer == option.value),
                                                onClick = { viewModel.onAnswerSelected(option.value) }
                                            )
                                            .padding(vertical = 8.dp)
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
                        }
                    }
                }

            }
            if (uiState.isLastQuestion) {
                Spacer(modifier = Modifier.height(24.dp))
                if (uiState.isLoading) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFF82CFCF))
                    }
                } else {

                    RoundCornerButton(
                        isEnabled  = uiState.areAllQuestionsAnswered,
                        text = "Submit",
                        onClick =  viewModel::onSubmit,
                        width = 145,
                        backgroundColor = PrimaryColor,
                    )
                }
            }
        }
    }
}
