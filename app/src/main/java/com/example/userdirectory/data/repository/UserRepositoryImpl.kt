package com.example.userdirectory.data.repository

import com.example.userdirectory.core.ApiResult
import com.example.userdirectory.data.remote.UserApi
import com.example.userdirectory.data.remote.dto.toDomain
import com.example.userdirectory.di.IoDispatcher
import com.example.userdirectory.domain.model.User
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: UserApi,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : UserRepository {

    override suspend fun getUsers(): ApiResult<List<User>> = withContext(ioDispatcher) {
        runCatching { api.getUsers().map { it.toDomain() } }
            .fold(
                onSuccess = { ApiResult.Success(it) },
                onFailure = {
                    if (it is CancellationException || it !is Exception) throw it
                    ApiResult.Failure(it)
                },
            )
    }

    override suspend fun getUser(id: Int): ApiResult<User> = withContext(ioDispatcher) {
        runCatching { api.getUser(id).toDomain() }
            .fold(
                onSuccess = { ApiResult.Success(it) },
                onFailure = {
                    if (it is CancellationException || it !is Exception) throw it
                    ApiResult.Failure(it)
                },
            )
    }
}
