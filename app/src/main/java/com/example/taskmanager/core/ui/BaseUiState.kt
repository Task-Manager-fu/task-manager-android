package com.example.taskmanager.core.ui
sealed class BaseUiState<out T> {
    object Loading : BaseUiState<Nothing>()
    data class Success<T>(val data: T) : BaseUiState<T>()
    data class Error(val message: String) : BaseUiState<Nothing>()
}