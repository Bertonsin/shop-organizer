package com.shop.organizer.shoporganizer.modules.schedules.dto

import lombok.AllArgsConstructor
import lombok.Builder
import lombok.Data
import lombok.NoArgsConstructor
import java.time.LocalDateTime

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class CreateScheduleDTO (
    var scheduledAt: LocalDateTime? = null,
)
