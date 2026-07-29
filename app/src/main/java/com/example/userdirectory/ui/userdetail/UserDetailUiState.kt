package com.example.userdirectory.ui.userdetail

import com.example.userdirectory.domain.model.User

data class UserDetailUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
)
