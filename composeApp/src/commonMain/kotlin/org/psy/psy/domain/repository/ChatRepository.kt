package org.psy.psy.domain.repository

import kotlinx.coroutines.flow.Flow
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.User

interface ChatRepository {
    suspend fun sendMessage(message: ChatMessage): Boolean
    fun listenToMessages(conversationId: String): Flow<List<ChatMessage>>
    suspend fun getConversations(): List<User>
    suspend fun createConversation(therapistId: String, patientId: String): String?
}




