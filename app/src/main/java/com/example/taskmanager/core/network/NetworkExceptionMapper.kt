package com.example.taskmanager.core.network

import com.google.gson.JsonSyntaxException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLHandshakeException

object NetworkExceptionMapper {

    fun map(throwable: Throwable): ApiResult<Nothing> {
        return when (throwable) {

            // 🔌 No Internet
            is UnknownHostException,
            is ConnectException -> ApiResult.NetworkError

            // ⏱ Timeout
            is SocketTimeoutException -> ApiResult.Error(
                message = "Request timeout",
                code = null
            )

            // 🌐 HTTP errors
            is HttpException -> handleHttpException(throwable)

            // 🧱 Serialization issues
            is JsonSyntaxException,
            is SerializationException -> ApiResult.Error(
                message = "Data parsing error"
            )

            // 🔒 Security / auth
            is SSLHandshakeException -> ApiResult.Error(
                message = "Security error"
            )

            // ⚠️ fallback
            else -> ApiResult.UnknownError
        }
    }

    private fun handleHttpException(e: HttpException): ApiResult.Error {
        return when (e.code()) {

            400 -> ApiResult.Error("Bad request", 400)
            401 -> ApiResult.Error("Unauthorized", 401)
            403 -> ApiResult.Error("Forbidden", 403)
            404 -> ApiResult.Error("Not found", 404)
            500 -> ApiResult.Error("Server error", 500)

            else -> ApiResult.Error(
                message = "HTTP error: ${e.code()}",
                code = e.code()
            )
        }
    }
}