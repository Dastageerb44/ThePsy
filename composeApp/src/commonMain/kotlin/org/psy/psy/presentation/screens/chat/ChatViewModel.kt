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
import org.psy.psy.domain.usecase.chat.GetUserProfileUseCase
import org.psy.psy.utils.TimeProvider

class ChatViewModel(
    private val chatRepository: ChatRepository,
    private val getUserProfileUseCase: GetUserProfileUseCase
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _conversations = MutableStateFlow<List<Conversation>>(emptyList())
    val conversations: StateFlow<List<Conversation>> = _conversations.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    // Cache for conversations, messages, and user profiles
    private val _conversationsCache = MutableStateFlow<Map<String, Conversation>>(emptyMap())
    val conversationsCache: StateFlow<Map<String, Conversation>> = _conversationsCache.asStateFlow()

    private val _messagesCache = MutableStateFlow<Map<String, List<ChatMessage>>>(emptyMap())
    val messagesCache: StateFlow<Map<String, List<ChatMessage>>> = _messagesCache.asStateFlow()

    private val _userProfilesCache = MutableStateFlow<Map<String, UserProfile>>(emptyMap())
    val userProfilesCache: StateFlow<Map<String, UserProfile>> = _userProfilesCache.asStateFlow()
    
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
                            message = content,
                            timestamp = TimeProvider.currentTimeMillis(),
                            senderId = senderId,
                            senderRole = senderProfile?.role ?: org.psy.psy.data.models.UserRole.PATIENT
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
     * Get user profile using the use case
     */
    suspend fun getUserProfile(userId: String): UserProfile? {
        return try {
            getUserProfileUseCase(userId)
        } catch (e: Exception) {
            _errorMessage.value = "Failed to get user profile: ${e.message}"
            null
        }
    }
    
    /**
     * Get multiple user profiles for conversation participants
     */
    suspend fun getUserProfiles(userIds: List<String>): List<UserProfile> {
        return try {
            getUserProfileUseCase.getMultipleUserProfiles(userIds)
        } catch (e: Exception) {
            _errorMessage.value = "Failed to get user profiles: ${e.message}"
            emptyList()
        }
    }
    
    /**
     * Clear messages when leaving conversation
     */
    fun clearMessages() {
        _messages.value = emptyList()
        currentConversationId = null
    }
    
    /**
     * Update local cache with new message
     */
    private fun updateLocalCache(message: ChatMessage) {
        // Update messages cache
        val currentMessagesCache = _messagesCache.value.toMutableMap()
        val existingMessages = currentMessagesCache[message.conversationId] ?: emptyList()
        val updatedMessages = existingMessages + message
        currentMessagesCache[message.conversationId] = updatedMessages
        _messagesCache.value = currentMessagesCache

        // Update conversations cache
        val currentConversationsCache = _conversationsCache.value.toMutableMap()
        currentConversationsCache[message.conversationId]?.let { conversation ->
                    val updatedConversation = conversation.copy(
                        lastMessage = message,
                        lastSeen = message.timestamp,
                        unreadCount = 0
                    )
            currentConversationsCache[message.conversationId] = updatedConversation
            _conversationsCache.value = currentConversationsCache
        }
    }
    
    /**
     * Clear all caches (useful for logout)
     */
    fun clearCache() {
        _conversationsCache.value = emptyMap()
        _messagesCache.value = emptyMap()
        _userProfilesCache.value = emptyMap()
    }
    
    /**
     * Get cached conversation by ID
     */
    fun getCachedConversation(conversationId: String): Conversation? {
        return _conversationsCache.value[conversationId]
    }
    
    /**
     * Get cached messages for a conversation
     */
    fun getCachedMessages(conversationId: String): List<ChatMessage> {
        return _messagesCache.value[conversationId] ?: emptyList()
    }
}
