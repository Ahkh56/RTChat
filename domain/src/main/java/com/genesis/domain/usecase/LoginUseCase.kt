package com.genesis.domain.usecase

import com.genesis.domain.repository.IAuthRepository

class LoginUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<Unit> = repository.login(email, password)
}