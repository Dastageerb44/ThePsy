package org.psy.psy.domain.model

import kotlinx.serialization.Serializable
import org.psy.psy.utils.TimeProvider

/**
 * Domain model for Chat Message
 */
@Serializable
data class ChatMessage(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val senderProfile: UserProfile? = null,
    val content: String,
    val messageType: MessageType = MessageType.TEXT,
    val timestamp: Long = TimeProvider.currentTimeMillis(),
    val isRead: Boolean = false,
    val attachmentUrl: String? = null
)

/**
 * Domain model for Conversation
 */
@Serializable
data class Conversation(
    val id: String,
    val participantIds: List<String>,
    val participants: List<UserProfile> = emptyList(),
    val lastMessage: ChatMessage? = null,
    val lastActivity: Long = TimeProvider.currentTimeMillis(),
    val unreadCount: Int = 0,
    val isActive: Boolean = true,
    val conversationType: ConversationType = ConversationType.DIRECT
)

/**
 * Domain model for User Profile (for chat display)
 */
@Serializable
data class UserProfile(
    val uid: String,
    val displayName: String,
    val email: String,
    val profileImageUrl: String? = null,
    val role: org.psy.psy.data.models.UserRole,
    val isOnline: Boolean = false,
    val lastSeen: Long? = null,
    val bio: String? = null
)

/**
 * Message types supported in chat
 */
@Serializable
enum class MessageType {
    TEXT,
    IMAGE,
    FILE,
    VOICE,
    VIDEO
}

/**
 * Conversation types
 */
@Serializable
enum class ConversationType {
    DIRECT,
    GROUP
}

/**
 * Chat state for UI
 */
@Serializable
data class ChatState(
    val conversations: List<Conversation> = emptyList(),
    val currentConversation: Conversation? = null,
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isConnected: Boolean = false
)

/**
 * Result wrapper for chat operations
 */
@Serializable
data class ChatResult<T>(
    val data: T? = null,
    val isSuccess: Boolean,
    val errorMessage: String? = null
)