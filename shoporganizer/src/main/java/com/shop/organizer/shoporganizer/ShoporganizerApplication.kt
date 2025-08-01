package com.shop.organizer.shoporganizer

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

@SpringBootApplication
object ShoporganizerApplication {
    @JvmStatic
    fun main(args: Array<String>) {
        SpringApplication.run(ShoporganizerApplication::class.java, *args)
    }
}
