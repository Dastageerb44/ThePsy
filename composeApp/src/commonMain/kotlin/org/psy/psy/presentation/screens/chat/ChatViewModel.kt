package org.psy.psy.presentation.screens.chat

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.repository.ChatRepository
import org.psy.psy.domain.usecase.chat.GetUserProfileUseCase

class ChatViewModel(
    private val chatRepository: ChatRepository,
    private val getUserProfileUseCase: GetUserProfileUseCase
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private var currentConversationId: String? = null


}
