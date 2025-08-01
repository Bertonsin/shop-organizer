package com.shop.organizer.shoporganizer.modules.schedules.useCases

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.schedules.SchedulesRepository
import org.hibernate.action.internal.BulkOperationCleanupAction.schedule
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.*
import java.util.function.Supplier

@Service
class DeleteScheduleUsecase {
    @Autowired
    private val schedulesRepository: SchedulesRepository? = null

    @Throws(NotFoundException::class)
    fun execute(id: UUID) {
        schedulesRepository?.findById(id)
            ?.orElseThrow<NotFoundException?>(Supplier { NotFoundException("Schedule not found") })?.let { schedulesRepository.deleteById(it.id) }
    }
}
