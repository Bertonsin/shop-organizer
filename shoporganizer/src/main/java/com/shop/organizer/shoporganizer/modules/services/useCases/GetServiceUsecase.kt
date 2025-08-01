package com.shop.organizer.shoporganizer.modules.services.useCases

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.services.ServicesEntity
import com.shop.organizer.shoporganizer.modules.services.ServicesRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.*
import java.util.function.Supplier

@Service
class GetServiceUsecase {
    @Autowired
    private val servicesRepository: ServicesRepository? = null

    @Throws(NotFoundException::class)
    fun execute(id: UUID): ServicesEntity? {
        val service = servicesRepository!!.findById(id)
            .orElseThrow<NotFoundException?>(Supplier { NotFoundException("Service not found") })
        return service
    }
}
