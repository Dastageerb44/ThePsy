package org.psy.psy.presentation.screens.therapy

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.ui.theme.WhiteColor
import org.psy.psy.utils.PlatformStringHelper
import org.psy.psy.presentation.components.LanguageDropdown
import org.psy.psy.data.models.TherapyFor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Kalnia_Regular
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.back_vect
import psycmp.composeapp.generated.resources.logo
import psycmp.composeapp.generated.resources.top_image

@Composable
fun TherapyForScreen(onSelectTherapyFor: (TherapyFor) -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .safeContentPadding()
                .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Box(modifier = Modifier) {
            Image(
                contentScale = ContentScale.FillBounds,
                painter = painterResource(Res.drawable.top_image),
                contentDescription = "Therapy for screen top illustration",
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

        Text(
            text = PlatformStringHelper.getTherapyForTitle(),
            fontSize = 24.sp,
            fontFamily = FontFamily(Font(Res.font.Kalnia_Regular)),
            fontWeight = FontWeight.Normal,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 40.dp),
        )

        Spacer(modifier = Modifier.height(48.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            TherapyForCard(
                therapyText = PlatformStringHelper.getIndividualTherapyLabel(),
                subHeading = PlatformStringHelper.getIndividualTherapySubheading(),
                illustrationRes = PlatformStringHelper.getIndividualTherapyIllustration(),
                onClick = { onSelectTherapyFor(TherapyFor.INDIVIDUAL) },
            )


            TherapyForCard(
                therapyText = PlatformStringHelper.getCoupleTherapyLabel(),
                subHeading = PlatformStringHelper.getCoupleTherapySubheading(),
                illustrationRes = PlatformStringHelper.getCoupleTherapyIllustration(),
                onClick = { onSelectTherapyFor(TherapyFor.COUPLE) },
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun TherapyForCard(
    therapyText: String,
    subHeading: String = "",
    illustrationRes: DrawableResource,
    onClick: () -> Unit,
) {
   Box(modifier = Modifier

       .fillMaxWidth().wrapContentHeight()) {
        Card(
            modifier =
                Modifier
                    .clickable { onClick() }
                    .fillMaxWidth()
                    .height(100.dp)
                    ,
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            colors = CardDefaults.cardColors(containerColor = WhiteColor),
        ) {
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
            ) {

                Row(
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxHeight()
                        .fillMaxWidth(0.65f)
                        .clip(RoundedCornerShape(10))
                        .background(Color(0xFFF5F5DC))
                        .align(Alignment.CenterStart),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = therapyText,
                            fontSize = 20.sp,
                            fontFamily = FontFamily(Font(Res.font.Inter)),
                            fontWeight = FontWeight.Medium,
                            color = SecondaryColor,
                        )

                        Text(
                            text = subHeading,
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(Res.font.Inter)),
                            fontWeight = FontWeight.Normal,
                            color = Color(0xff817777),
                        )

                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Box(
                        modifier =
                            Modifier
                                .size(30.dp)
                                .border(1.dp, WhiteColor, RoundedCornerShape(50))
                                .clip(RoundedCornerShape(50))
                                .background(PrimaryColor),
                        contentAlignment = Alignment.Center,
                    ) {
                        Image(
                            painterResource(Res.drawable.back_vect),
                            contentDescription = "$therapyText illustration",
                            modifier = Modifier.size(16.dp, 15.dp),
                        )
                    }

                    Spacer(modifier = Modifier.width(24.dp))

                }

            }
        }
       Image(
           painter = painterResource(illustrationRes),
           contentDescription = "$therapyText illustration",
           modifier = Modifier
               .offset(y = (-40).dp)
               .align(Alignment.TopEnd)
               .size(134.dp, 150.dp),
       )
    }
}