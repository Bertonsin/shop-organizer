package com.shop.organizer.shoporganizer.modules.schedules

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.LocalDateTime
import java.util.*

@Repository
interface SchedulesRepository : JpaRepository<SchedulesEntity?, UUID?> {
    fun findByScheduledAt(scheduledAt: LocalDateTime?): Optional<SchedulesEntity?>?
}
