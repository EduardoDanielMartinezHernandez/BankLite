package com.meow.banklite

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PantallaLoginUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun almacen_savesAndValidatesUser() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val almacen = Almacen(context)

        almacen.guardarUsuario("testuser", "securepass")
        assertTrue(almacen.usuarioValido("testuser", "securepass"))
        assertFalse(almacen.usuarioValido("testuser", "wrongpass"))
    }

    @Test
    fun pantallaLogin_displaysElements() {
        composeTestRule.setContent {
            PantallaLogin()
        }

        composeTestRule.onNodeWithText("BankLite").assertIsDisplayed()
        composeTestRule.onNodeWithText("Usuario").assertIsDisplayed()
        composeTestRule.onNodeWithText("Contraseña").assertIsDisplayed()
        composeTestRule.onNodeWithText("Registrar").assertIsDisplayed()
        composeTestRule.onNodeWithText("Entrar").assertIsDisplayed()
    }

    @Test
    fun pantallaLogin_invalidPasswordRegistrationShowsError() {
        composeTestRule.setContent {
            PantallaLogin()
        }

        // Type short password
        composeTestRule.onNodeWithText("Contraseña").performTextInput("123")
        composeTestRule.onNodeWithText("Registrar").performClick()

        composeTestRule.onNodeWithText("Contraseña no válida").assertIsDisplayed()
    }
}
