package com.shop.organizer.shoporganizer.modules.users.useCases

import com.shop.organizer.shoporganizer.modules.users.UsersEntity
import com.shop.organizer.shoporganizer.modules.users.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class GetUserListUsecase {
    @Autowired
    private val usersRepository: UsersRepository? = null

    fun execute(): MutableList<UsersEntity?> {
        val usersList = usersRepository!!.findAll()
        return usersList
    }
}
