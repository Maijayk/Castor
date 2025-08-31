package com.example.appmusic

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

@Composable
fun MusicApp() {
    var selectedScreen by remember { mutableStateOf("Inicio") }

    Column {
        // Contenido de cada pantalla
        when (selectedScreen) {
            "Inicio" -> Text(
                text = "Pantalla Inicio",
                modifier = Modifier.testTag("PantallaInicio")
            )
            "Explorar" -> Text(
                text = "Pantalla Explorar",
                modifier = Modifier.testTag("PantallaExplorar")
            )
            "Biblioteca" -> Text(
                text = "Pantalla Biblioteca",
                modifier = Modifier.testTag("PantallaBiblioteca")
            )
        }

        // Barra de navegación
        Row {
            Button(
                onClick = { selectedScreen = "Inicio" },
                modifier = Modifier.testTag("BotonInicio")
            ) {
                Text("Inicio")
            }
            Button(
                onClick = { selectedScreen = "Explorar" },
                modifier = Modifier.testTag("BotonExplorar")
            ) {
                Text("Explorar")
            }
            Button(
                onClick = { selectedScreen = "Biblioteca" },
                modifier = Modifier.testTag("BotonBiblioteca")
            ) {
                Text("Biblioteca")
            }
        }
    }
}