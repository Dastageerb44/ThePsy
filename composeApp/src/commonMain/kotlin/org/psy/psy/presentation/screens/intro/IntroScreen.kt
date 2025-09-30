package org.psy.psy.presentation.screens.intro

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
// Removed LanguageDropdown - using simplified localization
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.ui.theme.PrimaryColor
import org.jetbrains.compose.resources.stringResource
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.Kalnia_Regular
import psycmp.composeapp.generated.resources.ShipporiMincho_Regular
import psycmp.composeapp.generated.resources.intro_illustration
import psycmp.composeapp.generated.resources.logo
import psycmp.composeapp.generated.resources.intro_title
import psycmp.composeapp.generated.resources.intro_subtitle
import psycmp.composeapp.generated.resources.get_started_button

@Composable
fun IntroScreen(onGetStartedClick: () -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(30.dp, Alignment.CenterVertically),
    ) {
        // Language Dropdown at the top
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            // Language selection removed
        }
        // Oval Container
        Box(
            modifier = Modifier.size(width = 300.dp, height = 520.dp),
            contentAlignment = Alignment.Center,
        ) {
            // Outer Oval
            Box(
                modifier =
                    Modifier
                        .size(width = 300.dp, height = 520.dp)
                        .clip(RoundedCornerShape(150.dp))
                        .background(Color(0xFFFBF9F1)),
                contentAlignment = Alignment.Center,
            ) {
                // Middle Oval
                Box(
                    modifier =
                        Modifier
                            .size(width = 280.dp, height = 500.dp)
                            .clip(RoundedCornerShape(140.dp))
                            .background(Color.White),
                    contentAlignment = Alignment.Center,
                ) {
                    // Inner Oval
                    Box(
                        modifier =
                            Modifier
                                .size(width = 272.dp, height = 492.dp)
                                .clip(RoundedCornerShape(136.dp))
                                .background(Color(0xFFFBF9F1)),
                        contentAlignment = Alignment.Center,
                    ) {
                        // Content inside
                        Column(
                            modifier =
                                Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 20.dp, vertical = 30.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Top,
                        ) {

                            Image(
                                painter = painterResource(Res.drawable.logo),
                                contentDescription = "Logo",
                                modifier =
                                    Modifier
                                        .size(width = 165.dp, height = 132.dp),
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Image(
                                painter = painterResource(Res.drawable.intro_illustration),
                                contentDescription = "Intro Illustration",
                                modifier =
                                    Modifier
                                        .width(200.dp)
                                        .padding(bottom = 25.dp),
                            )
                            Text(
                                text = stringResource(Res.string.intro_title),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color(0xFF374151),
                                fontFamily = FontFamily(Font(Res.font.Kalnia_Regular)),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(bottom = 8.dp),
                            )
                            Text(
                                text = stringResource(Res.string.intro_subtitle),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color(0xFF6B7280),
                                fontFamily = FontFamily(Font(Res.font.ShipporiMincho_Regular)),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(bottom = 20.dp),
                            )
                        }
                    }
                }
            }
        }

        // Get Started Button
        RoundCornerButton(
            text = stringResource(Res.string.get_started_button),
            onClick = onGetStartedClick,
            width = 145,
            backgroundColor = PrimaryColor,
        )
    }
}