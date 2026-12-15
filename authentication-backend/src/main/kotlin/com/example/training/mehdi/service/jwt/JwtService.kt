package com.example.training.mehdi.service.jwt

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service
import java.util.Date
import javax.crypto.SecretKey

@Service
class JwtService(
    @Value("\${jwt.secret}") secret : String,
    @Value("\${jwt.expiration}") private val expiration : Long
) {
    private val signingKey : SecretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret))

    fun generateToken(
        userDetails : UserDetails ,
        extraClaims : Map<String , Any> = emptyMap()
    ): String {
        val now = Date()
        return Jwts.builder()
            .claims(extraClaims)
            .subject(userDetails.username)
            .issuedAt(now)
            .expiration(Date(now.time + expiration))
            .signWith(signingKey)
            .compact()
    }

    private fun extraAllClaims(token: String): Claims{
        return Jwts
            .parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
            .payload

    }

    fun extractUsername(token: String): String {
        return extraAllClaims(token).subject
    }

    fun isTokenValid(token: String , userDetails: UserDetails): Boolean {
        val username = userDetails.username
        val claims = extraAllClaims(token)
        val isNotExpired = claims.expiration.after(Date())
        return (username == claims.subject) && isNotExpired
    }
}