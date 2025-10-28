package com.ortin.notifications.api.controller

import com.ortin.notifications.api.models.Device
import com.ortin.notifications.api.repositories.DeviceRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

data class DeviceRequest(val fcm_token: String, val user_id: String)

@RestController
class DeviceController(
    private val deviceRepository: DeviceRepository,
){
    @PostMapping("/devices")
    fun registerOrUpdate(@RequestBody body: DeviceRequest): ResponseEntity<Map<String, String>> {
        val existing = deviceRepository.findByFcmToken(body.fcm_token)
        if (existing == null) {
            deviceRepository.save(Device(fcmToken = body.fcm_token, userId = body.user_id))
        } else if (existing.userId != body.user_id) {
            deviceRepository.save(existing.copy(userId = body.user_id))
        }
        return ResponseEntity.ok(mapOf("status" to "success"))
    }
}


