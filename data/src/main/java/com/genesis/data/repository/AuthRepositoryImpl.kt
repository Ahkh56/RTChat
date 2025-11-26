package com.genesis.data.repository

import com.genesis.data.model.User
import com.genesis.domain.repository.IAuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await

class AuthRepositoryImpl : IAuthRepository {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val messaging: FirebaseMessaging = FirebaseMessaging.getInstance()

    override fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    override suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val user = authResult.user
            if (user != null) {
                val token = messaging.token.await()
                
                firestore.collection("users")
                    .document(user.uid)
                    .update(mapOf(
                        "loggedIn" to true,
                        "fcmToken" to token
                    ))
                    .await()
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun logout() {
        val user = auth.currentUser
        if (user != null) {
             firestore.collection("users")
                .document(user.uid)
                .update(mapOf(
                    "loggedIn" to false,
                    "fcmToken" to null // Remove token on logout
                ))
                .addOnCompleteListener { 
                    auth.signOut()
                }
        } else {
            auth.signOut()
        }
    }

    override suspend fun register(email: String, password: String): Result<Unit> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val user = authResult.user
            if (user != null) {
                val token = messaging.token.await()
                
                val newUser = User(
                    id = user.uid,
                    email = email,
                    // You might want to pass username as a parameter to register function
                    // For now, we can just use email prefix or empty string
                    username = email.substringBefore("@"),
                    loggedIn = true
                )
                
                // We need to add fcmToken to the map, but User data class doesn't have it yet.
                // For simplicity, let's just set the user object first, then update the token.
                // Or better, update the User model. For now, let's update separately or use a map.
                
                firestore.collection("users").document(user.uid).set(newUser).await()
                
                // Update token and loggedIn status (though we set loggedIn=true in object)
                firestore.collection("users").document(user.uid).update("fcmToken", token).await()

                // Sign out immediately so the user is redirected to login screen
                firestore.collection("users").document(user.uid).update(mapOf(
                    "loggedIn" to false,
                    "fcmToken" to null
                )).await()
                
                auth.signOut()
                Result.success(Unit)
            } else {
                Result.failure(Exception("User creation failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}