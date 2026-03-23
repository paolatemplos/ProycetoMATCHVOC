package org.example.project.model // Asegúrate de que coincida con tu carpeta

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val correo: String,
    val password: String
)