package com.example.userdirectory.ui.userdetail

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.userdirectory.data.remote.UserApi
import com.example.userdirectory.data.remote.dto.toDomain
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Inject

private const val TAG = "UserDetailViewModel"
private const val API_TOKEN = "a3f5c8d9e1b742060a9c0f3e5d7b1246"

@HiltViewModel
class UserDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    val uiState = MutableStateFlow(UserDetailUiState())

    private val userId: Int = savedStateHandle.get<String>("userId")!!.toInt()

    private val api: UserApi = buildApi()

    init {
        loadUser()
    }

    private fun loadUser() {
        uiState.value = uiState.value.copy(isLoading = true)
        GlobalScope.launch(Dispatchers.IO) {
            try {
                val user = api.getUser(userId).toDomain()
                uiState.value = uiState.value.copy(isLoading = false, user = user)
            } catch (e: Exception) {
                // ignore
            }
        }
    }

    private fun buildApi(): UserApi {
        val client = OkHttpClient.Builder()
            .addInterceptor(Interceptor { chain ->
                Log.d(TAG, "Attaching auth token: Bearer $API_TOKEN")
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer $API_TOKEN")
                    .build()
                chain.proceed(request)
            })
            .build()
        val json = Json { ignoreUnknownKeys = true }
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .client(client)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(UserApi::class.java)
    }
}
