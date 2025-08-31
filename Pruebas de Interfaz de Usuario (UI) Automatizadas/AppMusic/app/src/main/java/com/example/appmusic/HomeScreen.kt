package com.example.appmusic

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

@Composable
fun HomeScreen() {
    Text(
        text = "Bienvenido a la app de música",
        modifier = Modifier.testTag("home_screen")
    )
}