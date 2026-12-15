package com.example.mehdi.presentation.auth.login.components

data class LoginState(
    val username: String= "",
    val password: String= "",
    val isLoading: Boolean = false,
)