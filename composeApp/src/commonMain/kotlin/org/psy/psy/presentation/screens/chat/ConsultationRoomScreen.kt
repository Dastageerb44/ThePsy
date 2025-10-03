package org.psy.psy.presentation.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.MessageType
import org.psy.psy.domain.model.User
import org.psy.psy.domain.model.UserProfile
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.koin.compose.koinInject
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsultationRoomScreen(
    chatRoomId: String,
    otherParticipant: User?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val authViewModel: AuthViewModel = koinInject()
    val chatViewModel: ChatViewModel = koinInject()
    val currentUser by authViewModel.currentUser.collectAsState()
    val messages by chatViewModel.messages.collectAsState()
    val isLoading by chatViewModel.isLoading.collectAsState()
    val errorMessage by chatViewModel.errorMessage.collectAsState()
    
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    
    // Start listening to messages when screen loads
    LaunchedEffect(chatRoomId) {
        chatViewModel.startListeningToMessages(chatRoomId)
    }
    
    // Mark messages as read when screen is visible
    LaunchedEffect(currentUser?.uid) {
        currentUser?.uid?.let { userId ->
            chatViewModel.markMessagesAsRead(userId)
        }
    }
    
    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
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
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                Color(0xFFF3F4F6),
                                shape = androidx.compose.foundation.shape.CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowLeft,
                            contentDescription = "Back",
                            tint = Color(0xFF374151),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { /* TODO: Implement phone call */ },
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    Color(0xFFF3F4F6),
                                    shape = androidx.compose.foundation.shape.CircleShape
                                )
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Phone,
                                contentDescription = "Phone",
                                tint = Color(0xFF6B7280),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(8.dp))
                        
                        IconButton(
                            onClick = { /* TODO: Implement video call */ },
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    Color(0xFFF3F4F6),
                                    shape = androidx.compose.foundation.shape.CircleShape
                                )
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Videocam,
                                contentDescription = "Video",
                                tint = Color(0xFF6B7280),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(8.dp))
                        
                        IconButton(
                            onClick = { /* TODO: Implement more options */ },
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    Color(0xFFF3F4F6),
                                    shape = androidx.compose.foundation.shape.CircleShape
                                )
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.MoreVert,
                                contentDescription = "More",
                                tint = Color(0xFF6B7280),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Title section
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = otherParticipant?.displayName ?: "Consultation Room",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1F2937),
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                    
                    Text(
                        text = "Consultation Room",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF6B7280),
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                    
                    Text(
                        text = "You can now tell the doctor your problems",
                        fontSize = 12.sp,
                        color = Color(0xFF9CA3AF),
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                }
            }
        }
        
        // Messages
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.White)
        ) {
            if (isLoading && messages.isEmpty()) {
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
                        .padding(horizontal = 16.dp, vertical = 24.dp),
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(messages) { message ->
                        ChatMessageItem(
                            message = message,
                            isCurrentUser = message.senderId == currentUser?.uid,
                            otherParticipant = otherParticipant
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
        
        // Input Area
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 1.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                IconButton(
                    onClick = { /* TODO: Implement attachment */ },
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            Color(0xFFF3F4F6),
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Add,
                        contentDescription = "Add",
                        tint = Color(0xFF6B7280),
                        modifier = Modifier.size(20.dp)
                    )
                }
                
                // Text input
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            Color(0xFFFCF9F2),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text(
                                text = "Type a message...",
                                color = Color(0xFF9CA3AF),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = Color(0xFF1F2937),
                            unfocusedTextColor = Color(0xFF1F2937),
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    )
                    
                    IconButton(
                        onClick = { /* TODO: Implement voice message */ }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Mic,
                            contentDescription = "Voice",
                            tint = Color(0xFF9CA3AF),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                
                // Send button
                Button(
                    onClick = {
                        if (messageText.isNotBlank()) {
                            currentUser?.let { user ->
                                val senderProfile = UserProfile(
                                    uid = user.uid,
                                    displayName = user.displayName,
                                    email = user.email,
                                    role = user.role,
                                    isOnline = true
                                )
                                chatViewModel.sendMessage(
                                    content = messageText,
                                    senderId = user.uid,
                                    senderProfile = senderProfile
                                )
                                messageText = ""
                            }
                        }
                    },
                    modifier = Modifier.height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFAAD7D9)
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Send,
                        contentDescription = "Send",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ChatMessageItem(
    message: ChatMessage,
    isCurrentUser: Boolean,
    otherParticipant: User?
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isCurrentUser) Arrangement.End else Arrangement.Start
    ) {
        if (!isCurrentUser) {
            // Other user avatar
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFCCFBF1),
                                Color(0xFFB2F5EA)
                            )
                        ),
                        shape = androidx.compose.foundation.shape.CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "👩‍⚕️",
                    fontSize = 20.sp
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
        }
        
        Column(
            horizontalAlignment = if (isCurrentUser) Alignment.End else Alignment.Start
        ) {
            if (!isCurrentUser) {
                Text(
                    text = otherParticipant?.displayName ?: "User",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1F2937),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Text(
                    text = "10 minutes ago", // TODO: Format timestamp
                    fontSize = 12.sp,
                    color = Color(0xFF9CA3AF),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
                
                Spacer(modifier = Modifier.height(4.dp))
            }
            
            Box(
                modifier = Modifier
                    .background(
                        color = if (isCurrentUser) Color(0xFFAAD7D9) else Color(0xFFFCF9F2),
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isCurrentUser) 16.dp else 4.dp,
                            bottomEnd = if (isCurrentUser) 4.dp else 16.dp
                        )
                    )
                    .padding(16.dp)
            ) {
                        Text(
                            text = message.message,
                    fontSize = 14.sp,
                    color = if (isCurrentUser) Color.White else Color(0xFF383838),
                    lineHeight = 20.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
            
            if (isCurrentUser) {
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = "10 minutes ago", // TODO: Format timestamp
                    fontSize = 12.sp,
                    color = Color(0xFF9CA3AF),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
    }
}
