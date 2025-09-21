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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.data.models.UserRole
import org.psy.psy.utils.PlatformStringHelper
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.logo
import psycmp.composeapp.generated.resources.logo_content_description

@Composable
fun LoginScreen(
    uiState: AuthUiState,
    onLoginClick: (String, String) -> Unit,
    onClearError: () -> Unit,
    onSignUpClick: () -> Unit,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        // Logo
        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = stringResource(Res.string.logo_content_description),
            modifier =
                Modifier
                    .size(168.dp, height = 77.dp)
                    .padding(bottom = 32.dp),
        )

        // Login Title
        Text(
            text = PlatformStringHelper.getLoginTitle(),
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            color = SecondaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier = Modifier.padding(bottom = 8.dp),
        )

        // Email Field
        Text(
            text = PlatformStringHelper.getEmailLabel(),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = SecondaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = {
                Text(
                    text = PlatformStringHelper.getEmailPlaceholder(),
                    color = Color(0xFF9CA3AF),
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
            shape = RoundedCornerShape(12.dp),
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
        )


        Text(
            text = PlatformStringHelper.getPasswordLabel(),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = SecondaryColor,
            fontFamily = FontFamily(Font(Res.font.Inter)),
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = {
                Text(
                    text = PlatformStringHelper.getPasswordPlaceholder(),
                    color = Color(0xFF9CA3AF),
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            },
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp),
            shape = RoundedCornerShape(12.dp),
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryColor,
                    unfocusedBorderColor = Color(0xFFE5E7EB),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                ),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = if (passwordVisible) PlatformStringHelper.getHidePassword() else PlatformStringHelper.getShowPassword(),
                        tint = Color(0xFF6B7280),
                    )
                }
            },
            singleLine = true,
        )

        // Login Button with Loading State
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
                text = PlatformStringHelper.getLoginButton(),
                onClick = { 
                    onLoginClick(email, password)
                },
                width = 145,
                backgroundColor = PrimaryColor,
                isEnabled = !uiState.isLoading && email.isNotBlank() && password.isNotBlank(),
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Sign up link
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = PlatformStringHelper.getNoAccountText(),
                fontSize = 14.sp,
                color = Color(0xFF827D7D),
                fontFamily = FontFamily(Font(Res.font.Inter)),
            )
            TextButton(
                onClick = onSignUpClick,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
            ) {
                Text(
                    text = PlatformStringHelper.getSignupLink(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xff88A4FF),
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))



        Spacer(modifier = Modifier.height(24.dp))


        Spacer(modifier = Modifier.weight(1f))
    }
    
    // Error Dialog
    uiState.errorMessage?.let { errorMessage ->
        AlertDialog(
            onDismissRequest = { onClearError() },
            title = {
                Text(
                    text = PlatformStringHelper.getLoginErrorTitle(),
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
                    onClick = { onClearError() }
                ) {
                    Text(
                        text = PlatformStringHelper.getOkButton(),
                        color = PrimaryColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}