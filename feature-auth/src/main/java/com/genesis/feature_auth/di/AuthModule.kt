package com.genesis.feature_auth.di

import com.genesis.feature_auth.login.LoginViewModel
import com.genesis.feature_auth.register.RegisterViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authModule = module {
    viewModelOf(::LoginViewModel)
    viewModelOf(::RegisterViewModel)
}