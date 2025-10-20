package org.psy.psy.presentation.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.ChatRepository
import org.psy.psy.data.StorageService
import org.psy.psy.domain.usecase.chat.GetUserProfileUseCase
import org.psy.psy.domain.model.MessageType

data class ChatUiState(
    val conversations: List<User> = emptyList(),
    val otherUser: User? = null,
    val currentUser: User? = null,
    val conversationId: String? = null
)


class ChatViewModel(
    private val chatRepository: ChatRepository,
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val localStorageService: LocalStorageService,
//    private val storageService: StorageService
) : ViewModel() {
    
    fun messages(conversationId: String): Flow<List<ChatMessage>> = chatRepository.listenToMessages(conversationId)


    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()


    fun getTherapistConversations() = viewModelScope.launch {
        println("get conversations")
        val response = chatRepository.getConversations()

        _uiState.update { it.copy(conversations = response) }
    }

    fun initConversation(patient: User?) = viewModelScope.launch {
        if (patient == null) {
            val therapist = localStorageService.getMatchedTherapist()
            val currentUser = localStorageService.getUserData()
            _uiState.update { it.copy(otherUser = therapist?.copy(displayName = "Dr ."+therapist.displayName)

                , currentUser = currentUser, conversationId = localStorageService.getUserData()?.patientDetails?.conversationId) }
        } else {
            val currentUser = localStorageService.getUserData()
            _uiState.update { it.copy(
                conversationId = patient.patientDetails?.conversationId, otherUser = patient, currentUser = currentUser) }
        }
    }

    fun sendMessage(messageText: String, attachmentUri: String?) {
        viewModelScope.launch {
            val currentUser = uiState.value.currentUser ?: return@launch
            val conversationId = uiState.value.conversationId ?: return@launch

            var attachmentUrl: String? = null
            var messageType = MessageType.TEXT

//            if (attachmentUri != null) {
//                attachmentUrl = storageService.uploadImage(attachmentUri)
//                messageType = MessageType.IMAGE
//            }

            val message = ChatMessage(
                conversationId = conversationId,
                message = messageText,
                senderId = currentUser.uid ?: "",
                attachmentUrl = attachmentUrl,
                messageType = messageType
            )

            chatRepository.sendMessage(message)
        }
    }

    fun sendAudioMessage(audioFile: ByteArray, duration: Long) {
        viewModelScope.launch {
            val currentUser = uiState.value.currentUser ?: return@launch
            val conversationId = uiState.value.conversationId ?: return@launch

//            val audioUrl = storageService.uploadAudioFile(audioFile)

            val message = ChatMessage(
                conversationId = conversationId,
                senderId = currentUser.uid ?: "",
//                attachmentUrl = audioUrl,
                messageType = MessageType.AUDIO,
                audioDuration = duration
            )

            chatRepository.sendMessage(message)
        }
    }


}
