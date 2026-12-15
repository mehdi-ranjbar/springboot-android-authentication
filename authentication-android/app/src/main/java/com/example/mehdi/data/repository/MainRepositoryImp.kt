package com.example.mehdi.data.repository

import com.example.mehdi.core.data.safeCall
import com.example.mehdi.core.error.DataError
import com.example.mehdi.core.error.Result
import com.example.mehdi.data.dto.AuthResponse
import com.example.mehdi.data.dto.CreateUserRequest
import com.example.mehdi.data.dto.LoginRequest
import com.example.mehdi.data.dto.UserResponse
import com.example.mehdi.domain.repository.MainRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class MainRepositoryImp (
    private val httpClient: HttpClient,
): MainRepository{
    private val BASE_URL = "http://10.0.2.2:8080/api/v1"


    override suspend fun register(request: CreateUserRequest): Result<AuthResponse, DataError.Remote> {
        return safeCall {
            httpClient.post("${BASE_URL}/auth/register"){
                setBody(request)
            }

        }
    }

    override suspend fun login(request: LoginRequest): Result<AuthResponse, DataError.Remote> {
        return safeCall {
            httpClient.post("${BASE_URL}/auth/login"){
                setBody(request)
            }
        }
    }

    override suspend fun logout(): Result<AuthResponse, DataError.Remote> {
        return safeCall {
            httpClient.post("${BASE_URL}/auth/logout")
        }
    }

    override suspend fun getCurrentUser(): Result<UserResponse, DataError.Remote> {
        return safeCall {
            httpClient.get("${BASE_URL}/auth/me")
        }
    }
}

