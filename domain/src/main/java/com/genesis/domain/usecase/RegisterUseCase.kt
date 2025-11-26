package com.genesis.domain.usecase

import com.genesis.domain.repository.IAuthRepository

class RegisterUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<Unit> = repository.register(email, password)
}