package com.genesis.domain.model

data class UserDomain(
    val id: String = "",
    val email: String = "",
    val username: String = "",
    val loggedIn: Boolean = false,
    val fcmToken: String? = null
)