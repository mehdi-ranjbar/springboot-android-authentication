package com.example.mehdi.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateUserRequest(
    val username: String,
    val password: String,
    val name: String,
)

@Serializable
data class UserResponse(
    val userId: Long,
    val username: String,
    val name: String
)
