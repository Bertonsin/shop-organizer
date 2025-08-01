package com.shop.organizer.shoporganizer.modules.users.useCases

import com.shop.organizer.shoporganizer.exceptions.UserAlreadyExistsException
import com.shop.organizer.shoporganizer.modules.users.UsersEntity
import com.shop.organizer.shoporganizer.modules.users.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.util.*
import java.util.function.Consumer

@Service
internal class CreateUserUsecase @Autowired constructor(val usersRepository: UsersRepository, val passwordEncoder: PasswordEncoder) {
    fun execute(user: UsersEntity): UUID? {
        usersRepository.findByUsername(user.username)?.ifPresent(Consumer { data: UsersEntity? ->
            throw UserAlreadyExistsException()
        })

        val password = passwordEncoder.encode(user.password)
        user.password = password;
        usersRepository.save<UsersEntity?>(user)
        return user.id;
    }
}
