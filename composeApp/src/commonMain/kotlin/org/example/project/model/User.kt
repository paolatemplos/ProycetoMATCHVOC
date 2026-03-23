package org.example.project.model

// Definimos los roles tal cual están en tu lógica
enum class Role {
    ADMINISTRADOR,
    ESTUDIANTE
}

// Este objeto recibirá los datos de tu base de datos de XAMPP después
data class User(
    val id: Int,
    val correo: String,
    val password: String,
    val rol: Role
)