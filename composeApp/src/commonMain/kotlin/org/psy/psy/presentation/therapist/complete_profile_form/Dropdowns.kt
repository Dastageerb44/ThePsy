package org.psy.psy.presentation.therapist.complete_profile_form

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DropdownField(
    label: String,
    selectedValue: String,
    options: List<String>,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedTextField(
            value = selectedValue,
            onValueChange = {},
            label = { Text(label) },
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth().clickable { expanded = true },
            readOnly = true
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { option ->
                DropdownMenuItem(onClick = {
                    onValueChange(option)
                    expanded = false
                }, text = { Text(option) })
            }
        }
    }
}

@Composable
fun SearchableDropdownField(
    label: String,
    state: TherapistApplicationState,
    onQueryChange: (String) -> Unit,
    onCountrySelected: (String) -> Unit,
    onDropdownClick: () -> Unit,
    onDismiss: () -> Unit
) {
    Box {
        OutlinedTextField(
            value = state.countrySearchQuery,
            onValueChange = onQueryChange,
            label = { Text(label) },
            placeholder = { Text("Search Country") },
            modifier = Modifier.fillMaxWidth().clickable(onClick = onDropdownClick)
        )
        DropdownMenu(
            expanded = state.isCountryDropdownOpen,
            onDismissRequest = onDismiss,
            modifier = Modifier.fillMaxWidth()
        ) {
            state.filteredCountries.forEach { country ->
                DropdownMenuItem(onClick = {
                    onCountrySelected(country)
                }, text = { Text(country) })
            }
        }
    }
}