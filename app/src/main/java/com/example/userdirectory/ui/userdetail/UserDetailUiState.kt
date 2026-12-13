package com.example.userdirectory.ui.userdetail

import com.example.userdirectory.domain.model.User

sealed interface UserDetailUiState {
    data object Loading : UserDetailUiState
    data class Content(val user: User) : UserDetailUiState
    data object Error : UserDetailUiState
    data object InvalidId : UserDetailUiState
}
