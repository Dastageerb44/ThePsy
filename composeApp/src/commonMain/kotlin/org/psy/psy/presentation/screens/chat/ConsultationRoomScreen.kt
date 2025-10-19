package org.psy.psy.presentation.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.jetbrains.compose.resources.Font
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.User
import org.koin.compose.koinInject
import org.psy.psy.data.models.UserRole
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

import org.psy.psy.util.rememberCameraManager
import org.psy.psy.util.rememberGalleryManager
import org.psy.psy.util.SharedImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsultationRoomScreen(
    patient: User?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val chatViewModel: ChatViewModel = koinInject<ChatViewModel>()
    val uiState by chatViewModel.uiState.collectAsState()
    var messages by remember { mutableStateOf<List<ChatMessage>>(emptyList()) }

    var messageText by remember { mutableStateOf("") }
    var attachment by remember { mutableStateOf<SharedImage?>(null) }
    val listState = rememberLazyListState()
    var showBottomSheet by remember { mutableStateOf(false) }

    // Start listening to messages when screen loads
    LaunchedEffect(uiState.conversationId) {
        uiState.conversationId?.let {
            chatViewModel.messages(it).collect {
                messages = it
            }
        }
    }

    LaunchedEffect(Unit) {
        chatViewModel.initConversation(patient)
    }


    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    val galleryManager = rememberGalleryManager {
        attachment = it
        showBottomSheet = false
    }
    val cameraManager = rememberCameraManager {
        attachment = it
        showBottomSheet = false
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                Text("Choose an option", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Button(onClick = { cameraManager.launch() }) {
                        Text("Take Photo")
                    }
                    Button(onClick = { galleryManager.launch() }) {
                        Text("Choose from Gallery")
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            Surface(
                modifier = Modifier

                    .height(60.dp)
                    .fillMaxWidth(),
                color = Color.White,
                shadowElevation = 1.dp
            ) {
                Box(
                    modifier = Modifier
                        .background(color = Color.White)
                        .fillMaxWidth(),

                    ) {
                    Row(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .fillMaxWidth(0.5f), verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.width(8.dp))


                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowLeft,
                            contentDescription = "Back",
                            tint = Color(0xFF374151),
                            modifier = Modifier.size(24.dp)
                        )

                        Spacer(modifier = Modifier.width(16.dp))


                        Box(
                            modifier = Modifier.size(40.dp)
                                .background(
                                    Color(0xFFF3F4F6),
                                    shape = CircleShape,
                                ), contentAlignment = Alignment.Center
                        ) {
                            if (uiState.otherUser?.profilePicture != null) {
                                AsyncImage(
                                    model = uiState.otherUser?.profilePicture,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .fillMaxSize()
                                )
                            } else {
                                Text(
                                    text = (uiState.otherUser?.displayName ?: "U").split(" ")
                                        .map { it.first() }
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
                            text = uiState.otherUser?.displayName ?: "Unknown Patient",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1F2937),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    }

                    Row(
                        modifier = Modifier.align(Alignment.CenterEnd),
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

                        Spacer(modifier = Modifier.width(16.dp))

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

                        Spacer(modifier = Modifier.width(16.dp))

                    }
                }


            }
        },
        bottomBar = {
            // Input Area
            Surface(
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.ime)
                    .fillMaxWidth(),
                color = Color.White,
                shadowElevation = 0.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    attachment?.let {
                        Box(modifier = Modifier.weight(1f)) {
                            AsyncImage(
                                model = it,
                                contentDescription = null,
                                modifier = Modifier.fillMaxWidth().height(100.dp)
                            )
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Remove attachment",
                                modifier = Modifier.align(Alignment.TopEnd).clickable { attachment = null }
                            )
                        }
                    }

                    IconButton(
                        onClick = { showBottomSheet = true },
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                Color(0xFFF3F4F6),
                                shape = androidx.compose.foundation.shape.CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Add,
                            contentDescription = "Video",
                            tint = Color(0xFF6B7280),
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    // Text input
                    TextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        modifier = Modifier.weight(1f)

                        ,
                        placeholder = {
                            Text(
                                text = "Type here...",
                                color = Color(0xFF9CA3AF),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = Color(0xFF1F2937),
                            unfocusedTextColor = Color(0xFF1F2937),
                            focusedContainerColor = Color(0xFFFCF9F2),
                            unfocusedContainerColor = Color(0xFFFCF9F2),
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(24.dp),
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    )

                    Box(
                        modifier = Modifier

                            .clickable() {
                                if (messageText.isNotBlank() || attachment != null) {
                                    chatViewModel.sendMessage(messageText, attachment)
                                    messageText = ""
                                    attachment = null
                                } else {
                                    // TODO: Implement voice message
                                }
                            }
                            .size(48.dp).background(
                            color = PrimaryColor, shape = RoundedCornerShape(50)
                        ), contentAlignment = Alignment.Center
                    ) {
                        if (messageText.isNotBlank()) {
                            Icon(
                                imageVector = Icons.Filled.Send,
                                contentDescription = "Send",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Filled.Mic,
                                contentDescription = "Voice",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                state = listState,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(messages) { message ->
                    ChatMessageItem(
                        message = message,
                        isCurrentUser = message.senderId == uiState.currentUser?.uid,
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
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isCurrentUser) Arrangement.End else Arrangement.Start
    ) {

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
            Column {
                if (message.attachmentUrl != null) {
                    AsyncImage(
                        model = message.attachmentUrl,
                        contentDescription = null,
                        modifier = Modifier.height(200.dp)
                    )
                }
                Text(
                    text = message.message,
                    fontSize = 14.sp,
                    color = if (isCurrentUser) Color.White else Color(0xFF383838),
                    lineHeight = 20.sp,
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )
            }
        }
    }
}
