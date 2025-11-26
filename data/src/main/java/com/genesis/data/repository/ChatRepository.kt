package com.genesis.data.repository

import com.genesis.data.model.Message
import com.genesis.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ChatRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun getUsers(): Flow<List<User>> = callbackFlow {
        val currentUserId = auth.currentUser?.uid
        val subscription = firestore.collection("users")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val users = snapshot.toObjects(User::class.java)
                        .filter { it.id != currentUserId } // Exclude current user
                    trySend(users)
                }
            }
        awaitClose { subscription.remove() }
    }

    fun getMessages(otherUserId: String): Flow<List<Message>> = callbackFlow {
        val currentUserId = auth.currentUser?.uid ?: return@callbackFlow
        
        // Chat ID is a combination of both user IDs, sorted to ensure uniqueness regardless of who started
        val chatRoomId = getChatRoomId(currentUserId, otherUserId)

        val subscription = firestore.collection("chats")
            .document(chatRoomId)
            .collection("messages")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val messages = snapshot.toObjects(Message::class.java)
                    trySend(messages)
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun sendMessage(otherUserId: String, text: String) {
        val currentUserId = auth.currentUser?.uid ?: return
        val chatRoomId = getChatRoomId(currentUserId, otherUserId)
        val messageId = firestore.collection("chats").document(chatRoomId).collection("messages").document().id
        
        val message = Message(
            id = messageId,
            senderId = currentUserId,
            receiverId = otherUserId,
            text = text
        )

        firestore.collection("chats")
            .document(chatRoomId)
            .collection("messages")
            .document(messageId)
            .set(message)
            .await()
    }

    private fun getChatRoomId(user1: String, user2: String): String {
        return if (user1 < user2) {
            "${user1}_${user2}"
        } else {
            "${user2}_${user1}"
        }
    }
    
    fun getCurrentUserId(): String? = auth.currentUser?.uid
}