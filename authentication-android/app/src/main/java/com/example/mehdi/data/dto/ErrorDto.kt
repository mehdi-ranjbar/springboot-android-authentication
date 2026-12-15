package com.example.mehdi.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class ApiErrorResponse(
    val status: Int,
    val error: String,
    val message: String
)
