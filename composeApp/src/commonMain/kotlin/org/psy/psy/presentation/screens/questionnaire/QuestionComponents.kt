package org.psy.psy.presentation.screens.questionnaire

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.data.models.QuestionOption
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.ui.theme.WhiteColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextAlign
import org.jetbrains.compose.resources.painterResource
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.utils.PlatformStringHelper
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.dropdown_content_description
import psycmp.composeapp.generated.resources.logo

@Composable
fun getLocalizedOptionText(option: QuestionOption): String {
    return when (option.textResourceKey) {
        "option_female" -> PlatformStringHelper.getOptionFemale()
        "option_male" -> PlatformStringHelper.getOptionMale()
        "option_diverse" -> PlatformStringHelper.getOptionDiverse()
        "option_specify" -> PlatformStringHelper.getOptionPleaseSpecify()
        "option_single" -> PlatformStringHelper.getOptionSingle()
        "option_relationship" -> PlatformStringHelper.getOptionInRelationship()
        "option_married" -> PlatformStringHelper.getOptionMarried()
        "option_divorced" -> PlatformStringHelper.getOptionDivorced()
        "option_widowed" -> PlatformStringHelper.getOptionWidowed()
        "option_complicated" -> PlatformStringHelper.getOptionComplicated()
        "option_yes" -> PlatformStringHelper.getOptionYes()
        "option_no" -> PlatformStringHelper.getOptionNo()
        "option_never" -> PlatformStringHelper.getOptionNever()
        "option_other" -> PlatformStringHelper.getOptionOther()
        else -> option.text
    }
}

@Composable
fun SingleChoiceQuestion(
    options: List<QuestionOption>,
    selectedOptionId: String?,
    specifyText: String?,
    onSelectionChanged: (String?, String?) -> Unit
) {
    var currentSpecifyText by remember(selectedOptionId) { mutableStateOf(specifyText ?: "") }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        options.forEach { option ->
            val isSelected = selectedOptionId == option.id
            
            Column {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (isSelected) {
                                onSelectionChanged(null, null)
                            } else {
                                onSelectionChanged(option.id, if (option.hasSpecifyField) currentSpecifyText else null)
                            }
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) PrimaryColor else WhiteColor
                    ),
                    border = if (isSelected) null else androidx.compose.foundation.BorderStroke(
                        1.dp,
                        Color(0xFFE5E7EB)
                    ),
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = getLocalizedOptionText(option),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isSelected) WhiteColor else SecondaryColor,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                        
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = WhiteColor,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
                
                // Specify field for selected option
                if (isSelected && option.hasSpecifyField) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = currentSpecifyText,
                        onValueChange = { 
                            currentSpecifyText = it
                            onSelectionChanged(option.id, it)
                        },
                        placeholder = {
                            Text(
                                text = PlatformStringHelper.getPlaceholderSpecify(),
                                color = Color(0xFF9CA3AF),
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryColor,
                            unfocusedBorderColor = Color(0xFFE5E7EB),
                            focusedContainerColor = WhiteColor,
                            unfocusedContainerColor = WhiteColor
                        ),
                        singleLine = true
                    )
                }
            }
        }
    }
}

@Composable
fun MultiChoiceQuestion(
    options: List<QuestionOption>,
    selectedOptionIds: List<String>,
    specifyText: String?,
    onSelectionChanged: (List<String>, String?) -> Unit
) {
    var currentSpecifyText by remember(selectedOptionIds) { mutableStateOf(specifyText ?: "") }
    val hasSpecifyOption = options.any { it.hasSpecifyField && it.id in selectedOptionIds }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        options.forEach { option ->
            val isSelected = option.id in selectedOptionIds
            
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val newSelectedIds = if (isSelected) {
                                selectedOptionIds - option.id
                            } else {
                                selectedOptionIds + option.id
                            }
                            onSelectionChanged(
                                newSelectedIds,
                                if (option.hasSpecifyField && !isSelected) currentSpecifyText else specifyText
                            )
                        }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isSelected,
                        onCheckedChange = {
                            val newSelectedIds = if (isSelected) {
                                selectedOptionIds - option.id
                            } else {
                                selectedOptionIds + option.id
                            }
                            onSelectionChanged(
                                newSelectedIds,
                                if (option.hasSpecifyField && !isSelected) currentSpecifyText else specifyText
                            )
                        },
                        colors = CheckboxDefaults.colors(
                            checkedColor = PrimaryColor,
                            uncheckedColor = Color(0xFF6B7280)
                        )
                    )
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    
                    Text(
                        text = getLocalizedOptionText(option),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = SecondaryColor,
                        fontFamily = FontFamily(Font(Res.font.Inter)),
                        modifier = Modifier.weight(1f)
                    )
                }
                
                // Specify field for selected option with specify field
                if (isSelected && option.hasSpecifyField) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = currentSpecifyText,
                        onValueChange = { 
                            currentSpecifyText = it
                            onSelectionChanged(selectedOptionIds, it)
                        },
                        placeholder = {
                            Text(
                                text = PlatformStringHelper.getPlaceholderSpecify(),
                                color = Color(0xFF9CA3AF),
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryColor,
                            unfocusedBorderColor = Color(0xFFE5E7EB),
                            focusedContainerColor = WhiteColor,
                            unfocusedContainerColor = WhiteColor
                        ),
                        singleLine = true
                    )
                }
            }
        }
    }
}

