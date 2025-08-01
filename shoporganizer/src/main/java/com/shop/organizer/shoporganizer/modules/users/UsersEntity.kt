package com.shop.organizer.shoporganizer.modules.users

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotEmpty
import lombok.Data
import org.hibernate.annotations.CreationTimestamp
import java.time.LocalDateTime
import java.util.*

@Entity
data class UsersEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id")
    var id: UUID? = null,

    var name: @NotEmpty String? = null,

    var username: String? = null,

    var email: @Email String? = null,

    var phone: String? = null,

    var password: @NotEmpty String? = null,

    @Column(name = "created_at")
    @CreationTimestamp
    var createdAt: LocalDateTime? = null,
)
