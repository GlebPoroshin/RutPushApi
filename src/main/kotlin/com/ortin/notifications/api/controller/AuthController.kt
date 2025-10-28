package com.ortin.notifications.api.controller

import com.ortin.notifications.api.models.User
import com.ortin.notifications.api.repositories.UserRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import org.springframework.security.crypto.bcrypt.BCrypt

data class AuthRequest(val login: String, val password: String)
data class AuthResponse(val user_id: String)

@RestController
class AuthController(
    private val userRepository: UserRepository,
){
    @PostMapping("/auth")
    fun auth(@RequestBody body: AuthRequest): ResponseEntity<AuthResponse> {
        val existing = userRepository.findByLogin(body.login)
        val user = if (existing == null) {
            val hash = BCrypt.hashpw(body.password, BCrypt.gensalt())
            userRepository.save(User(login = body.login, passwordHash = hash))
        } else {
            if (!BCrypt.checkpw(body.password, existing.passwordHash)) {
                return ResponseEntity.status(401).build()
            }
            existing
        }
        return ResponseEntity.ok(AuthResponse(user.id!!))
    }
}


