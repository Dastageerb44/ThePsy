package org.psy.psy.presentation.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.ChatRepository
import org.psy.psy.domain.usecase.chat.GetUserProfileUseCase

data class ChatUiState(
    val conversations: List<User> = emptyList(),
    val otherUser: User? = null,
    val currentUser: User? = null
)


class ChatViewModel(
    private val chatRepository: ChatRepository,
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val localStorageService: LocalStorageService
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private var currentConversationId: String? = null

    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()


    fun getTherapistConversations() = viewModelScope.launch {
        val response = chatRepository.getConversations()

        _uiState.update { it.copy(conversations = response) }
    }

    fun listenToMessages(conversationId: String) = viewModelScope.launch {
            chatRepository.listenToMessages(conversationId)
    }

    fun initConversation(patient: User?) = viewModelScope.launch {
        if (patient == null) {
            // user is patient
            localStorageService.getUserData()?.conversationId?.let { id ->
               listenToMessages(id)
           }
            val therapist = localStorageService.getMatchedTherapist()
            val currentUser = localStorageService.getUserData()
            _uiState.update { it.copy(otherUser = therapist?.copy(displayName = "Dr ."+therapist.displayName)

                , currentUser = currentUser) }
        } else {
            // user is therapist
            val currentUser = localStorageService.getUserData()
            _uiState.update { it.copy(otherUser = patient, currentUser = currentUser) }
            patient.conversationId?.let { id ->
                listenToMessages(id)
            }
        }
    }

    fun sendMessage(messageText: String, attachment: String?) {
        val message = ChatMessage()
        chatRepository.sendMessage()
    }


}
