package com.liqiang.core.model

/** 聊天（协议见技术方案 §7.2）。 */
data class Conversation(
    val id: String,
    val peer: User,
    val listingId: String?,
    val lastMessage: ChatMessage?,
    val unreadCount: Int,
    val updatedAtEpochMs: Long,
)

data class ChatMessage(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val type: ChatMessageType,
    val text: String?,
    val mediaUrl: String?,
    val durationMs: Long?,
    val sendStatus: MessageSendStatus,
    val createdAtEpochMs: Long,
)

enum class ChatMessageType { TEXT, IMAGE, VOICE }

enum class MessageSendStatus { SENDING, SENT, FAILED }
