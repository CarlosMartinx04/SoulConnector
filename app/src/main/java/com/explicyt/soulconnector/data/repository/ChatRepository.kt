package com.explicyt.soulconnector.data.repository

import android.util.Log
import androidx.compose.animation.core.snap
import com.explicyt.soulconnector.data.model.Conversation
import com.explicyt.soulconnector.data.model.Message
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue.increment
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ChatRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    private val currentUid get() = auth.currentUser?.uid ?: ""

    fun getConversations(): Flow<List<Conversation>> = callbackFlow {
        val listener = firestore
            .collection("conversations")
            .whereArrayContains("participants", currentUid)
            .orderBy("lastMessageTime", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    Log.e("ChatRepositry", "Error de conversacion: ${error.message}")
                    trySend(emptyList())
                    return@addSnapshotListener
                }

                if (snapshot == null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }

                Log.e("ChatRepositry", "Coonversaciones: ${snapshot.documents.size}")


                val conversations = snapshot.documents.mapNotNull { doc ->
                    val participants =
                        (doc.get("participants") as? List<*>)?.filterIsInstance<String>()
                            ?: return@mapNotNull null
                    val otherUid = participants.firstOrNull { it != currentUid }
                        ?: return@mapNotNull null

                    Conversation(
                        matchId = doc.id,
                        otherUid = otherUid,
                        otherName = doc.getString("otherName_$currentUid") ?: "",
                        otherPhotoUrl = doc.getString("otherPhoto_$currentUid")
                            ?.takeIf { it.isNotBlank() },
                        lastMessage = doc.getString("lastMessage") ?: "",
                        lastMessageTime = doc.getLong("lastMessageTime") ?: 0L,
                        unreadCount = (doc.getLong("unread_$currentUid") ?: 0L).toInt()
                    )
                }
                trySend(conversations)
            }
        awaitClose { listener.remove() }
    }


    fun getMessages(matchId: String): Flow<List<Message>> = callbackFlow {
        val listener = firestore
            .collection("conversations")
            .document(matchId)
            .collection("messages")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.e("ChatRepositry", "Error de mensaje: ${error.message}")
                    trySend(emptyList())
                    return@addSnapshotListener
                }

                if (snapshot == null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }

                val messages = snapshot.documents.map { doc ->
                    Message(
                        id = doc.id,
                        senderId = doc.getString("senderId") ?: "",
                        text = doc.getString("text") ?: "",
                        timestamp = doc.getLong("timestamp") ?: 0L,
                        isRead = doc.getBoolean("isRead") ?: false,
                    )
                }
                trySend(messages)
            }
        awaitClose { listener.remove() }
    }

    suspend fun sendMessage(matchId: String, text: String, otherUid: String) {
        val timestamp = System.currentTimeMillis()

        val message = mapOf(
            "senderId" to currentUid,
            "text" to text,
            "timestamp" to timestamp,
            "isRead" to false,
        )
        firestore.collection("conversations")
            .document(matchId)
            .collection("messages")
            .add(message)
            .await()


        val conversationUpdate = mapOf(
            "lastMessage" to text,
            "lastMessageTime" to timestamp,
            "unread_$otherUid" to increment(1)
        )

        firestore.collection("conversations")
            .document(matchId)
            .set(conversationUpdate, SetOptions.merge())
            .await()
    }

    suspend fun markAsRead(matchId: String) {
        firestore.collection("conversations")
            .document(matchId)
            .set(mapOf("unread_$currentUid" to 0), SetOptions.merge())
            .await()
    }

    suspend fun getOtherUserInfo(otherUid: String): Pair<String, String?> {
        return try {
            val doc = firestore.collection("users").document(otherUid).get().await()
             Pair(
                doc.getString("name") ?: "",
                doc.getString("profilePhotoUrl")?.takeIf { it.isNotBlank() },
            )
        } catch (e: Exception){
            Pair("", null)
        }

    }
}
