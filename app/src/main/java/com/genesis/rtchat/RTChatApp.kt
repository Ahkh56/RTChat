package com.genesis.rtchat

import android.app.Application
import com.genesis.data.di.dataModule
import com.genesis.domain.di.domainModule
import com.genesis.feature_auth.di.authModule
import com.genesis.feature_home.di.homeModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RTChatApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@RTChatApp)
            modules(domainModule, dataModule, authModule, homeModule)
        }
    }
}