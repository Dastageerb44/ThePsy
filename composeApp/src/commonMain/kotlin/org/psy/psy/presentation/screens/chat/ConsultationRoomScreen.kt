package org.psy.psy.presentation.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import dev.icerock.moko.permissions.DeniedAlwaysException
import dev.icerock.moko.permissions.DeniedException
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import dev.icerock.moko.permissions.microphone.RECORD_AUDIO
import dev.theolm.record.Record
import io.github.ismoy.imagepickerkmp.domain.config.CameraCaptureConfig
import io.github.ismoy.imagepickerkmp.domain.config.ImagePickerConfig
import io.github.ismoy.imagepickerkmp.domain.config.PermissionAndConfirmationConfig
import io.github.ismoy.imagepickerkmp.domain.models.CompressionLevel
import io.github.ismoy.imagepickerkmp.domain.models.MimeType
import io.github.ismoy.imagepickerkmp.presentation.ui.components.GalleryPickerLauncher
import io.github.ismoy.imagepickerkmp.presentation.ui.components.ImagePickerLauncher
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.Font
import org.koin.compose.koinInject
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.MessageType
import org.psy.psy.domain.model.User
import org.psy.psy.presentation.screens.chat.components.ChatInputBar
import org.psy.psy.presentation.screens.chat.components.VoiceMessagePlayer

import org.psy.psy.utils.readFileAsByteArray
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsultationRoomScreen(
    patient: User?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = Modifier.fillMaxSize()) {
        val chatViewModel: ChatViewModel = koinInject<ChatViewModel>()
        val uiState by chatViewModel.uiState.collectAsState()
        var messages by remember { mutableStateOf<List<ChatMessage>>(emptyList()) }

        var messageText by remember { mutableStateOf("") }
        var attachment by remember { mutableStateOf<String?>(null) }
        val listState = rememberLazyListState()
        var showBottomSheet by remember { mutableStateOf(false) }

        val permissionsControllerFactory = rememberPermissionsControllerFactory()
        val permissionsController: PermissionsController = remember(permissionsControllerFactory) {
            permissionsControllerFactory.createPermissionsController()
        }
        val coroutineScope = rememberCoroutineScope()

        val record = remember { Record }
        var isRecording by remember { mutableStateOf(false) }
        var recordingTime by remember { mutableStateOf(0L) }

        BindEffect(permissionsController)

        var showPermissionRationale by remember { mutableStateOf(false) }

        if (showPermissionRationale) {
            AlertDialog(
                onDismissRequest = { showPermissionRationale = false },
                title = { Text("Permission Required") },
                text = { Text("This app requires microphone access to record audio messages.") },
                confirmButton = {
                    Button(
                        onClick = {
                            showPermissionRationale = false
                            coroutineScope.launch { permissionsController.openAppSettings() }
                        }
                    ) {
                        Text("Open Settings")
                    }
                },
                dismissButton = {
                    Button(onClick = { showPermissionRationale = false }) {
                        Text("Cancel")
                    }
                }
            )
        }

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

        LaunchedEffect(isRecording) {
            if (isRecording) {
                while (true) {
                    delay(1000)
                    recordingTime += 1000
                }
            }
        }


        // Auto-scroll to bottom when new messages arrive
        LaunchedEffect(messages.size) {
            if (messages.isNotEmpty()) {
                listState.animateScrollToItem(messages.size - 1)
            }
        }

        var showCamera by remember { mutableStateOf(false) }
        var showGallery by remember { mutableStateOf(false) }
        var launchCamera by remember { mutableStateOf(false) }

        if (launchCamera) {
            LaunchedEffect(launchCamera) {
                showCamera = true
            }
        }
        var cameraPermissionGranted by remember { mutableStateOf(false) }

        LaunchedEffect(cameraPermissionGranted) {
            if (cameraPermissionGranted) {
                showCamera = true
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
                                        text = (uiState.otherUser?.displayName?.replace("Dr. ", "")
                                            ?: "U").split(" ")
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
                ChatInputBar(
                    isRecording = isRecording,
                    recordingTime = recordingTime,
                    messageText = messageText,
                    onMessageChange = { messageText = it },
                    onSendClick = {
                        if (messageText.isNotBlank() || attachment != null) {
                            chatViewModel.sendMessage(messageText, attachment)
                            messageText = ""
                            attachment = null
                        }
                    },
                    onMicClick = {
                        coroutineScope.launch {
                            try {
                                permissionsController.providePermission(Permission.RECORD_AUDIO)
                                record.startRecording()
                                isRecording = true
                            } catch (denied: DeniedException) {
                                showPermissionRationale = true
                            } catch (deniedAlways: DeniedAlwaysException) {
                                showPermissionRationale = true
                            }
                        }
                    },
                    onStopRecording = {
                        record.stopRecording()
                        isRecording = false
                        recordingTime = 0
                    },
                    onSendRecording = {
                        val audioPath = record.stopRecording()
                        isRecording = false
                        val audioFile = readFileAsByteArray(audioPath)
                        chatViewModel.sendAudioMessage(audioFile, recordingTime)
                        recordingTime = 0
                    },
                    onAttachmentClick = { showBottomSheet = true },
                )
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

        if (showCamera) {
            ImagePickerLauncher(
                config = ImagePickerConfig(
                    enableCrop = false, // Set to true if you want Crop option
                    onPhotoCaptured = { result ->
                        attachment = result.uri
                        println("Camera photo size: ${result.fileSize}KB")
                        showCamera = false
                    },
                    onError = { exception ->
                        showCamera = false
                        android.util.Log.d("1234", "ConsultationRoomScreen: " + exception.message)
                    },
                    onDismiss = {
                        showCamera = false
                        launchCamera = false
                    },
                    // It is possible to compress images, by default it is with low compression in the library
                    cameraCaptureConfig = CameraCaptureConfig(
                        compressionLevel = CompressionLevel.HIGH
                    )

                )
            )
        }



        if (showGallery) {
            GalleryPickerLauncher(
                onPhotosSelected = { photos ->
                    attachment = photos.firstOrNull()?.uri
                    showGallery = false
                },
                onError = { error ->
                    showGallery = false
                },
                onDismiss = {
                    println("User cancelled or dismissed the picker")
                    showGallery = false // Reset state when user doesn't select anything
                },
                enableCrop = false, // Set to true if you want Crop option
                allowMultiple = false, // False for single selection
                mimeTypes = listOf(MimeType.IMAGE_ALL),// Optional: filter by type
            )
        }


        if (showBottomSheet) {
            ModalBottomSheet(

                onDismissRequest = { showBottomSheet = false },
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .background(color = Color.White)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "Choose an option",
                        fontFamily = FontFamily(Font(Res.font.Inter)),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Button(onClick = {
                            showBottomSheet = false
                            launchCamera = true
                        }) {
                            Text("Take Photo", fontFamily = FontFamily(Font(Res.font.Inter)))
                        }
                        Button(onClick = { showGallery = true }) {
                            Text(
                                "Choose from Gallery",
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )
                        }
                    }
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
                when (message.messageType) {
                    MessageType.AUDIO -> {
                        message.attachmentUrl?.let {
                            VoiceMessagePlayer(
                                url = it,
                                duration = message.audioDuration ?: 0,
                                isCurrentUser = isCurrentUser
                            )
                        }
                    }

                    else -> {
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
        }
    }

