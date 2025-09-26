package org.psy.psy.presentation.screens.get_to_know

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.utils.PlatformStringHelper
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Kalnia_Regular
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.ShipporiMincho_Regular
import psycmp.composeapp.generated.resources.intro_illustration
import psycmp.composeapp.generated.resources.let_get_to_know
import psycmp.composeapp.generated.resources.logo
import psycmp.composeapp.generated.resources.top_image

@Composable
fun GetToKnowScreen(onGetStartedClick: () -> Unit) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
        ) {
            Box(modifier = Modifier) {
                Image(
                    contentScale = ContentScale.FillBounds,
                    painter = painterResource(Res.drawable.top_image),
                    contentDescription = "Choose screen top illustration",
                    modifier = Modifier.fillMaxWidth()

                )
                Image(
                    painter = painterResource(Res.drawable.logo),
                    contentDescription = "App logo",
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .align(alignment = Alignment.Center),
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painter = painterResource(Res.drawable.let_get_to_know),
                contentDescription = "Intro Illustration",
                modifier =
                    Modifier
                        .width(2850.dp)
                        .padding(bottom = 242.dp),
            )
            Text(
                text = PlatformStringHelper.getGetToKnowTitle(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Normal,
                color = SecondaryColor,
                fontFamily = FontFamily(Font(Res.font.Kalnia_Regular)),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp),
            )
            Text(
                text = PlatformStringHelper.getGetToKnowDescription(),
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xff827D7D),
                fontFamily = FontFamily(Font(Res.font.Inter)),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 20.dp),
            )
            // Get Started Button
            RoundCornerButton(
                text = PlatformStringHelper.getLetsBeginButton(),
                onClick = onGetStartedClick,
                width = 145,
                backgroundColor = PrimaryColor,
            )

        }


}