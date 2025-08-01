package com.shop.organizer.shoporganizer.modules.auth.useCases

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.auth.dto.AuthDto
import com.shop.organizer.shoporganizer.modules.users.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.time.Duration
import java.time.Instant
import java.util.function.Supplier
import javax.naming.AuthenticationException

@Service
class AuthUsecase @Autowired constructor(private var usersRepository: UsersRepository, private val passwordEncoder: PasswordEncoder) {

    @Value($$"${jwt.secret.key}")
    private val secretKey: String? = null

    @Throws(AuthenticationException::class)
    fun execute(authDto: AuthDto): String? {
        val usersEntity = usersRepository.findByUsername(authDto.username)?.orElseThrow<RuntimeException?>(
            Supplier {
                throw NotFoundException("Username/password incorrect")
            })
        val passwordMatches = passwordEncoder.matches(authDto.password, usersEntity?.password)

        if (!passwordMatches) {
            throw NotFoundException("Username/password incorrect")
        }

        val algorithm = Algorithm.HMAC256(secretKey)

        val token = JWT.create().withIssuer("myApp")
            .withSubject(usersEntity?.id.toString())
            .withExpiresAt(Instant.now().plus(Duration.ofHours(2))).sign(algorithm)

        return token
    }
}
