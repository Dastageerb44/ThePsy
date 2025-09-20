package org.psy.psy.presentation.screens.onboarding

import androidx.collection.mutableIntSetOf
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.ArrowForwardIos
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.psy.psy.data.models.UserRole
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.ui.theme.WhiteColor
import psycmp.composeapp.generated.resources.*

@Composable
fun OnboardingScreen(
    userRole: UserRole,
    onSkip: () -> Unit,
    onFinish: () -> Unit
) {


    val role by remember { mutableStateOf(userRole) }
    var index by remember { mutableIntStateOf(0) }
    var isCompleted by remember { mutableStateOf(false) }

    if (isCompleted) {
        onFinish()
        return
    }

    val screens = getScreensForRole(role!!)
    val screen = screens[index]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White), contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            Image(
                painter = painterResource(Res.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(168.dp,120.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))


            if (role == UserRole.PATIENT && index == 2) {
                Box(modifier = Modifier
                    .fillMaxWidth(), contentAlignment = Alignment.Center) {

                    Image(
                        painter = painterResource(screen.illustrationRes),
                        contentDescription = null,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .offset(y = (-60).dp)
                            .size(249.dp, 210.dp)
                    )

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = screen.heading,
                            fontFamily = FontFamily(Font(Res.font.Kalnia_Medium)),
                            fontWeight = FontWeight.Medium,
                            fontSize = 22.sp,
                            color = SecondaryColor,
                            textAlign = TextAlign.Center, modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 50.dp)
                        )
                        Spacer(modifier = Modifier.height(60.dp))

                        val descriptionList = screen. description.trimIndent().split("\n")

                        descriptionList.forEach { item ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(0.5f)
                                    .padding(start = 24.dp)
                                    .padding(vertical = 4.dp)
                            ) {
                                Text(
                                    text = "•",
                                    fontFamily = FontFamily(Font(Res.font.Inter)),
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 14.sp,
                                    color = PrimaryColor,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Text(
                                    text = item,
                                    fontFamily = FontFamily(Font(Res.font.Inter)),
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Start,
                                    color = PrimaryColor,
                                    modifier = Modifier.weight(1f) // so it wraps nicely
                                )
                            }
                        }
                    }

                }

            } else {


                Image(
                    painter = painterResource(screen.illustrationRes),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(horizontal = 24.dp)
                        .fillMaxWidth()

                        .height(280.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(

                    text = screen.heading,
                    fontFamily = FontFamily(Font(Res.font.Kalnia_Regular)),
                    fontWeight = FontWeight.Normal,
                    fontSize = 22.sp,
                    color = SecondaryColor
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = screen.description,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = PrimaryColor,
                    modifier = Modifier
                        .padding(horizontal = 36.dp)
                )
                Spacer(modifier = Modifier.height(32.dp))


            }

            TabIndicators(currentIndex = index, total = screens.size)

            Spacer(modifier = Modifier.height(32.dp))


        }

        Box(modifier = Modifier
            .padding(horizontal = 24.dp, vertical = 100.dp)
            .align(Alignment.BottomStart)
            .fillMaxWidth()) {

            Box(modifier = Modifier
                .background(color = PrimaryColor, shape = RoundedCornerShape(50))
                .align(alignment = Alignment.CenterStart)
                .clickable(indication = null, interactionSource = remember {  MutableInteractionSource() }) {
                    if (index > 0) {
                        index--
                    }else {
                        onSkip()
                    }
                }
                .size(58.dp,31.dp), contentAlignment = Alignment.Center) {

                if (index > 0) {
                    Icon(
                        modifier = Modifier.size(14.dp,28.dp),
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = "Arrow",
                        tint = Color.White
                    )
                } else {

                    Text(
                        text = "Skip",
                        fontFamily = FontFamily(Font(Res.font.Inter)),
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp,
                        color = Color.White
                    )
                }
            }

            Box(modifier = Modifier
                .border(color =
                    if (index < screens.size - 1)
                        PrimaryColor else Color.Transparent,
                    width = 1.dp, shape = RoundedCornerShape(50))
                .background(color = WhiteColor, shape = RoundedCornerShape(50))
                .align(alignment = Alignment. CenterEnd)
                .clickable(indication = null, interactionSource = remember {  MutableInteractionSource() }) {
                    if (index < screens.size - 1) {
                        index++
                    } else {
                        isCompleted = true
                    }
                }
                .size(58.dp,31.dp), contentAlignment = Alignment.Center) {

                if (index < screens.size - 1) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                        contentDescription = "Arrow",
                        tint = PrimaryColor,
                        modifier = Modifier.size(14.dp,28.dp)
                    )
                } else {
                    Text(
                        text = "Finish",
                        fontFamily = FontFamily(Font(Res.font.Inter)),
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        color = PrimaryColor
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
                heading = "Stay Connected, Your Way",
                description = "Chat, voice, or video — choose how you communicate with clients. Seamless, secure, and flexible support at your fingertips.",
                illustrationRes = Res.drawable.therapist_onboarding_1
            ),
            OnboardingScreenData(
                heading = "Set your schedule with Ease",
                description = "Update your availability effortlessly using our smart calendar. Manage your time the way it works best for you..",
                illustrationRes = Res.drawable.therapist_onboardnig_2
            ),
            OnboardingScreenData(
                heading = "Never Miss What Matters",
                description = "Get gentle reminders for upcoming sessions, reschedules, and important updates — all in real time..",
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
                description = "Choose between video, phone, or chat sessions\nResponse from       a therapist within 24 hours\nRisk and emotional check-ins before every session\nSecure and GDPR-compliant\nThree different subscription plans for various clients",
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