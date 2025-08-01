package com.shop.organizer.shoporganizer.security

import com.shop.organizer.shoporganizer.providers.JWTProvider
import jakarta.servlet.FilterChain
import jakarta.servlet.ServletException
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter
import java.io.IOException

@Component
class SecurityFilter : OncePerRequestFilter() {
    @Autowired
    private val jwtProvider: JWTProvider? = null

    @Throws(ServletException::class, IOException::class)
    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val header = request.getHeader("Authorization")

        if (header != null) {
            val subject = jwtProvider!!.validateToken(header)
            if (subject?.isEmpty() == true) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED)
                return
            }
            request.setAttribute("user_id", subject)
            val auth = UsernamePasswordAuthenticationToken(
                subject, null,
                mutableListOf<GrantedAuthority?>()
            )
            SecurityContextHolder.getContext().setAuthentication(auth)
        }

        filterChain.doFilter(request, response)
    }
}
