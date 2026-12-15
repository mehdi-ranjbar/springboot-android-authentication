package com.example.training.mehdi.networking.dto

data class CreateUserRequest(
    val username : String,
    val password : String,
    val name : String,
)

data class UserResponse(
    val userId : Long,
    val username : String,
    val name : String?,
)