package com.shop.organizer.shoporganizer.modules.services

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface ServicesRepository : JpaRepository<ServicesEntity?, UUID?>
