package com.example.training.mehdi.service

import org.springframework.beans.factory.annotation.Value
import org.springframework.http.ResponseCookie
import org.springframework.stereotype.Service
import java.time.Duration

@Service
class CookieService(
    @Value("\${jwt.cookie-name}") private val cookieName: String,
    @Value("\${jwt.cookie-secure}") private val cookieSecure: Boolean,
    @Value("\${jwt.expiration}") private val expiration: Long
) {
    fun createAuthCookie(token: String): ResponseCookie {
        return ResponseCookie.from(cookieName , token)
            .httpOnly(true)
            .secure(cookieSecure)
            .path("/")
            .maxAge(Duration.ofMillis(expiration))
            .sameSite("Lax")
            .build()
    }

    fun createClearAuthCookie(): ResponseCookie {
        return ResponseCookie.from(cookieName , "")
            .httpOnly(true)
            .secure(cookieSecure)
            .path("/")
            .sameSite("Lax")
            .maxAge(Duration.ZERO)
            .build()
    }
}