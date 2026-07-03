package com.example.taskmanager.core.network

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun <T> safeApiCall(
    dispatcher: CoroutineDispatcher = Dispatchers.IO,
    apiCall: suspend () -> BaseApiResponse<T>
): ApiResult<T> {
    return withContext(dispatcher) {
        try {
            val response = apiCall()

            if (response.success) {
                val data = response.data

                if (data != null) {
                    ApiResult.Success(data)
                } else {
                    ApiResult.Error(
                        message = response.message ?: "Empty response"
                    )
                }
            } else {
                ApiResult.Error(
                    message = response.message ?: "Request failed"
                )
            }

        } catch (e: Exception) {
            NetworkExceptionMapper.map(e)
        }
    }
}