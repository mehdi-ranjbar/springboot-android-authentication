package com.example.mehdi.domain.repository

import com.example.mehdi.core.error.DataError
import com.example.mehdi.core.error.Result
import com.example.mehdi.data.dto.AuthResponse
import com.example.mehdi.data.dto.CreateUserRequest
import com.example.mehdi.data.dto.LoginRequest
import com.example.mehdi.data.dto.UserResponse

interface MainRepository{
    suspend fun register(request: CreateUserRequest): Result<AuthResponse, DataError.Remote>
    suspend fun login(request: LoginRequest): Result<AuthResponse, DataError.Remote>

    suspend fun logout(): Result<AuthResponse, DataError.Remote>

    suspend fun getCurrentUser(): Result<UserResponse, DataError.Remote>
}


