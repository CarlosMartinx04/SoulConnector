package com.explicyt.soulconnector.domain.usecase

import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

/**
 * SaveLikeUseCase
 *
 * Function to save likes on Firestore
 *
 */
class SaveLikeUseCase {

    private val firestore = FirebaseFirestore.getInstance()

    suspend operator fun invoke(myUid: String, theirUid: String){
        firestore.collection("likes")
            .document(myUid)
            .collection("given")
            .document(theirUid)
            .set(mapOf(
                "uid" to theirUid,
                "timestamp" to System.currentTimeMillis()
            ))
            .await()
    }

}