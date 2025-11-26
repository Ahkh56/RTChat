package com.genesis.domain.usecase

import com.genesis.domain.repository.IAuthRepository

class LogoutUseCase(private val repository: IAuthRepository) {
    operator fun invoke() = repository.logout()
}