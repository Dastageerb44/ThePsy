package org.psy.psy.presentation.therapist.complete_profile_form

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.psy.psy.presentation.components.CustomTextField
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.ui.theme.PrimaryColor

import androidx.compose.runtime.LaunchedEffect

@Composable
fun ApplicationForm(state: TherapistApplicationState, viewModel: TherapistApplicationViewModel, onNavigateToDashboard: () -> Unit) {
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
        DropdownField(
            label = "Specialization",
            selectedValue = state.specialization,
            options = state.specializations,
            onValueChange = viewModel::onSpecializationChange,
            placeholder = "Select Specialization"
        )

        // Country Searchable Dropdown
        SearchableDropdownField(
            label = "Country",
            state = state,
            onQueryChange = viewModel::onCountrySearchQueryChange,
            onCountrySelected = viewModel::onCountryChange,
            onDropdownClick = viewModel::onCountryDropdownClick,
            onDismiss = viewModel::onCountryDropdownDismiss
        )

        CustomTextField(state.cvLink, viewModel::onCvLinkChange, "CV / Portfolio Link", "https://your-cv.com", KeyboardType.Uri)
        CustomTextField(state.message, viewModel::onMessageChange, "Write your message", "Share your thoughts...", lines = 4)
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Checkbox(checked = state.agreedToTerms, onCheckedChange = viewModel::onAgreeToTermsChange)
            Spacer(Modifier.width(8.dp))
            Text("I agree to the terms & conditions", fontSize = 14.sp)
        }
        
        RoundCornerButton(
            text = "Submit Application",
            onClick = viewModel::submitApplication,
            backgroundColor = if (state.agreedToTerms && state.cvLink.isNotBlank() && state.specialization.isNotBlank() && state.country.isNotBlank()) {
                PrimaryColor
            } else {
                Color(0xFFD1D5DB) // Light gray when disabled
            },
            isEnabled = state.agreedToTerms && state.cvLink.isNotBlank() && state.specialization.isNotBlank() && state.country.isNotBlank()
        )
    }
}