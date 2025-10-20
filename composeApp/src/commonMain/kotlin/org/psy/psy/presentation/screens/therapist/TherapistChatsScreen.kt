package org.psy.psy.presentation.screens.therapist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.psy.psy.presentation.screens.chat.ChatViewModel
import org.koin.compose.koinInject
import org.psy.psy.domain.model.User
import org.psy.psy.utils.TimeProvider
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.outline_search_24
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Composable
fun TherapistChatsScreen(
    onNavigateToChat: (User) -> Unit,
    modifier: Modifier = Modifier
) {
    val chatViewModel: ChatViewModel = koinInject()
    val uiState = chatViewModel.uiState.collectAsState()
    LaunchedEffect(Unit) {
        chatViewModel.getTherapistConversations()
    }


    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 0.dp
        ) {
            Box(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),

                ) {
                Text(
                    text = "Recent Chats",
                    fontSize = 18.sp,
                    modifier = Modifier.align(alignment = Alignment.CenterStart),
                    fontWeight = FontWeight.Medium,
                    color = Color(0xff1B1A57),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )

                Spacer(modifier = Modifier.height(8.dp))

                Image(
                    modifier = Modifier.align(alignment = Alignment.CenterEnd),
                    painter = painterResource(Res.drawable.outline_search_24),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(color = Color(0xff4F5E7B))
                )
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val displayConversations = uiState.value.conversations
                items(displayConversations) { conversation ->
                    ConsultationRoomItem(
                        modifier = Modifier.clickable(onClick = {
                            onNavigateToChat(conversation)
                        }),
                        conversation = conversation,
                    )
                }
            }
        }
    }
}

@Composable
private fun ConsultationRoomItem(
    modifier: Modifier = Modifier,
    conversation: User
) {

    Box(
        modifier = modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(0.5f)
                .align(Alignment.CenterStart), verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.width(8.dp))

            Box(modifier = Modifier.size(50.dp)
                .background(
                    Color(0xFFF3F4F6),
                    shape = CircleShape,
                ), contentAlignment = Alignment.Center) {
                if (conversation.profilePicture != null) {
                    AsyncImage(
                        model = conversation.profilePicture, contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                    )
                } else {
                    Text(
                        text = (conversation.displayName ?: "U").split(" ").map { it.first() }
                            .joinToString(""),
                        fontSize = 18.sp,
                        modifier = Modifier,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6B7280),
                        textAlign = TextAlign.Center,
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
            }


            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = conversation.displayName ?: "Unknown Patient",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1F2937),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
        }

        Text(
            text = formatTime(conversation.lastMessage?.timestamp),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterEnd)
                .padding(end = 16.dp),
            color = Color(0xFF333333),
            fontFamily = FontFamily(Font(Res.font.Inter))
        )


    }


}


@OptIn(ExperimentalTime::class)
fun formatTime(timestamp: Timestamp?): String {
    if (timestamp == null) return ""

    // Convert Firestore timestamp to Instant
    val instant = Instant.fromEpochSeconds(timestamp.seconds, timestamp.nanoseconds)

    // Convert to local date time
    val localDateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())

    // Format as HH.mm
    val hours = localDateTime.hour.toString().padStart(2, '0')
    val minutes = localDateTime.minute.toString().padStart(2, '0')

    return "$hours.$minutes"
}

private fun formatTime(timestamp: Long?): String {
    if (timestamp == null) return ""

    val now = TimeProvider.currentTimeMillis()
    val diff = now - timestamp

    return when {
        diff < 60000 -> "Just now"
        diff < 3600000 -> "${diff / 60000}m ago"
        diff < 86400000 -> "${diff / 3600000}h ago"
        else -> "${diff / 86400000}d ago"
    }
}
