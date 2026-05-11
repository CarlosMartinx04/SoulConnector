package com.explicyt.soulconnector.ui.screens.home.discover


data class UserCard(
    val uid: String = "",
    val name: String = "",
    val age: Int = 0,
    val city: String = "",
    val country: String = "",
    val gender: String = "",
    val bio: String = "",
    val work: String = "",
    val hobbies: List<String> = emptyList(),
    val profilePhotoUrl: String? = null,
    val photos: List<String> = emptyList(),
)

data class DiscoverUiState(
    val cards: List<UserCard> = emptyList(),
    val isLoading: Boolean = false,
    val isEmpty: Boolean = false,
    val errorMessage: String? = null,
    val matchName: String? = null,
)
