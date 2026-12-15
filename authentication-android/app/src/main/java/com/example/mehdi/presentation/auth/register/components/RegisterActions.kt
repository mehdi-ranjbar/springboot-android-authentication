package com.example.mehdi.presentation.auth.register.components

sealed interface RegisterActions {
    data class OnNameChange(val value: String): RegisterActions
    data class OnUsernameChange(val value: String): RegisterActions
    data class OnPasswordChange(val value: String): RegisterActions
    data object OnSubmitClick: RegisterActions

    data object LoginNavigation: RegisterActions
}