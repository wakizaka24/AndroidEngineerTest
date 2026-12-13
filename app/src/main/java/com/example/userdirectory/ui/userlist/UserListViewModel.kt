package com.example.userdirectory.ui.userlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userdirectory.core.ApiResult
import com.example.userdirectory.data.local.FavoritesStore
import com.example.userdirectory.data.repository.UserRepository
import com.example.userdirectory.domain.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job
import javax.inject.Inject

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val repository: UserRepository,
    private val favoritesStore: FavoritesStore,
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserListUiState())
    val uiState: StateFlow<UserListUiState> = _uiState.asStateFlow()

    // Cache of the users fetched from the API, used to apply the search filter.
    private var allUsers: List<User> = emptyList()
    private var loadJob: Job? = null

    init {
        _uiState.update { it.copy(favoriteIds = favoritesStore.getFavoriteIds()) }
        loadUsers()
    }

    fun loadUsers() {
        loadJob?.cancel()
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        loadJob = viewModelScope.launch {
            when (val result = repository.getUsers()) {
                is ApiResult.Success -> {
                    allUsers = result.data.toList()
                    _uiState.update { it.copy(isLoading = false, users = filterUsers(allUsers, it.query)) }
                }

                is ApiResult.Failure -> _uiState.update {
                    it.copy(isLoading = false, errorMessage = "Unable to load users")
                }
            }
        }
    }

    fun onQueryChange(query: String) {
        _uiState.update { it.copy(query = query, users = filterUsers(allUsers, query)) }
    }

    fun toggleFavorite(userId: Int) {
        favoritesStore.toggle(userId)
        _uiState.update { it.copy(favoriteIds = favoritesStore.getFavoriteIds()) }
    }
}
