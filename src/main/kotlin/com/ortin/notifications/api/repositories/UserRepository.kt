package com.ortin.notifications.api.repositories

import com.ortin.notifications.api.models.User
import org.springframework.data.mongodb.repository.MongoRepository

interface UserRepository : MongoRepository<User, String> {
    fun findByLogin(login: String): User?
}


