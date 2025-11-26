package com.genesis.domain.model

import java.util.Date

data class MessageDomain(
    val id: String = "",
    val senderId: String = "",
    val receiverId: String = "",
    val text: String = "",
    val timestamp: Date = Date()
)