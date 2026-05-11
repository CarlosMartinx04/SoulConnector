package com.explicyt.soulconnector.data.model

data class Message(
    val id: String = "",
    val senderId: String = "",
    val text: String = "",
    val timestamp: Long = 0L,
    val isRead: Boolean = false,
)

data class Conversation(
    val matchId: String = "",
    val otherUid: String = "",
    val otherName: String = "",
    val otherPhotoUrl: String? = null,
    val lastMessage: String = "",
    val lastMessageTime: Long = 0L,
    val unreadCount: Int = 0,
)