package com.genesis.domain.usecase

import com.genesis.domain.model.UserDomain
import com.genesis.domain.repository.IChatRepository
import kotlinx.coroutines.flow.Flow

class GetUsersUseCase(private val repository: IChatRepository) {
    operator fun invoke(): Flow<List<UserDomain>> = repository.getUsers()
}