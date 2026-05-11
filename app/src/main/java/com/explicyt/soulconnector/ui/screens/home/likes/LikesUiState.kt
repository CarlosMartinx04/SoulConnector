package com.explicyt.soulconnector.ui.screens.home.likes

data class LikeUser(
    val uid: String = "",
    val name: String = "",
    val age: Int = 0,
    val profilePhotoUrl: String? = null,
    val iLikedThem: Boolean = false,
    val hasLikeMe: Boolean = false,
)

data class LikesUiState(
    val users: List<LikeUser> = emptyList(),
    val errorMessage: String? = null,
    val matchName: String? = null,
    val isLoading: Boolean = false,
)