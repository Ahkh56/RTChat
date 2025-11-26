package com.genesis.domain.usecase

import com.genesis.domain.repository.IChatRepository

class SendMessageUseCase(private val repository: IChatRepository) {
    suspend operator fun invoke(otherUserId: String, text: String) = repository.sendMessage(otherUserId, text)
}