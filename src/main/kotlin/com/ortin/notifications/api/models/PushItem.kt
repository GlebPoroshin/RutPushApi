package com.ortin.notifications.api.models

data class PushItem(
    val message_id: String,
    val title: String,
    val description: String?,
    val imageUrl: String?,
    val status: Boolean,
    val time_stamp: Long,
    val incident_type: String,
)


