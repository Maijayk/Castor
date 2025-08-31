package com.example.appmusic

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class MusicAppTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun muestraPantallaInicioPorDefecto() {
        composeTestRule.onNodeWithText("Inicio").assertIsDisplayed()
    }

    @Test
    fun navegarAPantallaExplorar() {
        composeTestRule.onNodeWithText("Explorar").performClick()
        composeTestRule.onNodeWithText("Pantalla Explorar").assertIsDisplayed()
    }

    @Test
    fun navegarAPantallaBiblioteca() {
        composeTestRule.onNodeWithText("Biblioteca").performClick()
        composeTestRule.onNodeWithText("Pantalla Biblioteca").assertIsDisplayed()
    }
}