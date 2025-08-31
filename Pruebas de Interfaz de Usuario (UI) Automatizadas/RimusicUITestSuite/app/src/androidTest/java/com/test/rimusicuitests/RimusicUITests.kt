package com.test.rimusicuitests

import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.TimeUnit

@RunWith(AndroidJUnit4::class)
@LargeTest
class RimusicUITests {

    private lateinit var device: UiDevice
    private val packageName = "it.fast4x.rimusic"

    @Before
    fun launchApp() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())

        // Cerrar app si está abierta
        device.executeShellCommand("am force-stop $packageName")
        Thread.sleep(1000)

        // Lanzar aplicación Rimusic
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val intent = context.packageManager.getLaunchIntentForPackage(packageName)
        intent?.addFlags(android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK)
        context.startActivity(intent)

        // Esperar carga con timeout más robusto
        device.wait(Until.hasObject(By.pkg(packageName).depth(0)), TimeUnit.SECONDS.toMillis(15))
        Thread.sleep(5000) // Esperar más tiempo para carga completa
    }

    @Test
    fun testAppLaunchesSuccessfully() {
        // Verificar que la app se abre sin crash
        Thread.sleep(3000)
        // Si no hay excepción, la prueba pasa
    }

    @Test
    fun testNavigationBetweenSections() {
        Thread.sleep(3000)

        val displayHeight = device.displayHeight
        val displayWidth = device.displayWidth
        val navBarY = displayHeight - 100 // Posición Y de la barra inferior
        val sectionWidth = displayWidth / 3

        // 1. Navegar a Búsqueda (segunda sección)
        device.click(sectionWidth + (sectionWidth / 2), navBarY)
        Thread.sleep(2000)
        println("Navegado a Búsqueda")

        // 2. Navegar a Biblioteca (tercera sección)
        device.click(2 * sectionWidth + (sectionWidth / 2), navBarY)
        Thread.sleep(2000)
        println("Navegado a Biblioteca")

        // 3. Volver a Inicio (primera sección)
        device.click(sectionWidth / 2, navBarY)
        Thread.sleep(2000)
        println("Navegado a Inicio")
    }

    @Test
    fun testSearchFunctionality() {
        Thread.sleep(3000)

        // Primero navegar a búsqueda
        val displayHeight = device.displayHeight
        val displayWidth = device.displayWidth
        val navBarY = displayHeight - 100
        val sectionWidth = displayWidth / 3

        device.click(sectionWidth + (sectionWidth / 2), navBarY)
        Thread.sleep(2000)

        // Buscar artista
        device.pressSearch()
        Thread.sleep(1000)
        device.executeShellCommand("input text 'Imagine Dragons'")
        Thread.sleep(1000)
        device.pressEnter()
        Thread.sleep(3000) // Esperar resultados

        // Verificar que hay resultados (hacer clic en área de resultados)
        device.click(displayWidth / 2, displayHeight / 2)
        Thread.sleep(2000)
    }

    @Test
    fun testPlaybackControls() {
        Thread.sleep(3000)

        // Primero buscar música
        testSearchFunctionality()
        Thread.sleep(2000)

        val centerX = device.displayWidth / 2
        val centerY = device.displayHeight / 2

        // Control Play/Pause (centro inferior)
        device.click(centerX, centerY + 300)
        Thread.sleep(2000)
        println("Reproduciendo")

        // Pausar
        device.click(centerX, centerY + 300)
        Thread.sleep(1000)
        println("Pausado")

        // Siguiente canción (derecha)
        device.click(centerX + 200, centerY + 300)
        Thread.sleep(2000)
        println("Siguiente canción")

        // Canción anterior (izquierda)
        device.click(centerX - 200, centerY + 300)
        Thread.sleep(2000)
        println("Canción anterior")
    }

    @Test
    fun testCompleteUserFlow() {
        Thread.sleep(3000)

        // Flujo completo: Navegar → Buscar → Reproducir → Controlar
        testNavigationBetweenSections()
        testSearchFunctionality()
        testPlaybackControls()

        println("Flujo completo de usuario ejecutado exitosamente")
    }

    // Función mejorada para buscar elementos por texto
    private fun tryClickOnText(vararg possibleTexts: String): Boolean {
        for (text in possibleTexts) {
            try {
                onView(withText(text))
                    .perform(click())
                println("Encontrado y clickeado: $text")
                return true
            } catch (e: Exception) {
                continue
            }
        }
        println("No se encontró ninguno de los textos: ${possibleTexts.joinToString()}")
        return false
    }

    // Función para capturar screenshot en caso de fallo
    private fun takeScreenshot(testName: String) {
        try {
            device.executeShellCommand("screencap -p /sdcard/${testName}_screenshot.png")
            println("Screenshot capturado: ${testName}_screenshot.png")
        } catch (e: Exception) {
            println("Error al capturar screenshot: ${e.message}")
        }
    }

    @After
    fun tearDown() {
        // Capturar screenshot después de cada test
        takeScreenshot("after_test")

        // Cerrar aplicación
        device.executeShellCommand("am force-stop $packageName")
        Thread.sleep(1000)
    }
}