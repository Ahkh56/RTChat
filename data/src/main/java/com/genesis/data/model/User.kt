package com.genesis.data.model

data class User(
    val id: String = "",
    val email: String = "",
    val username: String = "",
    val loggedIn: Boolean = false,
    val fcmToken: String? = null
)