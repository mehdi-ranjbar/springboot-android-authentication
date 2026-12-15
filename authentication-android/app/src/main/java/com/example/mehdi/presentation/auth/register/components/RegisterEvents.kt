package com.example.mehdi.presentation.auth.register.components

sealed interface RegisterEvents {
    data class ShowSnackBar(val message: String): RegisterEvents

    data object OnRegisterSuccess: RegisterEvents
}