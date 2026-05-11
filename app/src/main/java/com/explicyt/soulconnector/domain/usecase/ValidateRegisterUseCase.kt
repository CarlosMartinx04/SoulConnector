package com.explicyt.soulconnector.domain.usecase

import androidx.compose.material3.ElevatedCard
import org.checkerframework.checker.units.qual.s
import java.time.LocalDate
import javax.annotation.processing.Generated

class ValidateRegisterUseCase {

    operator fun invoke(
        step: Int,
        params: Map<String, String>
    ): String? {
        return when (step) {
            1 -> validateAccountInfo(
                name = params["name"] ?: "",
                email = params["email"] ?: "",
            )

            2 -> validatePasswords(
                password = params["password"] ?: "",
                confirmPassword = params["confirmPassword"] ?: "",
            )

            3 -> validateBirtDay(
                day = params["day"]?.toIntOrNull() ?: 0,
                month = params["month"]?.toIntOrNull() ?: 0,
                year = params["year"]?.toIntOrNull() ?: 0,
            )

            4 -> validatePreferences(
                gender = params["gender"] ?: "",
                lookingFor = params["lookingFor"] ?: "",
            )
            else -> null
        }
    }


    private fun validateAccountInfo(name: String, email: String): String? {
        return when {
            name.isBlank() -> "Introduce tu nombre"
            name.length < 2 -> "El nombre es demasiado corto"
            email.isBlank() -> "Introduce tu email"
            !email.contains("@") or !email.contains(".") -> "Email no valido"
            else -> null
        }
    }

    private fun validatePasswords(password: String, confirmPassword: String): String? {
        return when {
            password.isBlank() -> "Introduce tu contraseña"
            password.length < 6 -> "Minimo 6 caracteres"
            password != confirmPassword -> "No coinciden"
            else -> null
        }
    }

    private fun validateBirtDay(day: Int, month: Int, year: Int): String? {
        val birthDate = try {
            LocalDate.of(year, month, day)
        } catch (e: Exception) {
            return "Fecha no valida"
        }

        val minAge = LocalDate.now().minusYears(18)
        return if (birthDate.isAfter(minAge))
            "Debes tener al menos 18 años"
        else null
    }

    private fun validatePreferences(gender: String, lookingFor: String): String? {
        return when {
            gender.isBlank() -> "Selecciona un Género"
            lookingFor.isBlank() -> "Selecciona que estas buscando"
            else -> null
        }

    }

}