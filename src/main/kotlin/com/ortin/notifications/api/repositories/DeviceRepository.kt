package com.ortin.notifications.api.repositories

import com.ortin.notifications.api.models.Device
import org.springframework.data.mongodb.repository.MongoRepository

interface DeviceRepository : MongoRepository<Device, String> {
    fun findByFcmToken(fcmToken: String): Device?
    fun findAllByUserId(userId: String): List<Device>
}


