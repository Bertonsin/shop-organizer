package com.shop.organizer.shoporganizer.modules.services

import com.shop.organizer.shoporganizer.modules.users.UsersEntity
import jakarta.persistence.*
import jakarta.validation.constraints.NotEmpty
import lombok.Data
import org.hibernate.annotations.CreationTimestamp
import java.math.BigDecimal
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.*

@Entity
@Data
class ServicesEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "service_id")
    var id: UUID,

    var name: @NotEmpty String? = null,

    var duration: LocalTime? = null,

    var price: BigDecimal? = null,

    @ManyToOne
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    val usersEntity: UsersEntity? = null,

    @Column(name = "user_id")
    var userId: UUID? = null,

    @CreationTimestamp
    @Column(name = "created_at")
    var createdAt: LocalDateTime? = null,
)
