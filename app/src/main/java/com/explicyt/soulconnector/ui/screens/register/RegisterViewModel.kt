package com.explicyt.soulconnector.ui.screens.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explicyt.soulconnector.data.repository.UserRepository
import com.explicyt.soulconnector.domain.usecase.ValidateRegisterUseCase
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlin.math.log

class RegisterViewModel : ViewModel() {

    private val userRepository = UserRepository()
    private val validateRegister = ValidateRegisterUseCase()


    var currentStep by mutableStateOf(1)
        private set
    val totalSteps = 4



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

        val error = validateRegister (
            step = currentStep,
            params = buildParams(),
        )

        if (error != null) {
            errorMessage = error
            return
        }
        errorMessage = null
        currentStep++
    }

    fun onPreviousStep() {
        if (currentStep > 1) {
            errorMessage = null
            currentStep--
        }
    }


    private fun buildParams(): Map<String, String> = mapOf(

        "name" to name,
        "email" to email,
        "password" to password,
        "confirmPassword" to confirmPassword,
        "day" to birthDay.toString(),
        "month" to birthMonth.toString(),
        "year" to birthYear.toString(),
        "gender" to gender,
        "lookingFor" to lookingFor,

    )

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
        val error = validateRegister(step = currentStep, params = buildParams())
        if (error!=null) { errorMessage = error; return }


        viewModelScope.launch {

            isLoading = true
            errorMessage = null

            val birthDate = "$birthDay/$birthMonth/$birthYear"

            val user = userRepository.register(
                name = name,
                email = email,
                password = password,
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


