package com.shop.organizer.shoporganizer.modules.schedules

import com.shop.organizer.shoporganizer.modules.services.ServicesEntity
import com.shop.organizer.shoporganizer.modules.users.UsersEntity
import jakarta.persistence.*
import lombok.AllArgsConstructor
import lombok.Builder
import lombok.Data
import lombok.NoArgsConstructor
import org.hibernate.annotations.CreationTimestamp
import java.time.LocalDateTime
import java.util.*

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
class SchedulesEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID,

    var scheduledAt: LocalDateTime? = null,

    @ManyToOne
    @JoinColumn(name = "service_id", insertable = false, updatable = false)
    var serviceEntity: ServicesEntity? = null,

    @Column(name = "service_id")
    var serviceId: UUID? = null,

    @ManyToOne
    @JoinColumn(name = "customer_id", insertable = false, updatable = false)
    var usersEntity: UsersEntity? = null,

    @Column(name = "customer_id")
    var customerId: UUID? = null,

    @CreationTimestamp
    @Column(name = "created_at")
    var createdAt: LocalDateTime? = null,
)
