package com.ortin.notifications.api.repositories

import com.ortin.notifications.api.models.Push
import org.springframework.data.mongodb.repository.MongoRepository

interface PushRepository : MongoRepository<Push, String> {
    fun findAllByUserIdOrderByTimeStampDesc(userId: String): List<Push>
    fun findByUserIdAndMessageId(userId: String, messageId: String): Push?
}


