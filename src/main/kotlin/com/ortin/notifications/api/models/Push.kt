package com.ortin.notifications.api.models

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "pushes")
data class Push(
    @Id val id: String? = null,
    @Indexed val userId: String,
    val messageId: String,
    val title: String,
    val description: String?,
    val imageUrl: String?,
    val incidentType: String,
    val status: Boolean = false,
    val timeStamp: Long,
)


