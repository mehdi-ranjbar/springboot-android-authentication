package com.example.mehdi.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val message: String,
    val username: String?= null
)

@Serializable
data class LoginRequest(
    val username: String,
    val password: String
)