package com.example.taskmanager.feature_auth.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserModel(
    @SerialName("avatar")
    val avatar: String,
    @SerialName("bio")
    val bio: String,
    @SerialName("email")
    val email: String,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("phoneNumber")
    val phoneNumber: String,
    @SerialName("role")
    val role: String,
    @SerialName("username")
    val username: String
)