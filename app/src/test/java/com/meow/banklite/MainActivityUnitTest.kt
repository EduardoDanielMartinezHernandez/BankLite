package com.meow.banklite

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MainActivityUnitTest {

    @Test
    fun validarContrasena_tooShort_returnsFalse() {
        assertFalse(validarContrasena("123"))
        assertFalse(validarContrasena("abcde"))
        assertFalse(validarContrasena(""))
    }

    @Test
    fun validarContrasena_forbiddenWords_returnsFalse() {
        assertFalse(validarContrasena("123456"))
        assertFalse(validarContrasena("password"))
        assertFalse(validarContrasena("qwerty"))
        assertFalse(validarContrasena("abc123"))
    }

    @Test
    fun validarContrasena_validPassword_returnsTrue() {
        assertTrue(validarContrasena("SecurePass123"))
        assertTrue(validarContrasena("my_safe_password"))
        assertTrue(validarContrasena("abcdef"))
    }
}
