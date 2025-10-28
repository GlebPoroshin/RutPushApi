package com.ortin.notifications.api.models

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "devices")
data class Device(
    @Id val id: String? = null,
    @Indexed(unique = true) val fcmToken: String,
    val userId: String,
)


