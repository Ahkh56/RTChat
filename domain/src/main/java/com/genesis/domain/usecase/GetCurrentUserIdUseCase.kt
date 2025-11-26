package com.genesis.domain.usecase

import com.genesis.domain.repository.IChatRepository

class GetCurrentUserIdUseCase(private val repository: IChatRepository) {
    operator fun invoke(): String? = repository.getCurrentUserId()
}