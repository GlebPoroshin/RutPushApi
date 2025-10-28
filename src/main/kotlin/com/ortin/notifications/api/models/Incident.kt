package com.ortin.notifications.api.models

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "incidents")
data class Incident(
    @Id val id: String? = null,
    @Indexed(unique = true) val type: String,
    val title: String,
    val text: String,
)


