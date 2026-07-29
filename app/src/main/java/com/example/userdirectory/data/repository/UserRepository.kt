package com.example.userdirectory.data.repository

import com.example.userdirectory.core.ApiResult
import com.example.userdirectory.domain.model.User

interface UserRepository {
    suspend fun getUsers(): ApiResult<List<User>>
    suspend fun getUser(id: Int): ApiResult<User>
}
