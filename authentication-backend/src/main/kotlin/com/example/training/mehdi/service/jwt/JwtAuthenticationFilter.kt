package com.example.training.mehdi.service.jwt

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpHeaders
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtService : JwtService,
    private val userDetailsService : CustomUserDetailsService,
    @Value("\${jwt.cookie-name}") private val cookieName: String
): OncePerRequestFilter() {
    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val token = extractToken(request)
        if (token != null) {
            try {
                val username = jwtService.extractUsername(token)
                if (username.isNotBlank() && SecurityContextHolder.getContext().authentication == null){
                    val userDetails = userDetailsService.loadUserByUsername(username)
                    val authToken = UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.authorities
                    )
                    authToken.details = WebAuthenticationDetailsSource().buildDetails(request)
                    val context = SecurityContextHolder.createEmptyContext()
                    context.authentication = authToken
                    SecurityContextHolder.setContext(context)
                }
            }
            catch (_: Exception) {
                SecurityContextHolder.clearContext()
            }
        }
        filterChain.doFilter(request,response)
    }

    private fun extractToken(request: HttpServletRequest): String? {
        val tokenFromCookie = request.cookies
            ?.firstOrNull{it.name == cookieName}
            ?.value

        if (!tokenFromCookie.isNullOrBlank()){
            return tokenFromCookie
        }

        val authHeader = request.getHeader(HttpHeaders.AUTHORIZATION)
        if (authHeader !=null && authHeader.startsWith("Bearer ")){
            return authHeader.substring(7).trim()
        }
        return null
    }
}