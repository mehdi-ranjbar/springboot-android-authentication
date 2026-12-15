package com.example.mehdi.presentation.auth.login.components

sealed interface LoginEvents {
    data class ShowSnackBar(val message: String): LoginEvents

    data object OnLoginSuccess: LoginEvents
}