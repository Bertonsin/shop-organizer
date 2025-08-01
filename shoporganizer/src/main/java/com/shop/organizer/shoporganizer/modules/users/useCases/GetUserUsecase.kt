package com.shop.organizer.shoporganizer.modules.users.useCases

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.users.UsersEntity
import com.shop.organizer.shoporganizer.modules.users.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.*
import java.util.function.Supplier

@Service
class GetUserUsecase {
    @Autowired
    private val usersRepository: UsersRepository? = null

    @Throws(NotFoundException::class)
    fun execute(id: UUID): UsersEntity? {
        val user = usersRepository!!.findById(id)
            .orElseThrow<NotFoundException?>(Supplier { NotFoundException("User not found") })
        return user
    }
}
