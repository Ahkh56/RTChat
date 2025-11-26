package com.genesis.domain.di

import com.genesis.domain.usecase.GetCurrentUserIdUseCase
import com.genesis.domain.usecase.GetMessagesUseCase
import com.genesis.domain.usecase.GetUsersUseCase
import com.genesis.domain.usecase.IsUserLoggedInUseCase
import com.genesis.domain.usecase.LoginUseCase
import com.genesis.domain.usecase.LogoutUseCase
import com.genesis.domain.usecase.RegisterUseCase
import com.genesis.domain.usecase.SendMessageUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainModule = module {
    factoryOf(::GetUsersUseCase)
    factoryOf(::GetMessagesUseCase)
    factoryOf(::SendMessageUseCase)
    factoryOf(::GetCurrentUserIdUseCase)
    
    factoryOf(::IsUserLoggedInUseCase)
    factoryOf(::LoginUseCase)
    factoryOf(::LogoutUseCase)
    factoryOf(::RegisterUseCase)
}