package com.explicyt.soulconnector.ui.screens.home.discover

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.explicyt.soulconnector.domain.usecase.DetectMatchUseCase
import com.explicyt.soulconnector.domain.usecase.GetCompatibleUsersUseCase
import com.explicyt.soulconnector.domain.usecase.SaveLikeUseCase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class DiscoverViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    private val getCompatibleUsers = GetCompatibleUsersUseCase()
    private val saveLike = SaveLikeUseCase()
    private val detectMatch = DetectMatchUseCase()

    private val _uiState = MutableStateFlow(DiscoverUiState())
    val uiState: StateFlow<DiscoverUiState> = _uiState.asStateFlow()

    private val currentUid get() = auth.currentUser?.uid ?: ""

    init {
        loadCards()
    }

    fun loadCards() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val cards = getCompatibleUsers(currentUid)
                _uiState.update {
                    it.copy(
                        cards = cards,
                        isLoading = false,
                        isEmpty = cards.isEmpty()
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error al cargar perfiles."
                    )
                }
            }
        }
    }


    fun onLike() {
        val card = _uiState.value.cards.firstOrNull() ?: return
        viewModelScope.launch {
            try {
                saveLike(currentUid, card.uid)

                val isMatch = detectMatch(currentUid, card.uid)
                if (isMatch) {
                    _uiState.update { it.copy(matchName = card.name) }
                }
                Log.d("Like","LikeDado")
                nextCard()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Error al pasar") }
            }
        }
    }

    fun onDislike() {
        val card = _uiState.value.cards.firstOrNull() ?: return
        viewModelScope.launch {
            try {

                firestore.collection("dislikes")
                    .document(currentUid)
                    .collection("given")
                    .document(card.uid)
                    .set(mapOf("uid" to card.uid))
                    .await()
                nextCard()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Error al pasar") }
            }
        }
    }


    private fun nextCard() {
        val remaining = _uiState.value.cards.drop(1)
        _uiState.update { it.copy(cards = remaining, isEmpty = remaining.isEmpty()) }
    }

    fun onMatchDismissed() {
        _uiState.update { it.copy(matchName = null) }
    }

    fun onRetry() = loadCards()


}