package org.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("PANEL ADMINISTRADOR", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { }, modifier = Modifier.fillMaxWidth()) { Text("1. CAMBIO DE TARJETAS (SWIPE CARDS)") }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { }, modifier = Modifier.fillMaxWidth()) { Text("2. GEOLOCALIZACIÓN") }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { }, modifier = Modifier.fillMaxWidth()) { Text("3. DIAGNÓSTICO DE ESTUDIANTES") }
    }
}