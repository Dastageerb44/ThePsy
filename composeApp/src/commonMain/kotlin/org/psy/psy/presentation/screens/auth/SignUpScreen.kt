package org.psy.psy.presentation.screens.auth

import androidx.compose.foundation.Image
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
import androidx.compose.ui.text.font.Font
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
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.presentation.viewmodel.AuthViewModel
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.data.models.UserRole
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.logo

@Composable
fun SignUpScreen(
    userRole: UserRole,
    authViewModel: AuthViewModel,
    onSignUpClick: (String, String, String, String, String) -> Unit,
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
    
    // Observe UI state from ViewModel
    val uiState by authViewModel.uiState.collectAsState()

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        // Logo
        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier.size(80.dp),
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Title
        Text(
            text = "Sign Up",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = SecondaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            textAlign = TextAlign.Center,
        )
        
        // Role Display
        Text(
            text = "as ${userRole.displayName}",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = PrimaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp),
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
                    text = "e.g. John Smith",
                    color = Color(0xFF9CA3AF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Name",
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
                    contentDescription = "Email",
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
            text = "Phone number",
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
                    text = "+49",
                    color = Color(0xFF9CA3AF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Phone",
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
                text = "Agree to terms & conditions",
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
                text = "Sign Up",
                onClick = { 
                    authViewModel.signUp(
                        email = email,
                        password = password,
                        confirmPassword = confirmPassword,
                        name = name,
                        phoneNumber = phoneNumber,
                        role = userRole
                    )
                },
                width = 145,
                backgroundColor = PrimaryColor,
                isEnabled = !uiState.isLoading && isTermsAccepted && name.isNotBlank() && email.isNotBlank() && 
                           phoneNumber.isNotBlank() && password.isNotBlank() && 
                           confirmPassword.isNotBlank() && password == confirmPassword,
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Login link
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Already have an account? ",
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
            onDismissRequest = { authViewModel.clearError() },
            title = {
                Text(
                    text = "Sign Up Error",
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
                    onClick = { authViewModel.clearError() }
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
}