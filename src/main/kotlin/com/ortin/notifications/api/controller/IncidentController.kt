package com.ortin.notifications.api.controller

import com.ortin.notifications.api.repositories.IncidentRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

data class IncidentResponse(val title: String, val text: String)

@RestController
class IncidentController(
    private val incidentRepository: IncidentRepository,
){
    @GetMapping("/incident")
    fun getIncident(@RequestParam("type") type: String): ResponseEntity<IncidentResponse> {
        val inc = incidentRepository.findByType(type) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(IncidentResponse(inc.title, inc.text))
    }
}


