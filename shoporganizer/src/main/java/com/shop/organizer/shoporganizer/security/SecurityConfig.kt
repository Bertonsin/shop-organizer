package com.shop.organizer.shoporganizer.security

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter

@Configuration
open class SecurityConfig {
    @Autowired
    private val securityFilter: SecurityFilter? = null

    @Bean
    @Throws(Exception::class)
    open fun SecurityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http.csrf { csrf -> csrf.disable() }
        http.authorizeHttpRequests { auth ->
            auth.requestMatchers("/users/create").permitAll()
            auth.requestMatchers("/auth").permitAll()
            auth.anyRequest().authenticated()
        }.addFilterBefore(securityFilter, BasicAuthenticationFilter::class.java)
        return http.build()
    }

    @Bean
    open fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }
}
