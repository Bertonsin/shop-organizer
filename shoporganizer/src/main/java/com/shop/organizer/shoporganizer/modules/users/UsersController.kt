package com.shop.organizer.shoporganizer.modules.users

import com.shop.organizer.shoporganizer.exceptions.NotFoundException
import com.shop.organizer.shoporganizer.modules.users.useCases.*
import jakarta.validation.Valid
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/users")
class UsersController {
    @Autowired
    private val createUserUsecase: CreateUserUsecase? = null

    @Autowired
    private val getUserUsecase: GetUserUsecase? = null

    @Autowired
    private val getUsersListUsecase: GetUserListUsecase? = null

    @Autowired
    private val updateUserUsecase: UpdateUserUsecase? = null

    @Autowired
    private val deleteUserUsecase: DeleteUserUsecase? = null

    @PostMapping("/create")
    fun createUser(@RequestBody user: @Valid UsersEntity): ResponseEntity<Any?> {
        try {
            val id = createUserUsecase!!.execute(user)
            return ResponseEntity.ok<Any?>(id)
        } catch (e: Exception) {
            return ResponseEntity.badRequest().body<Any?>(e.message)
        }
    }

    @GetMapping("/{id}")
    @Throws(NotFoundException::class)
    fun getUser(@PathVariable id: UUID): ResponseEntity<UsersEntity?> {
        try {
            val user = getUserUsecase!!.execute(id)
            return ResponseEntity.ok<UsersEntity?>(user)
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<UsersEntity?>()
        }
    }

    @get:GetMapping("")
    val users: ResponseEntity<MutableList<UsersEntity?>?>
        get() {
            try {
                val users = getUsersListUsecase!!.execute()
                return ResponseEntity.ok<MutableList<UsersEntity?>?>(users)
            } catch (e: Exception) {
                return ResponseEntity.internalServerError().body<MutableList<UsersEntity?>?>(null)
            }
        }

    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: UUID, @RequestBody entity: UsersEntity): ResponseEntity<UUID?> {
        try {
            val userId = updateUserUsecase!!.execute(id, entity)
            return ResponseEntity.ok<UUID?>(userId)
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<UUID?>()
        }
    }

    @DeleteMapping("/{id}")
    @Throws(NotFoundException::class)
    fun deleteUser(@PathVariable id: UUID): ResponseEntity<Any?> {
        try {
            deleteUserUsecase!!.execute(id)
            return ResponseEntity.ok<Any?>(null)
        } catch (e: Exception) {
            return ResponseEntity.notFound().build<Any?>()
        }
    }
}
