package com.explicyt.soulconnector.ui.screens.home.likes

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class LikesViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    private val currentUid get() = auth.currentUser?.uid ?: ""

    private val _uiState = MutableStateFlow(LikesUiState())
    val uiState: StateFlow<LikesUiState> = _uiState.asStateFlow()

    init {
        loadLike()
    }

    private fun loadLike() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val iLikedSet = firestore
                    .collection("likes")
                    .document(currentUid)
                    .collection("given")
                    .get().await().documents.map { it.id }.toSet()

                val likedMeSet = firestore
                    .collection("likes")
                    .document(currentUid)
                    .collection("received")
                    .get().await().documents.map { it.id }.toSet()

                val allUids = (iLikedSet + likedMeSet).toSet()

                val users = allUids.mapNotNull { uid ->
                    try {
                        val doc = firestore.collection("users").document(uid).get().await()
                        LikeUser(
                            uid = uid,
                            name = doc.getString("name") ?: "",
                            age = calculateAge(doc.getString("birthDate") ?: ""),
                            profilePhotoUrl = doc.getString("profilePhotoUrl")
                                ?: (doc.get("photo") as? List<*>)?.filterIsInstance<String>()
                                    ?.firstOrNull(),
                            iLikedThem = uid in iLikedSet,
                            hasLikeMe = uid in likedMeSet,
                        )
                    } catch (e: Exception) {
                        null
//                        Log.e("LikesViewModel", "Error carga: ${e.message}")
                    }
                }.sortedByDescending { it.iLikedThem } //order
                _uiState.update { it.copy(users = users, isLoading = false) }

            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Error cargando Likes") }
                Log.e("LikesViewModel", "Error cargando likes: ${e.message}")
            }
        }
    }

    fun onMatchDismissed() = _uiState.update { it.copy(matchName = null) }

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