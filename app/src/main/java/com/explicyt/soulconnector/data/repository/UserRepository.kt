package com.explicyt.soulconnector.data.repository

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import kotlin.time.Clock

class UserRepository {
    private val auth = FirebaseAuth.getInstance()
    private val firebase = FirebaseFirestore.getInstance()

    suspend fun login(email: String, password: String): FirebaseUser? {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            result.user
        } catch (e: Exception) {
            null
        }
    }


    suspend fun register(
        name: String,
        email: String,
        password: String,
        birthDate: String,
        gender: String,
        lookingFor: String,
    ): FirebaseUser? {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user ?: return null

            Log.d("UserRepository", "Usuario Auth creado: ${user.uid}")

            val userProfile = hashMapOf(
                "uid" to user.uid,
                "name" to name,
                "email" to email,
                "birthDate" to birthDate,
                "gender" to gender,
                "lookingFor" to lookingFor,
                "createdAt" to System.currentTimeMillis(),
            )

            firebase
                .collection("users")
                .document(user.uid)
                .set(userProfile)
                .await()
            Log.d("UserRepository", "fire store guardado correctamente")

            user
        } catch (e: Exception) {
            Log.e("UserRepository", "Error: ${e.message}")
            null
        }
    }

    fun getCurrentUser(): FirebaseUser? {
        return auth.currentUser
    }

    fun logout() {
        auth.signOut()
    }
}