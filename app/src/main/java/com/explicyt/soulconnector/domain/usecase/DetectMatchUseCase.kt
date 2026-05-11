package com.explicyt.soulconnector.domain.usecase

import com.google.firebase.firestore.FirebaseFirestore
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

        firestore.collection("matches")
            .document(matchId)
            .set(
                mapOf(
                    "users" to listOf(myUid, theirUid),
                    "timestamp" to timestamp,
                )
            ).await()

        firestore.collection("users").document(myUid)
            .collection("matches").document(theirUid)
            .set(
                mapOf(
                    "uid" to theirUid,
                    "timestamp" to timestamp,
                )
            ).await()

        firestore.collection("users").document(theirUid)
            .collection("matches").document(myUid)
            .set(
                mapOf(
                    "uid" to myUid,
                    "timestamp" to timestamp,
                )
            ).await()
        return true
    }

}