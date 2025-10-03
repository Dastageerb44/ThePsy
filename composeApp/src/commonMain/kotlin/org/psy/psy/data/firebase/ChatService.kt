package org.psy.psy.data.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.UserProfile
import org.psy.psy.utils.TimeProvider

class ChatService(
    private val firestore: FirebaseFirestore
) {
    
    /**
     * Send a message to a conversation
     */
    suspend fun sendMessage(message: ChatMessage): Boolean {
        return try {
            val messageData = mapOf(
                "id" to message.id,
                "conversationId" to message.conversationId,
                "senderId" to message.senderId,
                "senderProfile" to message.senderProfile?.let { profile ->
                    mapOf(
                        "uid" to profile.uid,
                        "displayName" to profile.displayName,
                        "email" to profile.email,
                        "profileImageUrl" to profile.profileImageUrl,
                        "role" to profile.role.name,
                        "isOnline" to profile.isOnline,
                        "lastSeen" to profile.lastSeen,
                        "bio" to profile.bio
                    )
                },
                "content" to message.content,
                "messageType" to message.messageType.name,
                "timestamp" to message.timestamp,
                "isRead" to message.isRead,
                "attachmentUrl" to message.attachmentUrl
            )
            
            firestore.collection("conversations")
                .document(message.conversationId)
                .collection("messages")
                .document(message.id)
                .set(messageData)
                .await()
            
            // Update conversation's last message and activity
            firestore.collection("conversations")
                .document(message.conversationId)
                .update(
                    mapOf(
                        "lastMessage" to messageData,
                        "lastActivity" to message.timestamp
                    )
                )
                .await()
            
            println("🔥 [CHAT] Message sent successfully: ${message.id}")
            true
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to send message: ${e.message}")
            false
        }
    }
    
    /**
     * Listen to messages in a conversation (real-time)
     */
    fun listenToMessages(conversationId: String): Flow<List<ChatMessage>> = callbackFlow {
        val listener = firestore.collection("conversations")
            .document(conversationId)
            .collection("messages")
            .orderBy("timestamp")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    println("🔥 [CHAT ERROR] Listen to messages failed: ${error.message}")
                    close(error)
                    return@addSnapshotListener
                }
                
                if (snapshot != null) {
                    val messages = snapshot.documents.mapNotNull { document ->
                        try {
                            val data = document.data ?: return@mapNotNull null
                            ChatMessage(
                                id = data["id"] as? String ?: document.id,
                                conversationId = data["conversationId"] as? String ?: conversationId,
                                senderId = data["senderId"] as? String ?: "",
                                senderProfile = (data["senderProfile"] as? Map<String, Any>)?.let { profileData ->
                                    UserProfile(
                                        uid = profileData["uid"] as? String ?: "",
                                        displayName = profileData["displayName"] as? String ?: "",
                                        email = profileData["email"] as? String ?: "",
                                        profileImageUrl = profileData["profileImageUrl"] as? String,
                                        role = org.psy.psy.data.models.UserRole.valueOf(profileData["role"] as? String ?: "PATIENT"),
                                        isOnline = profileData["isOnline"] as? Boolean ?: false,
                                        lastSeen = profileData["lastSeen"] as? Long,
                                        bio = profileData["bio"] as? String
                                    )
                                },
                                content = data["content"] as? String ?: "",
                                messageType = org.psy.psy.domain.model.MessageType.valueOf(data["messageType"] as? String ?: "TEXT"),
                                timestamp = data["timestamp"] as? Long ?: TimeProvider.currentTimeMillis(),
                                isRead = data["isRead"] as? Boolean ?: false,
                                attachmentUrl = data["attachmentUrl"] as? String
                            )
                        } catch (e: Exception) {
                            println("🔥 [CHAT ERROR] Failed to parse message: ${e.message}")
                            null
                        }
                    }
                    
                    trySend(messages)
                }
            }
        
        awaitClose { listener.remove() }
    }
    
    /**
     * Get conversations for a user (therapist or patient)
     */
    suspend fun getConversations(userId: String): List<Conversation> {
        return try {
            // For therapists: get conversations where they are a participant
            val therapistQuery = firestore.collection("conversations")
                .whereArrayContains("participantIds", userId)
                .get()
                .await()
            
            therapistQuery.documents.mapNotNull { document ->
                try {
                    val data = document.data ?: return@mapNotNull null
                    Conversation(
                        id = document.id,
                        participantIds = data["participantIds"] as? List<String> ?: emptyList(),
                        participants = (data["participants"] as? List<Map<String, Any>>)?.mapNotNull { participantData ->
                            UserProfile(
                                uid = participantData["uid"] as? String ?: "",
                                displayName = participantData["displayName"] as? String ?: "",
                                email = participantData["email"] as? String ?: "",
                                profileImageUrl = participantData["profileImageUrl"] as? String,
                                role = org.psy.psy.data.models.UserRole.valueOf(participantData["role"] as? String ?: "PATIENT"),
                                isOnline = participantData["isOnline"] as? Boolean ?: false,
                                lastSeen = participantData["lastSeen"] as? Long,
                                bio = participantData["bio"] as? String
                            )
                        } ?: emptyList(),
                        lastMessage = (data["lastMessage"] as? Map<String, Any>)?.let { messageData ->
                            ChatMessage(
                                id = messageData["id"] as? String ?: "",
                                conversationId = messageData["conversationId"] as? String ?: document.id,
                                senderId = messageData["senderId"] as? String ?: "",
                                content = messageData["content"] as? String ?: "",
                                messageType = org.psy.psy.domain.model.MessageType.valueOf(messageData["messageType"] as? String ?: "TEXT"),
                                timestamp = messageData["timestamp"] as? Long ?: TimeProvider.currentTimeMillis(),
                                isRead = messageData["isRead"] as? Boolean ?: false,
                                attachmentUrl = messageData["attachmentUrl"] as? String
                            )
                        },
                        lastActivity = data["lastActivity"] as? Long ?: TimeProvider.currentTimeMillis(),
                        unreadCount = data["unreadCount"] as? Int ?: 0,
                        isActive = data["isActive"] as? Boolean ?: true,
                        conversationType = org.psy.psy.domain.model.ConversationType.valueOf(data["conversationType"] as? String ?: "DIRECT")
                    )
                } catch (e: Exception) {
                    println("🔥 [CHAT ERROR] Failed to parse conversation: ${e.message}")
                    null
                }
            }
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to get conversations: ${e.message}")
            emptyList()
        }
    }
    
    /**
     * Create a new conversation between therapist and patient
     */
    suspend fun createConversation(therapistId: String, patientId: String): String? {
        return try {
            val conversationId = "${therapistId}_${patientId}_${TimeProvider.currentTimeMillis()}"
            
            // Get user profiles
            val therapistProfile = getUserProfile(therapistId)
            val patientProfile = getUserProfile(patientId)
            
            if (therapistProfile == null || patientProfile == null) {
                println("🔥 [CHAT ERROR] Could not get user profiles for conversation creation")
                return null
            }
            
            val conversationData = mapOf(
                "id" to conversationId,
                "participantIds" to listOf(therapistId, patientId),
                "participants" to listOf(
                    mapOf(
                        "uid" to therapistProfile.uid,
                        "displayName" to therapistProfile.displayName,
                        "email" to therapistProfile.email,
                        "profileImageUrl" to therapistProfile.profileImageUrl,
                        "role" to therapistProfile.role.name,
                        "isOnline" to therapistProfile.isOnline,
                        "lastSeen" to therapistProfile.lastSeen,
                        "bio" to therapistProfile.bio
                    ),
                    mapOf(
                        "uid" to patientProfile.uid,
                        "displayName" to patientProfile.displayName,
                        "email" to patientProfile.email,
                        "profileImageUrl" to patientProfile.profileImageUrl,
                        "role" to patientProfile.role.name,
                        "isOnline" to patientProfile.isOnline,
                        "lastSeen" to patientProfile.lastSeen,
                        "bio" to patientProfile.bio
                    )
                ),
                "lastActivity" to TimeProvider.currentTimeMillis(),
                "unreadCount" to 0,
                "isActive" to true,
                "conversationType" to "DIRECT"
            )
            
            firestore.collection("conversations")
                .document(conversationId)
                .set(conversationData)
                .await()
            
            println("🔥 [CHAT] Conversation created successfully: $conversationId")
            conversationId
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to create conversation: ${e.message}")
            null
        }
    }
    
    /**
     * Get user profile for conversation creation
     */
    private suspend fun getUserProfile(userId: String): UserProfile? {
        return try {
            val document = firestore.collection("users").document(userId).get().await()
            if (document.exists()) {
                val data = document.data ?: return null
                UserProfile(
                    uid = document.id,
                    displayName = data["displayName"] as? String ?: "",
                    email = data["email"] as? String ?: "",
                    profileImageUrl = data["profileImageUrl"] as? String,
                    role = org.psy.psy.data.models.UserRole.valueOf(data["role"] as? String ?: "PATIENT"),
                    isOnline = data["isOnline"] as? Boolean ?: false,
                    lastSeen = data["lastSeen"] as? Long,
                    bio = data["bio"] as? String
                )
            } else {
                null
            }
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to get user profile: ${e.message}")
            null
        }
    }
    
    /**
     * Mark messages as read
     */
    suspend fun markMessagesAsRead(conversationId: String, userId: String): Boolean {
        return try {
            // This is a simplified implementation
            // In a real app, you might want to update individual message read status
            firestore.collection("conversations")
                .document(conversationId)
                .update("unreadCount", 0)
                .await()
            
            println("🔥 [CHAT] Messages marked as read for conversation: $conversationId")
            true
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to mark messages as read: ${e.message}")
            false
        }
    }
}
