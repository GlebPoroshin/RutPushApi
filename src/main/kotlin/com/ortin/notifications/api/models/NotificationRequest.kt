package com.ortin.notifications.api.models

data class NotificationRequest(
    val title: String,
    val body: String,
    val topic: String,
    val token: String,
)