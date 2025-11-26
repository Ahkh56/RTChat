package com.genesis.data.di

import com.genesis.data.repository.AuthRepositoryImpl
import com.genesis.data.repository.ChatRepositoryImpl
import com.genesis.domain.repository.IAuthRepository
import com.genesis.domain.repository.IChatRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    singleOf(::AuthRepositoryImpl) bind IAuthRepository::class
    singleOf(::ChatRepositoryImpl) bind IChatRepository::class
}