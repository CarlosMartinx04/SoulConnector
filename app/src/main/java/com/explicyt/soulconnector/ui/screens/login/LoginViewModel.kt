package com.explicyt.soulconnector.ui.screens.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.util.fastCbrt
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explicyt.soulconnector.data.repository.UserRepository
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val userRepository = UserRepository()

    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var navigateToHome by mutableStateOf(false)
        private set

    fun onEmailChange(value: String) { email = value }

    fun onPasswordChange(value: String) { password = value }

    fun onLoginClick() {
        if (email.isBlank() || password.isBlank()) {
            errorMessage = "Rellena todos los campos"

            if (email.isBlank())
                errorMessage = "Rellena el correo electronico"
            else (password.isBlank())
            errorMessage = "Rellena la contraseña"
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            val user = userRepository.login(email, password)

            if (user != null) {
                navigateToHome = true
            } else {
                errorMessage = "Email o contraseña incorrectos"
            }
            isLoading = false
        }
    }

    fun onNavigatedToHome() {
        navigateToHome = false
    }

}