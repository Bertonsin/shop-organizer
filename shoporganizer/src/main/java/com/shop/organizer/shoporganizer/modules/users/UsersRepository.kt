package com.shop.organizer.shoporganizer.modules.users

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface UsersRepository : JpaRepository<UsersEntity, UUID> {
    fun findByUsername(username: String?): Optional<UsersEntity?>?
}
