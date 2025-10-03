package org.psy.psy.presentation.screens.therapist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Circle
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
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.UserProfile
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.chat.ChatViewModel
import org.koin.compose.koinInject
import org.psy.psy.utils.TimeProvider
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun TherapistChatsScreen(
    onNavigateToChat: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val authViewModel: AuthViewModel = koinInject()
    val chatViewModel: ChatViewModel = koinInject()
    val currentUser by authViewModel.currentUser.collectAsState()
    val conversations by chatViewModel.conversations.collectAsState()
    val isLoading by chatViewModel.isLoading.collectAsState()
    val errorMessage by chatViewModel.errorMessage.collectAsState()
    
    // Load conversations when user is available
    LaunchedEffect(currentUser?.uid) {
        currentUser?.uid?.let { userId ->
            chatViewModel.loadConversations(userId)
        }
    }
    
    // Mock conversations for fallback - remove this when real data is working
    val mockConversations = remember {
        listOf(
                        Conversation(
                            conversationId = "room1",
                            therapistId = currentUser?.uid ?: "therapist-1",
                            patientId = "patient-1",
                            participants = listOf(
                                UserProfile(
                                    uid = "patient-1",
                                    displayName = "Mary Johnson",
                                    email = "mary@example.com",
                                    role = org.psy.psy.data.models.UserRole.PATIENT
                                )
                            ),
                            lastMessage = org.psy.psy.domain.model.ChatMessage(
                                id = "msg1",
                                conversationId = "room1",
                                message = "It's been 2 months since I passed out of my college.",
                                timestamp = TimeProvider.currentTimeMillis() - 480000,
                                senderId = "patient-1",
                                senderRole = org.psy.psy.data.models.UserRole.PATIENT
                            ),
                            lastSeen = TimeProvider.currentTimeMillis() - 480000,
                            isActive = true
                        ),
            Conversation(
                conversationId = "room2",
                therapistId = currentUser?.uid ?: "therapist-1",
                patientId = "patient-2",
                participants = listOf(
                    UserProfile(
                        uid = "patient-2",
                        displayName = "John Smith",
                        email = "john@example.com",
                        role = org.psy.psy.data.models.UserRole.PATIENT
                    )
                ),
                lastMessage = org.psy.psy.domain.model.ChatMessage(
                    id = "msg2",
                    conversationId = "room2",
                    message = "I've been having trouble sleeping lately.",
                    timestamp = TimeProvider.currentTimeMillis() - 3600000,
                    senderId = "patient-2",
                    senderRole = org.psy.psy.data.models.UserRole.PATIENT
                ),
                lastSeen = TimeProvider.currentTimeMillis() - 3600000,
                isActive = true
            ),
            Conversation(
                conversationId = "room3",
                therapistId = currentUser?.uid ?: "therapist-1",
                patientId = "patient-3",
                participants = listOf(
                    UserProfile(
                        uid = "patient-3",
                        displayName = "Sarah Wilson",
                        email = "sarah@example.com",
                        role = org.psy.psy.data.models.UserRole.PATIENT
                    )
                ),
                lastMessage = org.psy.psy.domain.model.ChatMessage(
                    id = "msg3",
                    conversationId = "room3",
                    message = "Thank you for the session today.",
                    timestamp = TimeProvider.currentTimeMillis() - 7200000,
                    senderId = "patient-3",
                    senderRole = org.psy.psy.data.models.UserRole.PATIENT
                ),
                lastSeen = TimeProvider.currentTimeMillis() - 7200000,
                isActive = true
            )
        )
    }
    
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 1.dp
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Consultation Rooms",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1F2937),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Active conversations with your patients",
                    fontSize = 16.sp,
                    color = Color(0xFF6B7280),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
        
        // Consultation rooms list
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            if (isLoading && conversations.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Use real conversations if available, otherwise use mock data
                    val displayConversations = if (conversations.isNotEmpty()) conversations else mockConversations
                    items(displayConversations) { conversation ->
                        ConsultationRoomItem(
                            conversation = conversation,
                                    onClick = { onNavigateToChat(conversation.conversationId) }
                        )
                    }
                }
            }
            
            // Error message
            errorMessage?.let { error ->
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp)
                ) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = error,
                            modifier = Modifier.padding(16.dp),
                            color = Color(0xFFD32F2F),
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ConsultationRoomItem(
    conversation: Conversation,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Patient avatar
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        Color(0xFFF3F4F6),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = (conversation.participants.firstOrNull()?.displayName ?: "U").split(" ").map { it.first() }.joinToString(""),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6B7280),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Room info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = conversation.participants.firstOrNull()?.displayName ?: "Unknown Patient",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1F2937),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                            Text(
                                text = conversation.lastMessage?.message ?: "No messages yet",
                    fontSize = 14.sp,
                    color = Color(0xFF6B7280),
                    fontFamily = FontFamily(Font(Res.font.Inter)),
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
            }
            
            // Status and time
            Column(
                horizontalAlignment = Alignment.End
            ) {
                // Online status
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Circle,
                        contentDescription = "Status",
                        tint = if (conversation.isActive) Color(0xFF10B981) else Color(0xFF6B7280),
                        modifier = Modifier.size(8.dp)
                    )
                    
                    Spacer(modifier = Modifier.width(4.dp))
                    
                    Text(
                        text = if (conversation.isActive) "Active" else "Offline",
                        fontSize = 12.sp,
                        color = if (conversation.isActive) Color(0xFF10B981) else Color(0xFF6B7280),
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                            Text(
                                text = formatTime(conversation.lastSeen),
                    fontSize = 12.sp,
                    color = Color(0xFF9CA3AF),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
    }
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
