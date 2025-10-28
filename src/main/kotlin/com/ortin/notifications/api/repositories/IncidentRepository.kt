package com.ortin.notifications.api.repositories

import com.ortin.notifications.api.models.Incident
import org.springframework.data.mongodb.repository.MongoRepository

interface IncidentRepository : MongoRepository<Incident, String> {
    fun findByType(type: String): Incident?
}


