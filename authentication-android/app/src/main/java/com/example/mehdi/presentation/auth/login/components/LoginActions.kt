package com.example.mehdi.presentation.auth.login.components

sealed interface LoginActions {
    data class OnUsernameChange(val value: String): LoginActions
    data class OnPasswordChange(val value: String): LoginActions
    data object OnSubmitClick: LoginActions

    data object RegisterNavigation: LoginActions
}