package com.genesis.domain.repository

interface IAuthRepository {
    fun isUserLoggedIn(): Boolean
    suspend fun login(email: String, password: String): Result<Unit>
    fun logout()
    suspend fun register(email: String, password: String): Result<Unit>
}