package com.example.appmusic

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Pruebas de UI para verificar:
 * 1. Navegación entre secciones
 * 2. Funcionalidad de búsqueda
 * 3. Controles de reproducción
 */

@LargeTest
@RunWith(AndroidJUnit4::class)
class MusicAppUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    // 👉 Función auxiliar para reducir duplicación
    private fun clickAndAssert(tag: String, expectedText: String) {
        composeTestRule.onNodeWithTag(tag).performClick()
        composeTestRule.onNodeWithTag("playerStatus").assertTextEquals(expectedText)
    }

    // 1. Navegación entre secciones ----------------------
    @Test
    fun navegarEntreSecciones() {
        // Ir a "Inicio"
        composeTestRule.onNodeWithText("Inicio").performClick()
        composeTestRule.onNodeWithText("Bienvenido a Inicio").assertIsDisplayed()

        // Ir a "Búsqueda"
        composeTestRule.onNodeWithText("Búsqueda").performClick()
        composeTestRule.onNodeWithText("Buscar canciones").assertIsDisplayed()

        // Ir a "Tu Biblioteca"
        composeTestRule.onNodeWithText("Tu Biblioteca").performClick()
        composeTestRule.onNodeWithText("Tus playlists").assertIsDisplayed()
    }

    // 2. Funcionalidad de búsqueda ----------------------
    @Test
    fun buscarCancionYReproducir() {
        // Ir a "Búsqueda"
        composeTestRule.onNodeWithText("Búsqueda").performClick()

        // Escribir en el campo de búsqueda
        composeTestRule.onNodeWithTag("searchField")
            .performTextInput("Imagine")

        // Verificar que aparece en los resultados
        composeTestRule.onNodeWithText("Imagine - John Lennon").assertIsDisplayed()

        // Hacer click en el resultado
        composeTestRule.onNodeWithText("Imagine - John Lennon").performClick()

        // Verificar que empieza a reproducirse
        composeTestRule.onNodeWithTag("playerStatus")
            .assertTextEquals("Reproduciendo")
    }

    // 3. Controles de reproducción ----------------------
    @Test
    fun controlesDeReproduccion() {
        clickAndAssert("playButton", "Reproduciendo")
        clickAndAssert("pauseButton", "Pausado")
        clickAndAssert("nextButton", "Siguiente canción")
        clickAndAssert("previousButton", "Canción anterior")
    }
}
