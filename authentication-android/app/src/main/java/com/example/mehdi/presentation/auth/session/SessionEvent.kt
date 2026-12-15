package com.example.mehdi.presentation.auth.session

sealed interface SessionEvent {
    data class ShowSnackBar(val message: String): SessionEvent
}