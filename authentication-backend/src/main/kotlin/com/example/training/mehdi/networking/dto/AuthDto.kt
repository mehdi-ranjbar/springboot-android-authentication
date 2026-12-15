package com.example.training.mehdi.networking.dto

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val username: String,
)

data class RegisterResponse(
    val token: String,
    val username: String,
)

data class AuthResponse(
    val message: String,
    val username: String? = null,
)