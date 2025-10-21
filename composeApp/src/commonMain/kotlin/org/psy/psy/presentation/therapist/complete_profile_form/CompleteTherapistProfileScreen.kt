package org.psy.psy.presentation.therapist.complete_profile_form

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.ui.theme.PrimaryColor

import androidx.compose.runtime.LaunchedEffect

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.Icon
import org.psy.psy.presentation.components.CustomTextFieldWithLabel

@Composable
fun ApplicationForm(state: TherapistApplicationState, viewModel: TherapistApplicationViewModel, onNavigateToDashboard: () -> Unit, onNavigateToCountrySelection: () -> Unit) {
    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            onNavigateToDashboard()
        }
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        
        // Specialization Dropdown
        Text("Specialization", fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(8.dp))
        DropdownField(
            selectedValue = state.specialization,
            options = state.specializations,
            onValueChange = viewModel::onSpecializationChange,
            placeholder = "Select Specialization"
        )

        // Country Searchable Dropdown
        Column {
            Text("Country", fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateToCountrySelection() }
                    .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = state.country.ifBlank { "Select Country" },
                        color = if (state.country.isNotBlank()) Color.Black else Color.Gray
                    )
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Select Country"
                    )
                }
            }
        }

        CustomTextFieldWithLabel(
            label = "CV / Portfolio Link",
            value = state.cvLink,
            onValueChange = viewModel::onCvLinkChange,
            placeholder = "https://your-cv.com",
            keyboardType = KeyboardType.Uri
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextFieldWithLabel(
            label = "Write your message",
            value = state.message,
            onValueChange = viewModel::onMessageChange,
            placeholder = "Share your thoughts...",
            lines = 4,
            singleLine = false
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Checkbox(checked = state.agreedToTerms, onCheckedChange = viewModel::onAgreeToTermsChange)
            Spacer(Modifier.width(8.dp))
            Text("I agree to the terms & conditions", fontSize = 14.sp)
        }
        
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            RoundCornerButton(
                text = "Submit Application",
                onClick = viewModel::submitApplication,
                backgroundColor = if (state.agreedToTerms && state.cvLink.isNotBlank() && state.specialization.isNotBlank() && state.country.isNotBlank()) {
                    PrimaryColor
                } else {
                    Color(0xFFD1D5DB) // Light gray when disabled
                },
                isEnabled = state.agreedToTerms && state.cvLink.isNotBlank() && state.specialization.isNotBlank() && state.country.isNotBlank() && !state.isLoading
            )
            if (state.isLoading) {
                Spacer(modifier = Modifier.height(16.dp))
                CircularProgressIndicator(modifier = Modifier)
            }
        }
    }
}