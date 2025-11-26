package com.genesis.domain.usecase

import com.genesis.domain.repository.IAuthRepository

class IsUserLoggedInUseCase(private val repository: IAuthRepository) {
    operator fun invoke(): Boolean = repository.isUserLoggedIn()
}