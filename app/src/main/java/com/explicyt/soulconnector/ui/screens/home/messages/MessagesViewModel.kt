package com.explicyt.soulconnector.ui.screens.home.messages

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explicyt.soulconnector.data.repository.ChatRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.regex.Matcher


class MessagesViewModel: ViewModel() {

    private val chatRepository = ChatRepository()
    val currentUid = FirebaseAuth.getInstance().currentUser?.uid ?:""

    private val _conversationsSate = MutableStateFlow(ConversationsUiState())
    val conversationsState: StateFlow<ConversationsUiState> = _conversationsSate.asStateFlow()

    private val _chatState = MutableStateFlow(ChatUiState())
    val chatState: StateFlow<ChatUiState> = _chatState.asStateFlow()

    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()


    fun openChat(matchId: String, otherUid: String) {
        viewModelScope.launch {
            _chatState.update { it.copy(isLoading = true) }

            val (name, photo) = chatRepository.getOtherUserInfo(otherUid)
            _chatState.update {
                it.copy(otherName = name, otherPhotoUrl = photo)
            }

            chatRepository.markAsRead(matchId)

            chatRepository.getMessages(matchId)
                .catch { e ->
                    _chatState.update {
                        it.copy(isLoading = false, errorMessage = e.message)
                    }
                }
                .collect(){ messages ->
                    _chatState.update {
                        it.copy(isLoading = false, messages = messages)
                    }
                }

        }
    }


    fun sendMessage(matchId: String, otherUid: String) {
        val text=_inputText.value.trim()
        if (text.isBlank()) return

        viewModelScope.launch {
            _chatState.update { it.copy(isSending = true) }
            _inputText.value = ""
            try {
                chatRepository.sendMessages(matchId, text, otherUid)
            } catch (e: Exception){
                _chatState.update { it.copy(errorMessage = "Error al enviar mensaje.") }
            } finally {
                _chatState.update { it.copy(isSending = false) }
            }
        }
    }

    fun onInputChange(text: String){
        _inputText.value = text
    }

    fun clearChat(){
        _chatState.value = ChatUiState()
    }

}