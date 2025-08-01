package com.shop.organizer.shoporganizer.modules.schedules.useCases

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.schedules.SchedulesEntity
import com.shop.organizer.shoporganizer.modules.schedules.SchedulesRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.*
import java.util.function.Supplier

@Service
class UpdateScheduleUsecase {
    @Autowired
    private val schedulesRepository: SchedulesRepository? = null

    @Throws(NotFoundException::class)
    fun execute(id: UUID, entity: SchedulesEntity): UUID {
        val schedule = schedulesRepository!!.findById(id)
            .orElseThrow<NotFoundException?>(Supplier { NotFoundException("Schedule not found") }).apply {
                this?.scheduledAt = entity.scheduledAt;
                this?.createdAt = entity.createdAt;
                this?.serviceId = entity.serviceId;
            }

        schedulesRepository.saveAndFlush<SchedulesEntity?>(schedule)
        return id
    }
}
