package com.explicyt.soulconnector.ui.screens.home.profile

import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.util.doubleFromBits
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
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

class ProfileViewModel: ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private val _navigateToLanding = MutableStateFlow(false)
    val navigateToLanding: StateFlow<Boolean> = _navigateToLanding.asStateFlow()

    init {loadProfile()}

    private fun loadProfile(){
        val uid = auth.currentUser?.uid?:return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val doc = firestore.collection("users").document(uid).get().await()
                _uiState.update {
                    it.copy(
                        uid = uid,
                        name = doc.getString("name") ?: "",
                        email = doc.getString("name") ?: "",
                        age = calculateAge(doc.getString("birthDate") ?: ""),
                        city = doc.getString("city") ?: "",
                        country = doc.getString("name") ?: "",
                        gender = doc.getString("name") ?: "",
                        lookingFor = doc.getString("name") ?: "",
                        bio = doc.getString("name") ?: "",
                        work = doc.getString("name") ?: "",
                        hobbies = (doc.get("hobbies") as? List<*>)?.filterIsInstance<String>() ?: emptyList(),
                        profilePhotoUrl = doc.getString("profilePhotoUrl") ?: "",
                        photos = (doc.get("photos") as? List<*>)?.filterIsInstance<String>() ?: emptyList(),
                        isLoading = false,
                    )
                }
            } catch (e: Exception){
                _uiState.update { it.copy(isLoading = false, errorMessage = "Error cargando perfil") }
            }
        }

    }

    fun saveProfile() {
        val uid = auth.currentUser?.uid ?:return
        val state = _uiState.value
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                firestore.collection("users").document(uid).update(
                    mapOf(
                        "bio" to state.bio,
                        "work" to state.work,
                        "city" to state.city,
                        "country" to state.country,
                        "hobbies" to state.hobbies,
                    )
                ).await()
                _uiState.update { it.copy( isSaving = false, saveSuccess = true ) }
            } catch (e: Exception) {
                _uiState.update { it.copy( isSaving = false, errorMessage = "Error guardado perfil") }
            }
        }
    }

    fun onBioChange(value: String) = _uiState.update { it.copy(bio = value) }
    fun onWorkChange(value: String) = _uiState.update { it.copy(work = value) }
    fun onCityChange(value: String) = _uiState.update { it.copy(city = value) }
    fun onCountryChange(value: String) = _uiState.update { it.copy(country = value) }

    fun addHobby(hobby: String){
        val trimmed = hobby.trim()
        if (trimmed.isBlank()) return
        val current = _uiState.value.hobbies
        if(!current.contains(trimmed))
            _uiState.update { it.copy(hobbies = current + trimmed) }
    }

    fun removeHobby(hobby: String) = _uiState.update { it.copy(hobbies = it.hobbies - hobby) }

    fun logout() { auth.signOut(); _navigateToLanding.value = true }
    fun onNavigateToLanding() { _navigateToLanding.value = false }
    fun onSaveHandled() = _uiState.update { it.copy(saveSuccess = false) }

    private fun calculateAge(birthDateStr: String): Int {
        return try {
            val formatter = DateTimeFormatter.ofPattern("d/M/yyyy")
            val birthDate = LocalDate.parse(birthDateStr, formatter)
            val today = LocalDate.now()
            var age = today.year - birthDate.year

            if (today.dayOfYear < birthDate.dayOfYear) age--
            age
        } catch (e: Exception) { 0 }
    }



}