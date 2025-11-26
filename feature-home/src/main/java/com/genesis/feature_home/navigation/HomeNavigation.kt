package com.genesis.feature_home.navigation

import kotlinx.serialization.Serializable

sealed interface HomeRoute {
    @Serializable
    data object Home : HomeRoute

    @Serializable
    data class Chat(val otherUserId: String, val otherUserEmail: String) : HomeRoute
}