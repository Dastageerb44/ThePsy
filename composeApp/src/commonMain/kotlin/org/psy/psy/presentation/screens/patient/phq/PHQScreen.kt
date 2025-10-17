
package org.psy.psy.presentation.screens.patient.phq

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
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


// --- Composable for the entire screen ---
@Composable
fun PHQScreen() {
    val viewModel: PHQViewModel = koinInject()
    val uiState by viewModel.uiState.collectAsState()
    val currentQuestion = uiState.currentQuestion

    Surface(
        color = Color(0xFFF7F7F7),
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                modifier = Modifier.widthIn(max = 400.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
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

                    // --- Question Card ---
                    if (currentQuestion != null) {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFFF0F0F0)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                // --- Navigation Arrows ---
                                Row(
                                    modifier = Modifier.fillMaxWidth().height(32.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (uiState.currentQuestionIndex > 0) {
                                        IconButton(onClick = viewModel::onPreviousQuestion) {
                                            Icon(Icons.Default.ChevronLeft, contentDescription = "Previous Question")
                                        }
                                    }
                                    if (!uiState.isLastQuestion) {
                                        if (uiState.currentQuestionIndex > 0) Spacer(Modifier.width(16.dp))
                                        IconButton(onClick = viewModel::onNextQuestion) {
                                            Icon(Icons.Default.ChevronRight, contentDescription = "Next Question")
                                        }
                                    }
                                }

                                // --- Question Text ---
                                Text(
                                    text = currentQuestion.text,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF595555),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                // --- Radio Button Options ---
                                currentQuestion.options.forEach { option ->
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

                    // --- Submit Button ---
                    if (uiState.isLastQuestion) {
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = viewModel::onSubmit,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF82CFCF)),
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text(text = "Submit", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
