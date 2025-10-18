package org.psy.psy.presentation.screens.patient

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.domain.model.User
import org.psy.psy.presentation.components.UserProfileCircle
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun PatientProfileScreen(
    user: User?,
    onEditProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        // Header with profile image and edit button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Profile",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
            
            IconButton(
                onClick = onEditProfile,
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = PrimaryColor,
                        shape = androidx.compose.foundation.shape.CircleShape
                    )
            ) {
                Icon(
                    imageVector = Icons.Outlined.Edit,
                    contentDescription = "Edit Profile",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Profile Image Section
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            UserProfileCircle(
                user = user,
                onClick = onEditProfile,
                size = 120
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = user?.displayName ?: "Unknown User",
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1F2937),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
            
            Text(
                text = user?.email ?: "",
                fontSize = 16.sp,
                color = Color(0xFF6B7280),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Profile Details Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB))
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Personal Information",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1F2937),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Name
                ProfileDetailItem(
                    label = "Full Name",
                    value = user?.displayName ?: "Not provided"
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Email
                ProfileDetailItem(
                    label = "Email",
                    value = user?.email ?: "Not provided"
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Phone
                ProfileDetailItem(
                    label = "Phone Number",
                    value = user?.phoneNumber ?: "Not provided"
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Gender
                ProfileDetailItem(
                    label = "Gender",
                    value = user?.gender?.replaceFirstChar { it.uppercase() } ?: "Not provided"
                )
                
                if (user?.gender == "other" && !user.genderOther.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    ProfileDetailItem(
                        label = "Gender (Other)",
                        value = user.genderOther
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Therapy Type
                ProfileDetailItem(
                    label = "Therapy Type",
                    value = user?.patientDetails?.therapyType?.replaceFirstChar { it.uppercase() } ?: "Not specified"
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Role
                ProfileDetailItem(
                    label = "Account Type",
                    value = user?.getRole()?.name?.replaceFirstChar { it.uppercase() } ?: "Patient"
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Questionnaire Status
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F9FF))
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Questionnaire Status",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1F2937),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = if (user?.patientDetails?.questionnaireAnswers != null) {
                        "✅ Completed"
                    } else {
                        "⏳ Pending"
                    },
                    fontSize = 16.sp,
                    color = if (user?.patientDetails?.questionnaireAnswers != null) {
                        Color(0xFF059669)
                    } else {
                        Color(0xFFD97706)
                    },
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
    }
}

@Composable
private fun ProfileDetailItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF6B7280),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = value,
            fontSize = 16.sp,
            color = Color(0xFF1F2937),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )
    }
}
