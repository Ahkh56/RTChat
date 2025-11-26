package com.genesis.domain.repository

import com.genesis.domain.model.MessageDomain
import com.genesis.domain.model.UserDomain
import kotlinx.coroutines.flow.Flow

interface IChatRepository {
    fun getUsers(): Flow<List<UserDomain>>
    fun getMessages(otherUserId: String): Flow<List<MessageDomain>>
    suspend fun sendMessage(otherUserId: String, text: String)
    fun getCurrentUserId(): String?
}