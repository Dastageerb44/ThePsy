package org.psy.psy.presentation.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.UserProfile
import org.psy.psy.domain.repository.ChatRepository
import org.psy.psy.utils.TimeProvider

class ChatViewModel(
    private val chatRepository: ChatRepository
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _conversations = MutableStateFlow<List<Conversation>>(emptyList())
    val conversations: StateFlow<List<Conversation>> = _conversations.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    private var currentConversationId: String? = null
    
    /**
     * Start listening to messages in a conversation
     */
    fun startListeningToMessages(conversationId: String) {
        currentConversationId = conversationId
        _isLoading.value = true
        
        chatRepository.listenToMessages(conversationId)
            .onEach { messagesList ->
                _messages.value = messagesList
                _isLoading.value = false
                _errorMessage.value = null
            }
            .launchIn(viewModelScope)
    }
    
    /**
     * Send a message
     */
    fun sendMessage(content: String, senderId: String, senderProfile: UserProfile?) {
        if (content.isBlank() || currentConversationId == null) return
        
        viewModelScope.launch {
            val message = ChatMessage(
                id = "${senderId}_${TimeProvider.currentTimeMillis()}",
                conversationId = currentConversationId!!,
                senderId = senderId,
                senderProfile = senderProfile,
                content = content,
                timestamp = TimeProvider.currentTimeMillis()
            )
            
            val success = chatRepository.sendMessage(message)
            if (!success) {
                _errorMessage.value = "Failed to send message"
            }
        }
    }
    
    /**
     * Load conversations for a user
     */
    fun loadConversations(userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val conversationsList = chatRepository.getConversations(userId)
                _conversations.value = conversationsList
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "Failed to load conversations: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * Create a conversation between therapist and patient
     */
    fun createConversation(therapistId: String, patientId: String, onCreated: (String?) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val conversationId = chatRepository.createConversation(therapistId, patientId)
                onCreated(conversationId)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "Failed to create conversation: ${e.message}"
                onCreated(null)
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * Mark messages as read
     */
    fun markMessagesAsRead(userId: String) {
        currentConversationId?.let { conversationId ->
            viewModelScope.launch {
                chatRepository.markMessagesAsRead(conversationId, userId)
            }
        }
    }
    
    /**
     * Clear error message
     */
    fun clearError() {
        _errorMessage.value = null
    }
    
    /**
     * Clear messages when leaving conversation
     */
    fun clearMessages() {
        _messages.value = emptyList()
        currentConversationId = null
    }
}
