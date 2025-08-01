package com.shop.organizer.shoporganizer.modules.schedules.useCases

import com.shop.organizer.shoporganizer.exceptions.ScheduleAlreadyExistsException
import com.shop.organizer.shoporganizer.modules.schedules.SchedulesEntity
import com.shop.organizer.shoporganizer.modules.schedules.SchedulesRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.time.Duration
import java.time.ZoneId
import java.util.*

@Service
class CreateScheduleUsecase {
    @Autowired
    private val schedulesRepository: SchedulesRepository? = null

    fun execute(schedule: SchedulesEntity): UUID? {
        val scheduleAtDate = schedulesRepository!!.findByScheduledAt(schedule.scheduledAt)

        if (scheduleAtDate?.isPresent == true) {
            val newTime = schedule.scheduledAt?.atZone(ZoneId.systemDefault())?.toInstant()
            val existingTime = scheduleAtDate.get().scheduledAt?.atZone(ZoneId.systemDefault())?.toInstant()

            val diff = Duration.between(existingTime, newTime).abs()
            if (diff.toMinutes() < 30) {
                throw ScheduleAlreadyExistsException()
            }
        }

        schedulesRepository.save<SchedulesEntity?>(schedule)
        return schedule.id;
    }
}
