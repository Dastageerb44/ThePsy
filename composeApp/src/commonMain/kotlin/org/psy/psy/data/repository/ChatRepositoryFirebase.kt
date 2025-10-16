package org.psy.psy.data.repository

import kotlinx.coroutines.flow.Flow
import org.psy.psy.data.firebase.ChatService
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.User
import org.psy.psy.domain.repository.ChatRepository

class ChatRepositoryFirebase(
    private val chatService: ChatService
) : ChatRepository {
    
    override suspend fun sendMessage(message: ChatMessage): Boolean {
        return chatService.sendMessage(message)
    }
    
    override fun listenToMessages(conversationId: String): Flow<List<ChatMessage>> {
        return chatService.listenToMessages(conversationId)
    }
    
    override suspend fun getConversations(): List<User> {
        return chatService.getConversations()
    }
    
    override suspend fun createConversation(therapistId: String, patientId: String): String? {
        return chatService.createConversation(therapistId, patientId)
    }
}




