package org.psy.psy.presentation.screens.role

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.ui.theme.WhiteColor
import org.psy.psy.utils.PlatformStringHelper
import org.psy.psy.presentation.components.LanguageDropdown
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Kalnia_Regular
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.back_vect
import psycmp.composeapp.generated.resources.femal_illustration
import psycmp.composeapp.generated.resources.logo
import psycmp.composeapp.generated.resources.male_illustration
import psycmp.composeapp.generated.resources.top_image
import psycmp.composeapp.generated.resources.role_selection_title
import psycmp.composeapp.generated.resources.therapist_role_label
import psycmp.composeapp.generated.resources.client_role_label
import org.psy.psy.data.models.UserRole

@Composable
fun RoleSelectionScreen(onSelectRole: (UserRole) -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .safeContentPadding()
                .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Language dropdown at the top
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            LanguageDropdown()
        }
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

        Text(
            text = PlatformStringHelper.getRoleSelectionTitle(),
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
            RoleSelectionCard(
                roleText = PlatformStringHelper.getTherapistRoleLabel(),
                illustrationRes = Res.drawable.femal_illustration,
                onClick = { onSelectRole(UserRole.THERAPIST) },
            )
            RoleSelectionCard(
                roleText = PlatformStringHelper.getClientRoleLabel(),
                illustrationRes = Res.drawable.male_illustration,
                onClick = { onSelectRole(UserRole.PATIENT) },
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun RoleSelectionCard(
    roleText: String,
    illustrationRes: DrawableResource,
    onClick: () -> Unit,
) {
    Card(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clickable { onClick() },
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
                Text(
                    text = roleText,
                    fontSize = 20.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter)), // Using SansSerif as placeholder for Inter
                    fontWeight = FontWeight.Medium,
                    color = SecondaryColor,
                )

                Spacer(modifier = Modifier.width(12.dp))

                Box(
                    modifier =
                        Modifier
                            .size(30.dp)
                            .clip(RoundedCornerShape(50)) // Fully rounded
                            .background(PrimaryColor),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        painterResource(Res.drawable.back_vect),
                        contentDescription = "$roleText illustration",
                        modifier = Modifier.size(16.dp, 15.dp),
                    )
                }

                Spacer(modifier = Modifier.width(24.dp))
            }


            Box(modifier = Modifier
                .fillMaxHeight()
                .width(112.dp)
                .align(alignment = Alignment.CenterEnd)) {
                Image(
                    painter = painterResource(illustrationRes),
                    contentDescription = "$roleText illustration",
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }
}