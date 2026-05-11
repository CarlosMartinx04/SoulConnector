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



import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.Credential
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.ClearCredentialException
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.lifecycleScope
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.Firebase
import com.explicyt.soulconnector.R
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