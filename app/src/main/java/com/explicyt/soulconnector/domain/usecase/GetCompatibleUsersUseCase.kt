package com.explicyt.soulconnector.domain.usecase

import com.explicyt.soulconnector.ui.screens.home.discover.UserCard
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import java.time.format.DateTimeFormatter


/**
 * GetCompatibleUsersUseCase
 *
 * Filter for compatible users without
 * having seen(like or dislike)
 *
 */
class GetCompatibleUsersUseCase {

    private val firestore = FirebaseFirestore.getInstance()

    suspend operator fun invoke(currentUid: String): List<UserCard> {

        val meDoc = firestore.collection("users").document(currentUid).get().await()
        val myGender = meDoc.getString("gender") ?: ""
        val lookingFor = meDoc.getString("lookingFor") ?: ""

        val seenUids = getSeenUids(currentUid)

        val snapshot = firestore.collection("users").get().await()

        return snapshot.documents
            .filter { doc ->
                val uid = doc.id
                val theirGender = doc.getString("gender") ?: ""
                val theirLookingFor = doc.getString("lookingFor") ?: ""

                uid != currentUid &&
                uid !in seenUids &&
                isCompatible(myGender, lookingFor, theirGender, theirLookingFor)

            }.map { doc ->
                UserCard(
                    uid = doc.id,
                    name = doc.getString("name") ?: "",
                    age = calculateAge(doc.getString("birthDate") ?: ""),
                    city = doc.getString("city") ?: "",
                    country = doc.getString("country") ?: "",
                    gender = doc.getString("gender") ?: "",
                    bio = doc.getString("bio") ?: "",
                    work = doc.getString("work") ?: "",
                    hobbies = (doc.get("hobbies") as? List<*>)
                        ?.filterIsInstance<String>() ?: emptyList(),
                    profilePhotoUrl = doc.getString("profilePhotoUrl") ?: "",
                    photos = (doc.get("photos") as? List<*>)
                        ?.filterIsInstance<String>() ?: emptyList(),
                )
            }

    }


    private suspend fun getSeenUids(uid: String): Set<String> {
        val liked = firestore.collection("likes")
            .document(uid).collection("given")
            .get().await().documents.map { it.id }

        val disliked = firestore.collection("dislikes")
            .document(uid).collection("given")
            .get().await().documents.map { it.id }

        return (liked + disliked).toSet()
    }

    private fun isCompatible(
        myGender: String,
        lookingFor: String,
        theirGender: String,
        theirLooking: String,
    ): Boolean {
        val iLikeThem = lookingFor == "Ambos" || lookingFor == theirGender
        val theyLikeMe = lookingFor == "Ambos" || theirLooking == myGender
        return iLikeThem && theyLikeMe
    }


    /**
     * Repeated function
     *
     */
    private fun calculateAge(birthDateStr: String): Int {
        return try {
            val formatter = DateTimeFormatter.ofPattern("d/M/yyyy")
            val birthDate = LocalDate.parse(birthDateStr, formatter)
            val today = LocalDate.now()
            var age = today.year - birthDate.year

            if (today.dayOfYear < birthDate.dayOfYear) age--
            age

        } catch (e: Exception) {
            0
        }
    }

}