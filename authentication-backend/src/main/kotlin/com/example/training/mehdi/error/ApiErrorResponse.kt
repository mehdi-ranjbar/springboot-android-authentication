package com.example.training.mehdi.error

import java.time.Instant

data class ApiErrorResponse(
    val status : Int,
    val error : String,
    val message : String,
    val timestamp : Instant = Instant.now()
)
