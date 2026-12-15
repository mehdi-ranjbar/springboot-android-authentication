package com.example.training.mehdi.controller

import com.example.training.mehdi.networking.dto.AuthResponse
import com.example.training.mehdi.networking.dto.CreateUserRequest
import com.example.training.mehdi.networking.dto.LoginRequest
import com.example.training.mehdi.networking.dto.UserResponse
import com.example.training.mehdi.service.AuthService
import com.example.training.mehdi.service.CookieService
import org.springframework.http.HttpHeaders
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val cookieService: CookieService,
    private val authService: AuthService,
) {

    @PostMapping("/register")
    fun register(@RequestBody request: CreateUserRequest): ResponseEntity<AuthResponse>{
        val result = authService.register(request)
        val cookie = cookieService.createAuthCookie(result.token)

        return ResponseEntity.ok()
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .body(
                AuthResponse(
                    message = "ثبت‌نام با‌موفقیت انجام شد",
                    username = result.username,
                )
            )
    }


    @PostMapping("/login")
    fun login(
        @RequestBody request: LoginRequest
    ): ResponseEntity<AuthResponse> {
        val result = authService.login(request)
        val cookie = cookieService.createAuthCookie(result.token)

        return ResponseEntity.ok()
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .body(
                AuthResponse(
                message = "ورود باموفقیت انجام شد",
                username = result.username
            ))
    }

    @PostMapping("/logout")
    fun logout(): ResponseEntity<AuthResponse> {
        val cleanCookie = cookieService.createClearAuthCookie()

        return ResponseEntity.ok()
            .header(HttpHeaders.SET_COOKIE, cleanCookie.toString())
            .body(AuthResponse(message = "با موفقیت خارج شدید"))
    }

    @GetMapping("/me")
    fun getCurrentUser(
        @AuthenticationPrincipal user: UserDetails
    ): ResponseEntity<UserResponse> = authService.getCurrentUser(user)
}