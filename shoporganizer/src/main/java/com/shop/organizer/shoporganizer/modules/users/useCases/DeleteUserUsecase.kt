package com.shop.organizer.shoporganizer.modules.users.useCases

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.users.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.*
import java.util.function.Supplier

@Service
class DeleteUserUsecase {
    @Autowired
    private val usersRepository: UsersRepository? = null

    @Throws(NotFoundException::class)
    fun execute(id: UUID) {
        usersRepository!!.findById(id)
            .orElseThrow<NotFoundException?>(Supplier { NotFoundException("User not found") })?.let { usersRepository.deleteById(it.id) }
    }
}
