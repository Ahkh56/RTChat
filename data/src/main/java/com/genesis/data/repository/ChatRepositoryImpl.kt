package com.genesis.data.repository

import android.util.Log
import com.genesis.data.model.Message
import com.genesis.data.model.User
import com.genesis.domain.model.MessageDomain
import com.genesis.domain.model.UserDomain
import com.genesis.domain.repository.IChatRepository
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.Date

class ChatRepositoryImpl : IChatRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun getUsers(): Flow<List<UserDomain>> = callbackFlow {
        val currentUserId = auth.currentUser?.uid
        val subscription = firestore.collection("users")
            .addSnapshotListener { snapshot, exception ->
                if (exception != null) {
                    // Log the error or close the channel
                    Log.e("ChatRepository", "Error fetching users", exception)
                    close(exception)
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val users = snapshot.documents.mapNotNull { doc ->
                        // Map document to User object and ensure ID is set from document ID
                        doc.toObject(User::class.java)?.copy(id = doc.id)
                    }
                    .filter { it.id != currentUserId } // Exclude current user
                    .map { it.toDomain() }
                    
                    trySend(users)
                }
            }
        awaitClose { subscription.remove() }
    }

    override fun getMessages(otherUserId: String): Flow<List<MessageDomain>> = callbackFlow {
        val currentUserId = auth.currentUser?.uid ?: return@callbackFlow
        
        // Chat ID is a combination of both user IDs, sorted to ensure uniqueness regardless of who started
        val chatRoomId = getChatRoomId(currentUserId, otherUserId)

        val subscription = firestore.collection("chats")
            .document(chatRoomId)
            .collection("messages")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, exception ->
                 if (exception != null) {
                    Log.e("ChatRepository", "Error fetching messages", exception)
                    close(exception)
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val messages = snapshot.toObjects(Message::class.java)
                        .map { it.toDomain() }
                    trySend(messages)
                }
            }
        awaitClose { subscription.remove() }
    }

    override suspend fun sendMessage(otherUserId: String, text: String) {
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

    override fun getCurrentUserId(): String? = auth.currentUser?.uid

    private fun getChatRoomId(user1: String, user2: String): String {
        return if (user1 < user2) {
            "${user1}_${user2}"
        } else {
            "${user2}_${user1}"
        }
    }
}

fun User.toDomain() = UserDomain(id, email, username, loggedIn, fcmToken)
fun Message.toDomain() = MessageDomain(id, senderId, receiverId, text, timestamp.toDate())
fun MessageDomain.toData() = Message(id, senderId, receiverId, text, Timestamp(timestamp))