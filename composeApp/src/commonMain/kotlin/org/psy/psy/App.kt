package org.psy.psy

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
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.ktor.http.ContentType
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.psy.psy.ui.theme.PsyCMpTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import org.psy.psy.ui.theme.WhiteColor
import psycmp.composeapp.generated.resources.Kalnia_Regular
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.back_png
import psycmp.composeapp.generated.resources.back_vect
import psycmp.composeapp.generated.resources.femal_illustration
import psycmp.composeapp.generated.resources.logo
import psycmp.composeapp.generated.resources.male_illustration
import psycmp.composeapp.generated.resources.top_image

@Composable
@Preview
fun App() {
    PsyCMpTheme {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = "roleSelection") {
            composable("roleSelection") {
                RoleSelectionScreen(
                    onSelectRole = { role ->

                    }
                )
            }
        }
    }
}

@Composable
fun RoleSelectionScreen(onSelectRole: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .safeContentPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier) {
            Image(
                painter = painterResource(Res.drawable.top_image),
                contentDescription = "Choose screen top illustration",
                modifier = Modifier.fillMaxWidth()
            )
            Image(
                painter = painterResource(Res.drawable.logo),
                contentDescription = "App logo",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .align(alignment = Alignment.Center)
            )
        }

        Text(
            text = "Choose Your Role",
            fontSize = 24.sp,
            fontFamily = FontFamily(Font(Res.font.Kalnia_Regular)),
            fontWeight = FontWeight.Normal,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            RoleSelectionCard(
                roleText = "Therapist",
                illustrationRes = Res.drawable.femal_illustration,
                onClick = { onSelectRole("Therapist") }
            )
            RoleSelectionCard(
                roleText = "Client",
                illustrationRes = Res.drawable.male_illustration,
                onClick = { onSelectRole("Client") }
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun RoleSelectionScreen(role: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .safeContentPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Selected: $role",
            fontSize = 24.sp,
            fontFamily = FontFamily(Font(Res.font.Kalnia_Regular)),
            fontWeight = FontWeight.Normal,
            color = Color.Black,
            modifier = Modifier.padding(top = 40.dp, bottom = 24.dp)
        )

        RoleSelectionCard(
            roleText = role,
            illustrationRes = if (role == "Therapist") Res.drawable.femal_illustration else Res.drawable.male_illustration,
            onClick = { /* TODO: navigate to respective flows */ }
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun RoleSelectionCard(
    roleText: String,
    illustrationRes: org.jetbrains.compose.resources.DrawableResource,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = WhiteColor)
    ) {
        // Cream background inside card
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5DC)) // Cream color
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Role text with Inter font
                Text(
                    text = roleText,
                    fontSize = 20.sp,
                    fontFamily =  FontFamily(Font(Res.font.Kalnia_Regular)), // Using SansSerif as placeholder for Inter
                    fontWeight = FontWeight.Medium,
                    color = PrimaryColor
                )
                
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Arrow icon in rounded secondary color box
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(20.dp)) // Fully rounded
                            .background(SecondaryColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painterResource(Res.drawable.back_vect),
                            contentDescription = "$roleText illustration",
                            modifier = Modifier.size(60.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    // Illustration
                    Image(
                        painter = painterResource(illustrationRes),
                        contentDescription = "$roleText illustration",
                        modifier = Modifier.size(60.dp)
                    )
                }
            }
        }
    }
}