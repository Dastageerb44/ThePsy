package org.psy.psy.presentation.screens.onboarding

import androidx.collection.mutableIntSetOf
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.psy.psy.data.models.UserRole
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.*

@Composable
fun OnboardingScreen(
    userRole: UserRole,
    onSkip: () -> Unit,
    onFinish: () -> Unit
) {

    val role by remember { mutableStateOf(userRole) }
    val index by remember { mutableIntStateOf(0) }
    val isCompleted by remember { mutableStateOf(false)  }


    if (isCompleted) {
        onFinish()
        return
    }

    val screens = getScreensForRole(role!!)
    val screen = screens[index]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Image(
                painter = painterResource(Res.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(72.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Image(
                painter = painterResource(screen.illustrationRes),
                contentDescription = null,
                modifier = Modifier.height(220.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = screen.heading,
                fontFamily = FontFamily(Font(Res.font.Kalnia_Bold)),
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Color(0xFF3A4A5A)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = screen.description,
                fontFamily = FontFamily(Font(Res.font.Inter)),
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                color = Color(0xFF6B7A8F)
            )
            Spacer(modifier = Modifier.height(32.dp))
            TabIndicators(currentIndex = index, total = screens.size)
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (index > 0) {
                    IconButton(onClick = {

                        // implement previous
                    }) {
                        Icon(
                            painter = painterResource(Res.drawable.back_vect),
                            contentDescription = "Back"
                        )
                    }
                } else {
                    Button(
                        onClick = {  onSkip() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "Skip",
                            fontFamily = FontFamily(Font(Res.font.Inter)),
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            color = Color(0xFF6B7A8F)
                        )
                        Icon(
                            painter = painterResource(Res.drawable.back_vect),
                            contentDescription = "Arrow"
                        )
                    }
                }
                Button(
                    onClick = {
                       // implement nex
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3A4A5A)),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = if (index < screens.size - 1) "Next" else "Finish",
                        fontFamily = FontFamily(Font(Res.font.Inter)),
                        fontWeight = FontWeight.Normal,
                        fontSize = 16.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

private data class OnboardingScreenData(
    val heading: String,
    val description: String,
    val illustrationRes: DrawableResource
)

private fun getScreensForRole(role: UserRole): List<OnboardingScreenData> {
    return if (role == UserRole.THERAPIST) {
        listOf(
            OnboardingScreenData(
                heading = "Our Vision",
                description = "Our vision is to make therapy accessible to as many people as possible during challenging times.",
                illustrationRes = Res.drawable.therapist_onboarding_1
            ),
            OnboardingScreenData(
                heading = "Your Psyche Companion",
                description = "Discover a safe space to talk, heal, and grow. We're here to support your journey—one step at a time.",
                illustrationRes = Res.drawable.therapist_onboardnig_2
            ),
            OnboardingScreenData(
                heading = "Support for your mental health, right at your fingertips",
                description = "• Choose between video, phone, or chat sessions\n• Response from a therapist within 24 hours\n• Risk and emotional check-ins before every session\n• Secure and GDPR-compliant\n• Three different subscription plans for various clients",
                illustrationRes = Res.drawable.therapist_onboardnig_3
            )
        )
    } else {
        listOf(
            OnboardingScreenData(
                heading = "Our Vision",
                description = "Our vision is to make therapy accessible to as many people as possible during challenging times.",
                illustrationRes = Res.drawable.client_onboarding_1
            ),
            OnboardingScreenData(
                heading = "Your Psyche Companion",
                description = "Discover a safe space to talk, heal, and grow. We're here to support your journey—one step at a time.",
                illustrationRes = Res.drawable.client_onboarding_2
            ),
            OnboardingScreenData(
                heading = "Support for your mental health, right at your fingertips",
                description = "• Choose between video, phone, or chat sessions\n• Response from a therapist within 24 hours\n• Risk and emotional check-ins before every session\n• Secure and GDPR-compliant\n• Three different subscription plans for various clients",
                illustrationRes = Res.drawable.cleint_onboarding_3
            )
        )
    }
}

@Composable
private fun TabIndicators(currentIndex: Int, total: Int) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        repeat(total) { i ->
            Box(
                modifier = Modifier
                    .size(if (i == currentIndex) 12.dp else 8.dp)
                    .background(
                        color = if (i == currentIndex) PrimaryColor else Color(0xffFCF9F2),
                        shape = RoundedCornerShape(50)
                    )
            )
            if (i < total - 1) Spacer(modifier = Modifier.width(8.dp))
        }
    }
}