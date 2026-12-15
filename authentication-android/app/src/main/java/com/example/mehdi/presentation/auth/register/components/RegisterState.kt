package com.example.mehdi.presentation.auth.register.components

data class RegisterState(
    val name:String = "",
    val username: String = "",
    val password:String = "",
    val isLoading: Boolean = false,
)
