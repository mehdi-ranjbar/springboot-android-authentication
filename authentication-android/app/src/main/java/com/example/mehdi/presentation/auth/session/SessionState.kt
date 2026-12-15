package com.example.mehdi.presentation.auth.session

import com.example.mehdi.data.dto.UserResponse

sealed interface SessionState {
    data object Checking: SessionState
    data class Authenticated(val user: UserResponse): SessionState
    data object UnAuthenticated: SessionState
    data object AuthenticationFailed: SessionState
}