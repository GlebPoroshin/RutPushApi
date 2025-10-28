package com.ortin.notifications.api.models

data class CreatePushRequest(
    val user_ids: List<String>,
    val title: String,
    val description: String?,
    val imageUrl: String?,
    val incident_type: String,
)