package org.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.okhttp.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.launch
import org.example.project.model.Role
import org.example.project.model.LoginRequest

// Cliente de red configurado
val client = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json()
    }
}

@Composable
fun LoginScreen(onLoginSuccess: (Role) -> Unit) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("MATCHVOC", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("CORREO ELECTRÓNICO") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("CONTRASEÑA") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(errorMessage, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading,
            onClick = {
                isLoading = true
                errorMessage = ""
                scope.launch {
                    try {
                        // IMPORTANTE: 10.0.2.2 es la IP para que el emulador vea a tu PC
                        val response: String = client.post("http://10.0.2.2:8081/login") {
                            contentType(ContentType.Application.Json)
                            setBody(LoginRequest(email, pass))
                        }.body()

                        // Convertimos el texto del servidor al objeto Role de tu App
                        val roleEnum = Role.valueOf(response.uppercase())
                        onLoginSuccess(roleEnum)

                    } catch (e: Exception) {
                        errorMessage = "Error de conexión o datos inválidos"
                        e.printStackTrace()
                    } finally {
                        isLoading = false
                    }
                }
            }
        ) {
            if (isLoading) CircularProgressIndicator(size = 20.dp) else Text("INICIAR SESIÓN")
        }
    }
}