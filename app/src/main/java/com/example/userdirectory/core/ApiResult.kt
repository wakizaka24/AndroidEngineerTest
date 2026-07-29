package com.example.userdirectory.core

/**
 * A minimal result wrapper used by the data layer so the UI layer never has to
 * deal with exceptions directly.
 */
sealed interface ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>
    data class Failure(val error: Throwable) : ApiResult<Nothing>
}
