package org.psy.psy.presentation.screens.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

import dev.gitlive.firebase.firestore.Timestamp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.koin.compose.koinInject
import org.psy.psy.domain.model.Notification
import org.psy.psy.domain.model.NotificationType

import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun NotificationScreen(onBackPress:() -> Unit) {

    val viewModel: NotificationViewModel = koinInject()
    val authViewModel: AuthViewModel = koinInject()
    val notifications by viewModel.notifications.collectAsState()
    val currentUser by authViewModel.currentUser.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {

        Box(modifier = Modifier.fillMaxWidth()

            .offset(x = (150).dp, y = (-90).dp)
            .fillMaxHeight(0.5f).background(color = Color(0xff92C7CF).copy(alpha = 0.2f), shape = CircleShape)) {

        }

        Box(modifier = Modifier.fillMaxWidth()

            .offset(y = (-150).dp)
            .fillMaxHeight(0.5f).background(color = Color(0xffAAD7D9,).copy(alpha = 0.2f), shape = CircleShape)) {

        }



        Column(modifier = Modifier.fillMaxWidth()) {
            IconButton(
                onClick = onBackPress,
                modifier = Modifier
            ) {
                Icon(
                    Icons.AutoMirrored.Default.ArrowBackIos,
                    contentDescription = "Close",
                    tint = Color.Gray
                )
            }
            NotificationHeader()
            Spacer(modifier = Modifier.height(32.dp)) // mb-8
            NotificationList(notifications = notifications, currentUserRole = currentUser?.role)
        }
    }
}

@Composable
fun NotificationHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Notification",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937), // text-gray-800
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(48.dp)) // Spacer to balance the IconButton
    }
}

@Composable
fun NotificationList(notifications: List<Notification>, currentUserRole: String?) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp) // space-y-4
    ) {
        items(notifications) { notification ->
            NotificationItem(notification = notification, currentUserRole = currentUserRole)
        }
    }
}


private fun formatTimeAgo(timestamp: Timestamp): String {
    val now = Timestamp.now()
    val diff = now.seconds - timestamp.seconds

    return when {
        diff < 60 -> "just now"
        diff < 3600 -> "${diff / 60}m ago"
        diff < 86400 -> "${diff / 3600}h ago"
        else -> "${diff / 86400}d ago"
    }
}

@Composable
fun NotificationItem(notification: Notification, currentUserRole: String?) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp), // p-4
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp) // space-x-4
        ) {
            NotificationIcon(type = notification.type)
            Column {
                val message = if (notification.message.contains("[role]")) {
                    if (currentUserRole == "PATIENT") {
                        notification.message.replace("[role]", "therapist")
                    } else {
                        notification.message.replace("[role]", "patient")
                    }
                } else {
                    notification.message
                }
                Text(
                    text = message,
                    color = Color(0xff595555), // text-gray-700
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                    lineHeight = 22.sp
                )
                Spacer(modifier = Modifier.height(4.dp)) // mt-1
                Text(
                    text = formatTimeAgo(notification.timeAgo),
                    color = Color(0xff6C6C6C), // text-gray-400
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
}

@Composable
fun NotificationIcon(type: NotificationType) {
    Box(
        modifier = Modifier.size(48.dp), // w-12 h-12
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(Color(0xFFECFEFF)) // bg-cyan-50
                .border(2.dp, PrimaryColor, CircleShape), // border-cyan-100
            contentAlignment = Alignment.Center
        ) {
            when (type) {
                NotificationType.WELLNESS_TIP -> {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = "Wellness Tip",
                        tint = Color(0xFF06B6D4), // text-cyan-500
                        modifier = Modifier.size(28.dp)
                    )
                }
                else -> { // DOCTOR or GENERIC
                    Icon(Icons.Default.Person, contentDescription = "User")
                }
            }
        }

    }
}