@Composable
fun YesNoQuestion(
    options: List<QuestionOption>,
    selectedOptionId: String?,
    onSelectionChanged: (String?) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            options.forEach { option ->
                val isSelected = selectedOptionId == option.id
                
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            if (isSelected) {
                                onSelectionChanged(null)
                            } else {
                                onSelectionChanged(option.id)
                            }
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) PrimaryColor else WhiteColor
                    ),
                    border = if (isSelected) null else androidx.compose.foundation.BorderStroke(
                        1.dp,
                        Color(0xFFE5E7EB)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = getLocalizedOptionText(option),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isSelected) WhiteColor else SecondaryColor,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun YesNoSpecifyQuestion(
    options: List<QuestionOption>,
    selectedOptionId: String?,
    specifyText: String?,
    onSelectionChanged: (String?, String?) -> Unit
) {
    var currentSpecifyText by remember(selectedOptionId) { mutableStateOf(specifyText ?: "") }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            options.forEach { option ->
                val isSelected = selectedOptionId == option.id
                
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            if (isSelected) {
                                onSelectionChanged(null, null)
                            } else {
                                onSelectionChanged(option.id, if (option.hasSpecifyField) currentSpecifyText else null)
                            }
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) PrimaryColor else WhiteColor
                    ),
                    border = if (isSelected) null else androidx.compose.foundation.BorderStroke(
                        1.dp,
                        Color(0xFFE5E7EB)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = getLocalizedOptionText(option),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isSelected) WhiteColor else SecondaryColor,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    }
                }
            }
        }
        
        // Specify field for "Yes" option
        val yesOption = options.find { it.hasSpecifyField }
        if (selectedOptionId == yesOption?.id && yesOption?.hasSpecifyField == true) {
            OutlinedTextField(
                value = currentSpecifyText,
                onValueChange = { 
                    currentSpecifyText = it
                    onSelectionChanged(selectedOptionId, it)
                },
                placeholder = {
                    Text(
                        text = PlatformStringHelper.getPlaceholderSpecify(),
                        color = Color(0xFF9CA3AF),
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedContainerColor = WhiteColor,
                    unfocusedContainerColor = WhiteColor
                ),
                singleLine = true
            )
        }
    }
}

@Composable
fun DropdownQuestion(
    options: List<QuestionOption>,
    selectedValue: String?,
    onSelectionChanged: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true },
            colors = CardDefaults.cardColors(containerColor = WhiteColor),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE5E7EB)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = selectedValue ?: PlatformStringHelper.getPlaceholderSelectAge(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (selectedValue != null) SecondaryColor else Color(0xFF9CA3AF),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = stringResource(Res.string.dropdown_content_description),
                    tint = SecondaryColor
                )
            }
        }
        
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .background(color = Color.White)
                .heightIn(max = 200.dp)
        ) {
            options.forEach { option ->
                val localizedText = getLocalizedOptionText(option)
                DropdownMenuItem(
                    modifier = Modifier.background(color = Color.White),
                    text = {
                        Text(
                            text = localizedText,
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    },
                    onClick = {
                        onSelectionChanged(localizedText)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun CompletionScreen(
    answers: Map<String, org.psy.psy.data.models.QuestionAnswer>,
    onComplete: () -> Unit,
    onRedo: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        
        Spacer(modifier = Modifier.height(24.dp))

        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = "Logo",
            modifier =
                Modifier
                    .size(width = 165.dp, height = 132.dp),
        )
        Text(
            text = " That’s it! You’ve Completed the Questionarie",
            fontSize = 24.sp,
            fontWeight = FontWeight.Normal,
            color = SecondaryColor,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(0.5f),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(32.dp))

        RoundCornerButton(
            text = "Finish & Get Matched",
            onClick = { onComplete() },
            width = 250,
            backgroundColor = PrimaryColor,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Redo Questionnaire",
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Color(0xff827D7D),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .clickable { onRedo() },
            fontFamily = FontFamily(Font(Res.font.Inter))
        )

    }
}