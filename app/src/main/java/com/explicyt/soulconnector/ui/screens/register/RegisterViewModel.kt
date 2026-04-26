package com.explicyt.soulconnector.ui.screens.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explicyt.soulconnector.data.repository.UserRepository
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlin.math.log

class RegisterViewModel : ViewModel() {

    private val userRepository = UserRepository()

    var currentStep by mutableStateOf(1)
        private set

    val totalSteps = 6

    var name by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var confirmPassword by mutableStateOf("")
        private set

    var birthDay by mutableStateOf(LocalDate.now().minusYears(18).dayOfMonth)
        private set
    var birthMonth by mutableStateOf(LocalDate.now().minusYears(18).monthValue)
        private set
    var birthYear by mutableStateOf(LocalDate.now().minusYears(18).year)
        private set

    var gender by mutableStateOf("")
        private set
    var lookingFor by mutableStateOf("")
        private set
    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set
    var navigateToHome by mutableStateOf(false)
        private set

    fun onNextStep() {
        if (validateCurrentStep()) {
            errorMessage = null
            currentStep++
        }
    }

    fun onPreviousStep() {
        if (currentStep > 1) {
            errorMessage = null
            currentStep--
        }
    }

    private fun validateCurrentStep(): Boolean {
        errorMessage = null
        return when (currentStep) {
            1 -> if (name.isBlank()) {
                errorMessage = "Introduce tu nombre"
                false
            } else true

            2 -> if (!email.contains("@")) {
                errorMessage = "Email no válido"
                false
            } else true

            3 -> when {
                password.length < 6 -> {
                    errorMessage = "La contraseña debe de tener un minimoo 6 caracteres"
                    false
                }

                password != confirmPassword -> {
                    errorMessage = "Las contraseñas no coinciden"
                    false
                }
                else -> true
            }

            4 -> {
                val birthDate = try {
                    LocalDate.of(birthYear, birthMonth, birthDay)
                } catch (e: Exception) {
                    errorMessage = "Fecha no valida"
                    return false
                }
                val minAge = LocalDate.now().minusYears(18)
                if(birthDate.isAfter(minAge)) {
                    errorMessage = "Debes tener al menos 18 años"
                    false
                } else true
            }

            5 -> if (gender.isBlank()) {
                errorMessage = "Selecciona una opción"
                false
            } else true

            6 -> if (lookingFor.isBlank()) {
                errorMessage = "Selecciona una opción"
                false
            } else true

            else -> true
        }
    }

    fun onNameChange(value: String) {
        name = value
    }

    fun onEmailChange(value: String) {
        email = value
    }

    fun onPasswordChange(value: String) {
        password = value
    }
    fun onConfirmPasswordChange(value: String) {
        confirmPassword = value
    }

    fun onBirthDayChange (value: Int){
        birthDay = value
    }
    fun onBirthMonthChange (value: Int){
        birthMonth = value
    }
    fun onBirthYearChange (value: Int){
        birthYear = value
    }

    fun onGenderChange(value: String) {
        gender = value
    }

    fun onLookingForChange(value: String) {
        lookingFor = value
    }

    fun onRegisterClick() {
        if (!validateCurrentStep()) return
        viewModelScope.launch {

            isLoading = true
            errorMessage = null

            val birthDate = "$birthDay/$birthMonth/$birthYear"

            val user = userRepository.register(
                email = email,
                password = password,
                name = name,
                birthDate = birthDate,
                gender = gender,
                lookingFor = lookingFor,
            )

            if (user != null) {
                navigateToHome = true
            } else {
                errorMessage = "Error al crear cuenta nueva."
            }

            isLoading = false

        }
    }

    fun onNavigatedToHome() {
        navigateToHome = false
    }

}


