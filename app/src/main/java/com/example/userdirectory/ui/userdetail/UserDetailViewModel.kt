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
    private val _uiState = MutableStateFlow(UserDetailUiState())
    val uiState = _uiState.asStateFlow()
    private val userId: Int = savedStateHandle.get<String>("userId")!!.toInt()
    private var loadJob: Job? = null

    init {
        loadUser()
    }

    private fun loadUser() {
        loadJob?.cancel()
        _uiState.value = _uiState.value.copy(isLoading = true)
        loadJob = viewModelScope.launch {
            when (val result = repository.getUser(userId)) {
                is ApiResult.Success -> _uiState.value = _uiState.value.copy(isLoading = false, user = result.data)
                is ApiResult.Failure -> Unit
            }
        }
    }
}
