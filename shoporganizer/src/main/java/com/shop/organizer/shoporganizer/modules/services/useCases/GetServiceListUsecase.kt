package com.shop.organizer.shoporganizer.modules.services.useCases

import com.shop.organizer.shoporganizer.modules.services.ServicesEntity
import com.shop.organizer.shoporganizer.modules.services.ServicesRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class GetServiceListUsecase {
    @Autowired
    private val servicesRepository: ServicesRepository? = null

    fun execute(): MutableList<ServicesEntity?> {
        val serviceList = servicesRepository!!.findAll()
        return serviceList
    }
}
