package com.shop.organizer.shoporganizer.modules.auth

import com.shop.organizer.shoporganizer.modules.auth.dto.AuthDto
import com.shop.organizer.shoporganizer.modules.auth.useCases.AuthUsecase
import com.shop.organizer.shoporganizer.modules.users.useCases.CreateUserUsecase
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController {

    @Autowired
    private val authUsecase : AuthUsecase? = null

    @PostMapping("")
    fun auth(@RequestBody authDto: AuthDto): ResponseEntity<Any?> {
        try {
            val token = authUsecase?.execute(authDto)
            return ResponseEntity.ok<Any?>(token)
        } catch (e: Exception) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body<Any?>(e.message)
        }
    }
}
