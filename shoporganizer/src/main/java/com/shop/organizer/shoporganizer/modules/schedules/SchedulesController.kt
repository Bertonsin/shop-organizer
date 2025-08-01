package com.shop.organizer.shoporganizer.modules.schedules

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.schedules.dto.CreateScheduleDTO
import com.shop.organizer.shoporganizer.modules.schedules.useCases.*
import jakarta.servlet.http.HttpServletRequest
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/schedules")
class SchedulesController {
    @Autowired
    private val createScheduleUsecase: CreateScheduleUsecase? = null

    @Autowired
    private val getScheduleUsecase: GetScheduleUsecase? = null

    @Autowired
    private val getScheduleListUsecase: GetScheduleListUsecase? = null

    @Autowired
    private val updateScheduleUsecase: UpdateScheduleUsecase? = null

    @Autowired
    private val deleteScheduleUsecase: DeleteScheduleUsecase? = null

    @PostMapping("/{serviceId}")
    fun createSchedule(
        @RequestBody entity: CreateScheduleDTO, http: HttpServletRequest,
        @PathVariable serviceId: String
    ): ResponseEntity<Any?> {
        try {
            val userId = http.getAttribute("user_id").toString()
            val schedulesEntity = SchedulesEntity(UUID.fromString(userId), entity.scheduledAt, null, UUID.fromString(serviceId));
            println(schedulesEntity)
            val id = createScheduleUsecase!!.execute(schedulesEntity)
            return ResponseEntity.ok<Any?>(id)
        } catch (e: Exception) {
            return ResponseEntity.badRequest().body<Any?>(e.message)
        }
    }

    @GetMapping("/{id}")
    @Throws(NotFoundException::class)
    fun getSchedule(@PathVariable id: UUID): ResponseEntity<SchedulesEntity?> {
        try {
            val user = getScheduleUsecase?.execute(id)
            return ResponseEntity.ok<SchedulesEntity?>(user)
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<SchedulesEntity?>()
        }
    }

    @get:GetMapping("")
    val scheduleList: ResponseEntity<MutableList<SchedulesEntity?>?>
        get() {
            try {
                val schedules = getScheduleListUsecase!!.execute()
                return ResponseEntity.ok<MutableList<SchedulesEntity?>?>(schedules)
            } catch (e: Exception) {
                return ResponseEntity.internalServerError()
                    .body<MutableList<SchedulesEntity?>?>(null)
            }
        }

    @PutMapping("/{id}")
    fun updateSchedule(@PathVariable id: UUID, @RequestBody entity: SchedulesEntity): ResponseEntity<UUID?> {
        try {
            updateScheduleUsecase!!.execute(id, entity)
            return ResponseEntity.ok<UUID?>(id)
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<UUID?>()
        }
    }

    @DeleteMapping("/{id}")
    fun deleteSchedule(@PathVariable id: UUID): ResponseEntity<Any?> {
        try {
            deleteScheduleUsecase!!.execute(id)
            return ResponseEntity.noContent().build<Any?>()
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<Any?>()
        }
    }
}
