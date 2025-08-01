package com.shop.organizer.shoporganizer.modules.users.useCases

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.users.UsersEntity
import com.shop.organizer.shoporganizer.modules.users.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.*
import java.util.function.Supplier

@Service
class UpdateUserUsecase {
    @Autowired
    private val usersRepository: UsersRepository? = null

    @Throws(NotFoundException::class)
    fun execute(id: UUID, entity: UsersEntity): UUID {
        val user = usersRepository!!.findById(id)
            .orElseThrow<NotFoundException?>(Supplier { NotFoundException("User not found") }).apply {
                this?.email = entity.email;
                this?.name = entity.name;
                this?.phone = entity.phone;
                this?.password = entity.password;
            }

        usersRepository.saveAndFlush<UsersEntity?>(user)
        return id
    }
}
