package com.ortin.notifications.api.controller

import com.google.firebase.messaging.Message
import com.google.firebase.messaging.Notification
import com.google.firebase.messaging.FirebaseMessaging
import com.ortin.notifications.api.models.CreatePushRequest
import com.ortin.notifications.api.models.Push
import com.ortin.notifications.api.models.PushItem
import com.ortin.notifications.api.repositories.DeviceRepository
import com.ortin.notifications.api.repositories.PushRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
class PushController(
    private val deviceRepository: DeviceRepository,
    private val pushRepository: PushRepository,
){
    @PostMapping("/pushes")
    fun createPush(@RequestBody body: CreatePushRequest): ResponseEntity<Map<String, Any>> {
        val now = System.currentTimeMillis()
        val createdIds = mutableListOf<String>()
        body.user_ids.forEach { userId ->
            val messageId = UUID.randomUUID().toString()
            createdIds.add(messageId)
            val push = Push(
                userId = userId,
                messageId = messageId,
                title = body.title,
                description = body.description,
                imageUrl = body.imageUrl,
                incidentType = body.incident_type,
                status = false,
                timeStamp = now,
            )
            pushRepository.save(push)

            val devices = deviceRepository.findAllByUserId(userId)
            devices.forEach { device ->
                val message = Message.builder()
                    .setToken(device.fcmToken)
                    .putData("message_id", messageId)
                    .putData("title", body.title)
                    .putData("description", body.description ?: "")
                    .putData("imageUrl", body.imageUrl ?: "")
                    .putData("incident_type", body.incident_type)
                    .setNotification(
                        Notification.builder().setTitle(body.title).setBody(body.description ?: "").build()
                    )
                    .build()
                FirebaseMessaging.getInstance().sendAsync(message)
            }
        }
        return ResponseEntity.accepted().body(mapOf("message_ids" to createdIds))
    }

    @GetMapping("/pushes/me")
    fun myPushes(@RequestHeader("user_id") userId: String): ResponseEntity<Map<String, Any>> {
        val items: List<PushItem> = pushRepository
            .findAllByUserIdOrderByTimeStampDesc(userId)
            .map { p ->
                PushItem(
                    message_id = p.messageId,
                    title = p.title,
                    description = p.description,
                    imageUrl = p.imageUrl,
                    status = p.status,
                    time_stamp = p.timeStamp,
                    incident_type = p.incidentType,
                )
            }
        return ResponseEntity.ok(mapOf("items" to items))
    }

    data class ReadRequest(val message_id: String)

    @PostMapping("/pushes/read")
    fun markRead(@RequestHeader("user_id") userId: String, @RequestBody body: ReadRequest): ResponseEntity<Void> {
        val push = pushRepository.findByUserIdAndMessageId(userId, body.message_id)
        if (push != null && !push.status) {
            pushRepository.save(push.copy(status = true))
        }
        return ResponseEntity.ok().build()
    }
}


