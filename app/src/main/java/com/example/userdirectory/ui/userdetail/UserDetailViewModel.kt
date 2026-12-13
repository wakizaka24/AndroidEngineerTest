package com.example.userdirectory.ui.userdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userdirectory.core.ApiResult
import com.example.userdirectory.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: UserRepository,
) : ViewModel() {
    private val userId = savedStateHandle.get<Int>("userId")
    private val _uiState = MutableStateFlow<UserDetailUiState>(UserDetailUiState.Loading)
    val uiState = _uiState.asStateFlow()
    private var loadJob: Job? = null

    init { loadUser() }

    fun loadUser() {
        val id = userId
        if (id == null || id <= 0) {
            _uiState.value = UserDetailUiState.InvalidId
            return
        }
        loadJob?.cancel()
        _uiState.value = UserDetailUiState.Loading
        loadJob = viewModelScope.launch {
            _uiState.value = when (val result = repository.getUser(id)) {
                is ApiResult.Success -> UserDetailUiState.Content(result.data)
                is ApiResult.Failure -> UserDetailUiState.Error
            }
        }
    }
}
