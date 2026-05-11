package com.explicyt.soulconnector.domain.usecase

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await

/**
 * DetectMatchUseCase
 *
 * Check if there is a mutual "like"
 * If so, a match is created and saved
 * to each user's account.
 *
 */
class DetectMatchUseCase {

    private val firestore = FirebaseFirestore.getInstance()

    suspend operator fun invoke(myUid: String, theirUid: String): Boolean {

        val theyLikedMe = firestore
            .collection("likes")
            .document(theirUid)
            .collection("given")
            .document(myUid)
            .get()
            .await()
            .exists()

        if (!theyLikedMe) return false

        val timestamp = System.currentTimeMillis()
        val matchId = if (myUid < theirUid) "${myUid}_${theirUid}" else "${theirUid}_${myUid}"

        //match creator
        firestore.collection("matches")
            .document(matchId)
            .set(
                mapOf(
                    "users" to listOf(myUid, theirUid),
                    "timestamp" to timestamp,
                )
            ).await()


        val myDoc = firestore.collection("users").document(myUid).get().await()
        val theirDoc = firestore.collection("users").document(theirUid).get().await()

        val myName = myDoc.getString("name") ?: ""
        val myPhoto = myDoc.getString("profilePhotoUrl") ?: ""
        val theirName = theirDoc.getString("name") ?: ""
        val theirPhoto = theirDoc.getString("profilePhotoUrl") ?: ""

        val conversation = mapOf(
            "participants" to listOf(myUid, theirUid),
            "lastMessage" to "",
            "lastMessageTime" to timestamp,
            "createdAt" to timestamp,
            "otherName_$myUid" to theirName,
            "otherPhoto_$myUid" to theirPhoto,
            "otherName_$theirUid" to myName,
            "otherPhoto_$theirUid" to myPhoto,
            "unread_$myUid" to 0,
            "unread_$theirUid" to 0,
        )

        firestore.collection("conversations")
            .document(matchId)
            .set(conversation, SetOptions.merge()).await()

        //references
        firestore.collection("users").document(myUid)
            .collection("matches").document(theirUid)
            .set(
                mapOf(
                    "uid" to theirUid,
                    "matchId" to matchId,
                    "timestamp" to timestamp,
                )
            ).await()

        firestore.collection("users").document(theirUid)
            .collection("matches").document(myUid)
            .set(
                mapOf(
                    "uid" to myUid,
                    "matchId" to matchId,
                    "timestamp" to timestamp,
                )
            ).await()


        return true
    }
}