package com.genesis.domain.usecase

import com.genesis.domain.model.MessageDomain
import com.genesis.domain.repository.IChatRepository
import kotlinx.coroutines.flow.Flow

class GetMessagesUseCase(private val repository: IChatRepository) {
    operator fun invoke(otherUserId: String): Flow<List<MessageDomain>> = repository.getMessages(otherUserId)
}