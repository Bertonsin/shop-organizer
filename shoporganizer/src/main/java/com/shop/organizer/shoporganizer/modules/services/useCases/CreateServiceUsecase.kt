package com.shop.organizer.shoporganizer.modules.services.useCases

import com.shop.organizer.shoporganizer.modules.services.ServicesEntity
import com.shop.organizer.shoporganizer.modules.services.ServicesRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.*

@Service
class CreateServiceUsecase {
    @Autowired
    private val servicesRepository: ServicesRepository? = null

    fun execute(service: ServicesEntity): UUID? {
        servicesRepository!!.save<ServicesEntity?>(service)
        return service.id;
    }
}
