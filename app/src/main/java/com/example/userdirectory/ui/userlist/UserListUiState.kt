package com.example.userdirectory.ui.userlist

import com.example.userdirectory.domain.model.User

data class UserListUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val query: String = "",
    val favoriteIds: Set<Int> = emptySet(),
    val errorMessage: String? = null,
)
