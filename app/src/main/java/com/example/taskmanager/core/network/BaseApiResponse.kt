package com.example.taskmanager.core.network

data class BaseApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val message: String?,
    val errors: List<String>? = null,
    val timestamp: Long? = null
)