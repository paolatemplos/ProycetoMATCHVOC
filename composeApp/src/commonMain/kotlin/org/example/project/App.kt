package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import org.example.project.model.Role
import org.example.project.ui.screens.*

@Composable
fun App() {
    var currentScreen by remember { mutableStateOf("start") }
    var userRole by remember { mutableStateOf(Role.ESTUDIANTE) }

    MaterialTheme {
        when (currentScreen) {
            "start" -> StartScreen { currentScreen = "login" }
            "login" -> LoginScreen { role ->
                userRole = role
                currentScreen = "home"
            }
            "home" -> {
                // Aquí es donde la interfaz se vuelve dinámica
                if (userRole == Role.ADMINISTRADOR) AdminScreen()
                else StudentScreen()
            }
        }
    }
}