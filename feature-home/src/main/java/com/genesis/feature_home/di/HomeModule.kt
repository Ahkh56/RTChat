package com.genesis.feature_home.di

import com.genesis.feature_home.ChatViewModel
import com.genesis.feature_home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val homeModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::ChatViewModel)
}