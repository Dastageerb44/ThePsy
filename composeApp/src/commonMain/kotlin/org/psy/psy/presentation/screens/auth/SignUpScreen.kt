package org.psy.psy.presentation.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.data.models.UserRole
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.logo
import psycmp.composeapp.generated.resources.name_content_description
import psycmp.composeapp.generated.resources.email_content_description
import psycmp.composeapp.generated.resources.phone_content_description
import psycmp.composeapp.generated.resources.phone_label

@Composable
fun SignUpScreen(
    uiState: AuthUiState,
    onSignUpClick: (String, String, String, String, String?, String?) -> Unit,
    clearError: () -> Unit,
    onLoginClick: () -> Unit,
) {
    var name by remember { mutableStateOf("dastageer") }
    var email by remember { mutableStateOf("dastageerb44@gmail.com") }
    var phoneNumber by remember { mutableStateOf("923170319398") }
    var password by remember { mutableStateOf("12345678") }
    var confirmPassword by remember { mutableStateOf("12345678") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var isConfirmPasswordVisible by remember { mutableStateOf(false) }
    var isTermsAccepted by remember { mutableStateOf(false) }

    var selectedGender by remember { mutableStateOf("") }
    var genderOtherText by remember { mutableStateOf("") }
    

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(36.dp))


        // Title
        Text(
            text = "Create Account",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = SecondaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Name Field
        Text(
            text = "Name",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = "Enter your full name",
                    color = Color(0xFF9CA3AF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = stringResource(Res.string.name_content_description),
                    tint = Color(0xFF6B7280),
                )
            },
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedLabelColor = PrimaryColor,
                ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Email Field
        Text(
            text = "Email",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = "example@gmail.com",
                    color = Color(0xFF9CA3AF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = stringResource(Res.string.email_content_description),
                    tint = Color(0xFF6B7280),
                )
            },
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedLabelColor = PrimaryColor,
                ),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Phone Number Field
        Text(
            text = stringResource(Res.string.phone_label),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = "Enter your phone number",
                    color = Color(0xFF9CA3AF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = stringResource(Res.string.phone_content_description),
                    tint = Color(0xFF6B7280),
                )
            },
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedLabelColor = PrimaryColor,
                ),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Gender Selection
        Text(
            text = "Gender",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        
        // Gender Radio Buttons
        Row(modifier = Modifier.fillMaxWidth()) {
            // Male
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { selectedGender = "male" }
            ) {
                RadioButton(
                    selected = selectedGender == "male",
                    onClick = { selectedGender = "male" },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = PrimaryColor,
                        unselectedColor = Color(0xFF6B7280)
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Male",
                    fontSize = 14.sp,
                    color = Color(0xFF374151),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
            
            // Female
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { selectedGender = "female" }
            ) {
                RadioButton(
                    selected = selectedGender == "female",
                    onClick = { selectedGender = "female" },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = PrimaryColor,
                        unselectedColor = Color(0xFF6B7280)
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Female",
                    fontSize = 14.sp,
                    color = Color(0xFF374151),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
            
            // Other
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { selectedGender = "other" }
            ) {
                RadioButton(
                    selected = selectedGender == "other",
                    onClick = { selectedGender = "other" },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = PrimaryColor,
                        unselectedColor = Color(0xFF6B7280)
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Other",
                    fontSize = 14.sp,
                    color = Color(0xFF374151),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
        
        // Other Gender Text Field (shown when Other is selected)
        if (selectedGender == "other") {
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = genderOtherText,
                onValueChange = { genderOtherText = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        text = "Please specify your gender",
                        color = Color(0xFF9CA3AF),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(Res.font.Inter)),
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedLabelColor = PrimaryColor,
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Password Field
        Text(
            text = "Password",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = "••••••••••",
                    color = Color(0xFF9CA3AF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        imageVector = if (isPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (isPasswordVisible) "Hide password" else "Show password",
                        tint = Color(0xFF6B7280),
                    )
                }
            },
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedLabelColor = PrimaryColor,
                ),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Confirm Password Field
        Text(
            text = "Confirm Password",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151),
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = "••••••••••",
                    color = Color(0xFF9CA3AF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            trailingIcon = {
                IconButton(onClick = { isConfirmPasswordVisible = !isConfirmPasswordVisible }) {
                    Icon(
                        imageVector = if (isConfirmPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (isConfirmPasswordVisible) "Hide password" else "Show password",
                        tint = Color(0xFF6B7280),
                    )
                }
            },
            visualTransformation = if (isConfirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedLabelColor = PrimaryColor,
                ),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Terms and Conditions Checkbox
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(
                checked = isTermsAccepted,
                onCheckedChange = { isTermsAccepted = it },
                colors =
                    CheckboxDefaults.colors(
                        checkedColor = PrimaryColor,
                        uncheckedColor = Color(0xFF9CA3AF),
                    ),
            )
            Text(
                text = "By signing up, you agree to our Terms and Conditions",
                fontSize = 14.sp,
                color = SecondaryColor,
                fontFamily = FontFamily(Font(Res.font.Inter)),
                modifier = Modifier.padding(start = 8.dp),
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Sign Up Button with Loading State
        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(40.dp),
                    color = PrimaryColor
                )
            }
        } else {
            RoundCornerButton(
                text = "Create Account",
                onClick = { 
                    onSignUpClick(
                        name,
                        email,
                        phoneNumber,
                        password,
                        selectedGender,
                        if (selectedGender == "other") genderOtherText else null
                    )
                },
                width = 185,
                backgroundColor = if (isTermsAccepted && name.isNotBlank() && email.isNotBlank() && 
                                    phoneNumber.isNotBlank() && password.isNotBlank() && 
                                    confirmPassword.isNotBlank() && password == confirmPassword &&
                                    selectedGender.isNotBlank() && 
                                    (selectedGender != "other" || genderOtherText.isNotBlank())) {
                    PrimaryColor
                } else {
                    Color(0xFFD1D5DB) // Light gray when disabled
                },
                isEnabled = !uiState.isLoading && isTermsAccepted && name.isNotBlank() && email.isNotBlank() && 
                           phoneNumber.isNotBlank() && password.isNotBlank() && 
                           confirmPassword.isNotBlank() && password == confirmPassword &&
                           selectedGender.isNotBlank() && 
                           (selectedGender != "other" || genderOtherText.isNotBlank()),
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Already have an account? Sign in",
                fontSize = 14.sp,
                color = Color(0xFF6B7280),
                fontFamily = FontFamily(Font(Res.font.Inter)),
            )
            TextButton(onClick = onLoginClick) {
                Text(
                    text = "Log in",
                    fontSize = 14.sp,
                    color = Color(0xff88A4FF),
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
    
    // Error Dialog
    uiState.errorMessage?.let { errorMessage ->
        AlertDialog(
            onDismissRequest = { clearError() },
            title = {
                Text(
                    text = "Signup Error",
                    fontWeight = FontWeight.Bold,
                    color = SecondaryColor
                )
            },
            text = {
                Text(
                    text = errorMessage,
                    color = Color.Black
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { clearError() }
                ) {
                    Text(
                        text = "OK",
                        color = PrimaryColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }

    if (uiState.isSignUpSuccess) {
        AlertDialog(
            onDismissRequest = { onLoginClick() }, // Also navigates to login when dismissing by clicking outside
            title = {
                Text(
                    text = "Signup Successful",
                    fontWeight = FontWeight.Bold,
                    color = SecondaryColor
                )
            },
            text = {
                Text(
                    text = "Your account has been created successfully. Please log in to continue.",
                    color = Color.Black
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { onLoginClick() }
                ) {
                    Text(
                        text = "Log In",
                        color = PrimaryColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}