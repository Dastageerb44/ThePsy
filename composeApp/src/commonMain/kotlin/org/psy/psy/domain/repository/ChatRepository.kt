package org.psy.psy.domain.repository

import kotlinx.coroutines.flow.Flow
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation

interface ChatRepository {
    suspend fun sendMessage(message: ChatMessage): Boolean
    fun listenToMessages(conversationId: String): Flow<List<ChatMessage>>
    suspend fun getConversations(userId: String): List<Conversation>
    suspend fun createConversation(therapistId: String, patientId: String): String?
    suspend fun markMessagesAsRead(conversationId: String, userId: String): Boolean
}
