package com.example.training.mehdi.service

import com.example.training.mehdi.networking.dto.CreateUserRequest
import com.example.training.mehdi.networking.dto.LoginRequest
import com.example.training.mehdi.networking.dto.RegisterResponse
import com.example.training.mehdi.networking.dto.UserResponse
import com.example.training.mehdi.repository.UserRepository
import com.example.training.mehdi.service.jwt.JwtService
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AuthService(
    private val authenticationManager: AuthenticationManager,
    private val jwtService: JwtService,
    private val userService: UserService,
    private val userDetailsService: UserDetailsService,
    private val userRepository: UserRepository,
) {

    @Transactional
    fun login(request: LoginRequest): RegisterResponse {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(
                request.username,
                request.password
            )
        )
        val userDetails = authentication.principal as UserDetails
        val token =  jwtService.generateToken(userDetails)

        return RegisterResponse(
            token = token,
            username = userDetails.username
        )
    }

    @Transactional
    fun register(request: CreateUserRequest): RegisterResponse {
        val createdUser = userService.createUser(request)
        val userDetails = userDetailsService.loadUserByUsername(createdUser.username)
        val token = jwtService.generateToken(userDetails)
        return RegisterResponse(
            token = token,
            username = userDetails.username
        )
    }


    @Transactional(readOnly = true)
    fun getCurrentUser(user: UserDetails): ResponseEntity<UserResponse> {
        val user = userRepository.findByUsername(user.username) ?: throw NoSuchElementException(
            "کاربر یافت نشد"
        )
        return ResponseEntity.ok(
             UserResponse(
                userId = user.id!!,
                username = user.username,
                name = user.name
            )
        )
    }
}