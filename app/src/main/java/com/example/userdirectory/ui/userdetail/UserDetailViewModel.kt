package com.example.userdirectory.ui.userdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userdirectory.core.ApiResult
import com.example.userdirectory.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: UserRepository,
) : ViewModel() {
    val uiState = MutableStateFlow(UserDetailUiState())
    private val userId: Int = savedStateHandle.get<String>("userId")!!.toInt()
    private var loadJob: Job? = null

    init {
        loadUser()
    }

    private fun loadUser() {
        loadJob?.cancel()
        uiState.value = uiState.value.copy(isLoading = true)
        loadJob = viewModelScope.launch {
            when (val result = repository.getUser(userId)) {
                is ApiResult.Success -> uiState.value = uiState.value.copy(isLoading = false, user = result.data)
                is ApiResult.Failure -> Unit
            }
        }
    }
}
