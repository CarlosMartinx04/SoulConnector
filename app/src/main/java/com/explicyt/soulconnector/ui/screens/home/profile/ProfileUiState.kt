package com.explicyt.soulconnector.ui.screens.home.profile


data class ProfileUiState(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val age: Int = 0,
    val city: String = "",
    val country: String = "",
    val gender: String = "",
    val lookingFor: String = "",
    val bio: String = "",
    val work: String = "",
    val hobbies: List<String> = emptyList(),
    val profilePhotoUrl: String? = null,
    val photos: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isUploadingPhoto: Boolean = false,
    val errorMessage: String? = null,
    val saveSuccess: Boolean = false,
)
