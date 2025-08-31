package com.example.appmusic

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

@Composable
fun ExplorarScreen() {
    Text(
        text = "Buscar música",
        modifier = Modifier.testTag("explorer_screen")
    )
}