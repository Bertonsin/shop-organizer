package com.shop.organizer.shoporganizer.providers

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.auth0.jwt.exceptions.JWTVerificationException
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class JWTProvider {
    @Value("\${jwt.secret.key}")
    private val secretKey: String? = null

    fun validateToken(token: String): String? {
        var token = token
        token = token.replace("Bearer ", "")
        val algorithm = Algorithm.HMAC256(secretKey)
        try {
            val subject = JWT.require(algorithm).build().verify(token).getSubject()
            return subject
        } catch (e: JWTVerificationException) {
            e.printStackTrace()
            return ""
        }
    }
}
