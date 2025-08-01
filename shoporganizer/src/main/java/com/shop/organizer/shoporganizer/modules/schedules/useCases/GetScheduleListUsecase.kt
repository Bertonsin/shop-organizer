package com.shop.organizer.shoporganizer.modules.schedules.useCases

import com.shop.organizer.shoporganizer.modules.schedules.SchedulesEntity
import com.shop.organizer.shoporganizer.modules.schedules.SchedulesRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class GetScheduleListUsecase {
    @Autowired
    private val schedulesRepository: SchedulesRepository? = null

    fun execute(): MutableList<SchedulesEntity?> {
        val scheduleList = schedulesRepository!!.findAll()
        return scheduleList
    }
}
