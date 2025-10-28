package com.ortin.notifications.api.controller

import com.ortin.notifications.api.models.NotificationRequest
import com.ortin.notifications.api.models.NotificationResponse
import com.ortin.notifications.api.services.FCMService
import org.apache.http.HttpStatus
import org.springframework.beans.factory.annotation.Autowired
import java.util.concurrent.ExecutionException
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class NotificationController {
    @Autowired
    private val fcmService: FCMService? = null

    @PostMapping("/notification")
    @Throws(ExecutionException::class, InterruptedException::class)
    fun sendNotification(@RequestBody request: NotificationRequest): ResponseEntity<NotificationResponse> {
        fcmService!!.sendMessageToToken(request)
        return ResponseEntity.ok(NotificationResponse(HttpStatus.SC_OK, "Notification has been sent."))
    }
}
