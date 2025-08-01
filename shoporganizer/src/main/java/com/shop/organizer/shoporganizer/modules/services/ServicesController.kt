package com.shop.organizer.shoporganizer.modules.services

import com.shop.organizer.shoporganizer.modules.services.useCases.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/services")
class ServicesController {
    @Autowired
    private val createServiceUsecase: CreateServiceUsecase? = null

    @Autowired
    private val getServiceListUsecase: GetServiceListUsecase? = null

    @Autowired
    private val getServiceUsecase: GetServiceUsecase? = null

    @Autowired
    private val updateServiceUsecase: UpdateServiceUsecase? = null

    @Autowired
    private val deleteServiceUsecase: DeleteServiceUsecase? = null

    @get:GetMapping("")
    val serviceList: ResponseEntity<MutableList<ServicesEntity?>?>
        get() {
            try {
                val services = getServiceListUsecase!!.execute()
                return ResponseEntity.ok<MutableList<ServicesEntity?>?>(services)
            } catch (e: Exception) {
                return ResponseEntity.internalServerError().body<MutableList<ServicesEntity?>?>(null)
            }
        }

    @PostMapping("")
    fun createService(@RequestBody entity: ServicesEntity): ResponseEntity<UUID?> {
        try {
            val id = createServiceUsecase!!.execute(entity)
            return ResponseEntity.ok<UUID?>(id)
        } catch (e: Exception) {
            return ResponseEntity.badRequest().body<UUID?>(null)
        }
    }

    @GetMapping("/{id}")
    fun getService(@PathVariable id: UUID): ResponseEntity<ServicesEntity?> {
        try {
            val service = getServiceUsecase!!.execute(id)
            return ResponseEntity.ok<ServicesEntity?>(service)
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<ServicesEntity?>()
        }
    }

    @PutMapping("/{id}")
    fun updateService(@PathVariable id: UUID, @RequestBody entity: ServicesEntity): ResponseEntity<UUID?> {
        try {
            val serviceId = updateServiceUsecase!!.execute(id, entity)
            return ResponseEntity.ok<UUID?>(serviceId)
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<UUID?>()
        }
    }

    @DeleteMapping("/{id}")
    fun deleteService(@PathVariable id: UUID): ResponseEntity<Any?> {
        try {
            deleteServiceUsecase!!.execute(id)
            return ResponseEntity.noContent().build<Any?>()
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<Any?>()
        }
    }
}
