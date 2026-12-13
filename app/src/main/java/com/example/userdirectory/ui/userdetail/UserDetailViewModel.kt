package com.example.userdirectory.ui.userdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.userdirectory.core.ApiResult
import com.example.userdirectory.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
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

    init {
        loadUser()
    }

    private fun loadUser() {
        uiState.value = uiState.value.copy(isLoading = true)
        GlobalScope.launch(Dispatchers.IO) {
            when (val result = repository.getUser(userId)) {
                is ApiResult.Success -> uiState.value = uiState.value.copy(isLoading = false, user = result.data)
                is ApiResult.Failure -> Unit
            }
        }
    }
}
